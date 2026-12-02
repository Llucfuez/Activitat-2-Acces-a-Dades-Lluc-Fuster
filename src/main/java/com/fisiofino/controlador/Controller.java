package com.fisiofino.controlador;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import com.fisiofino.LectorXML;
import com.fisiofino.database.GestioPacients;
import com.fisiofino.model.MalaltiaPacient;
import com.fisiofino.model.Pacient;
import com.fisiofino.vista.MenuView;

public class Controller {

    private final MenuView vista;
    private final GestioPacients gestiopacients;

    public Controller(MenuView vista, GestioPacients gestiopacients) {
        this.vista = vista;
        this.gestiopacients = gestiopacients;
    }

    public void inicia() {
        vista.mostraBenvinguda();
        boolean sortir = false;

        while (!sortir) {
            vista.MenuOpcions();
            try {
                String opcio = vista.demanaOpcio();
                if (opcio == null) break;

                switch (opcio.toUpperCase()) {
                    case "1": /************** Crida als mètodes que fan la carregarXml(); ************/
                    /*************** HAS DE COMPLETAR EL CODI ******************/
                    carregarXml();
                        break;
                    case "2": /************** consultarInfoPersonal(); *******************************/ 
                    /*************** HAS DE COMPLETAR EL CODI ******************/
                    consultarInfoPersonal();
                        break;
                    case "3": /************** consultarInfoMedica(); *********************************/   
                    /*************** HAS DE COMPLETAR EL CODI ******************/
                    consultarInfoMedica();
                        break;
                    case "4": /************** consultarTots(); ***************************************/
                    /*************** HAS DE COMPLETAR EL CODI ******************/
                    consultarTots();
                        break;
                    case "5": /************** modificarEstat(); **************************************/
                    /*************** HAS DE COMPLETAR EL CODI ******************/
                    modificarEstat();
                        break;
                    case "X": sortir = true;                break;
                    default:  vista.mostraError("Opció no vàlida");
                }
            } catch (IOException e) {
                vista.mostraError("Error de lectura: " + e.getMessage());
                sortir = true;
            } catch (Exception e) {
                vista.mostraError(e.toString());
            }
        }
        
        vista.mostraMissatge("Fins aviat!");
    }

    // Opció 1: llegeix l'XML i desa a la BD els pacients, les malalties i les malalties de cada pacient
    private void carregarXml() throws SQLException {

        Path xmlFile = Path.of("pacientes_bluebutton.xml");

        List<Pacient> llistaP;
        List<MalaltiaPacient> llistaM;
        try {
            llistaP = LectorXML.llegirPacients(xmlFile);
            llistaM = LectorXML.llegirMalalties(xmlFile);
        } catch (IOException | ParserConfigurationException | SAXException ex) {
            vista.mostraError("No s'ha pogut llegir l'XML: " + ex.getMessage());
            return;
        }

        // 1. Pacients: només s'insereixen els que encara no existeixen (sense duplicats)
        int pacientsNous = 0;
        for (Pacient p : llistaP) {
            if (gestiopacients.findBydniNie(p.getDni()) == null) {
                int id = gestiopacients.CreatePatient(p);
                p.setIdPatient(id);
                pacientsNous++;
            }
        }

        // 2. Malalties i malalties de cada pacient
        int malaltiesNoves = 0;
        int malaltiesPacientNoves = 0;
        int estatsActualitzats = 0;
        for (MalaltiaPacient mp : llistaM) {

            // 2a. Taula disease: només si la malaltia encara no existeix
            if (!gestiopacients.findMalaltia(mp.getCode())) {
                gestiopacients.CreateMalaltia(mp);
                malaltiesNoves++;
            }

            // 2b. Taula patient_disease
            if (gestiopacients.findMalaltiaPacient(mp.getDniPacient(), mp.getCode(), mp.getStatus())) {
                // Ja la té amb el mateix estat: no fem res (així no hi ha dos diagnòstics iguals)
                continue;
            }

            if (gestiopacients.existeixMalaltiaPacient(mp.getDniPacient(), mp.getCode())) {
                // La té però amb un altre estat: actualitzem l'estat
                Pacient p = gestiopacients.findBydniNie(mp.getDniPacient());
                gestiopacients.updateStatus(p.getIdPatient(), mp.getCode(), mp.getStatus());
                estatsActualitzats++;
            } else {
                // No la té: inserim la malaltia del pacient amb el seu estat i tractament
                gestiopacients.CreateMalaltiaPacient(mp);
                malaltiesPacientNoves++;
            }
        }

        vista.mostraMissatge("Càrrega de l'XML finalitzada:");
        vista.mostraMissatge(" - Pacients nous: " + pacientsNous + " de " + llistaP.size());
        vista.mostraMissatge(" - Malalties noves: " + malaltiesNoves);
        vista.mostraMissatge(" - Malalties de pacient noves: " + malaltiesPacientNoves);
        vista.mostraMissatge(" - Estats actualitzats: " + estatsActualitzats);
    }

    // Opció 5: modificar l'estat d'una malaltia d'un pacient concret
    private void modificarEstat() throws IOException, SQLException {
        String dni = demanaDni();
        if (dni == null) return;

        String snomed = vista.demana("Codi SNOMED de la malaltia: ");
        String status = vista.demana("Nou estat (p. ex. Activo, Controlado, Resuelto): ");
        if (snomed == null || snomed.isEmpty() || status == null || status.isEmpty()) {
            vista.mostraError("El codi SNOMED i l'estat no poden estar buits");
            return;
        }

        // Busquem el pacient pel DNI per obtenir-ne l'id
        Pacient p = gestiopacients.findBydniNie(dni);
        if (p == null) {
            vista.mostraError("No existeix cap pacient amb el DNI/NIE " + dni);
            return;
        }

        boolean modificat = gestiopacients.updateStatus(p.getIdPatient(), snomed, status);
        if (modificat) {
            vista.mostraMissatge("Estat modificat correctament");
        } else {
            vista.mostraError("El pacient no té cap malaltia amb el codi " + snomed);
        }
    }

    // Opció 2: informació personal d'un pacient concret
    private void consultarInfoPersonal() throws IOException, SQLException {
        String dni = demanaDni();
        if (dni == null) return;

        Pacient p = gestiopacients.findBydniNie(dni);
        if (p == null) {
            vista.mostraError("No existeix cap pacient amb el DNI/NIE " + dni);
            return;
        }

        vista.mostraPacient(p);
    }

    // Opció 3: informació mèdica (malalties) d'un pacient concret
    private void consultarInfoMedica() throws IOException, SQLException {
        String dni = demanaDni();
        if (dni == null) return;

        // Primer comprovem que el pacient existeix i en mostrem el nom i cognoms
        Pacient p = gestiopacients.findBydniNie(dni);
        if (p == null) {
            vista.mostraError("No existeix cap pacient amb el DNI/NIE " + dni);
            return;
        }

        List<MalaltiaPacient> malalties = gestiopacients.findDiseaseBydniNie(dni);
        vista.mostraMissatge("Pacient: " + p.getGivenName() + " " + p.getFamilyName());
        if (malalties.isEmpty()) {
            vista.mostraMissatge("El pacient no té cap malaltia registrada");
            return;
        }

        vista.mostraMalaltiesPacient(malalties);
    }

    // Opció 4: tots els pacients
    private void consultarTots() throws SQLException {
        List<Pacient> pacients = gestiopacients.findAllPacients();
        if (pacients.isEmpty()) {
            vista.mostraMissatge("No hi ha cap pacient a la base de dades");
            return;
        }

        vista.mostraPacients(pacients);
    }

    // Demana el DNI/NIE per pantalla i en valida el format.
    // DNI: 8 xifres + lletra (12345678A). NIE: X/Y/Z + 7 xifres + lletra (X1234567A).
    // Retorna el DNI en majúscules, o null si el format no és correcte.
    private String demanaDni() throws IOException {
        String dni = vista.demana("Escriu el DNI/NIE del pacient: ");

        if (dni == null || !dni.toUpperCase().matches("[0-9XYZ][0-9]{7}[A-Z]")) {
            vista.mostraError("Format de DNI/NIE no vàlid");
            return null;
        }

        return dni.toUpperCase();
    }


}
