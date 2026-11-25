package com.fisiofino.controlador;

import java.io.IOException;
import java.nio.file.Path;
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
                        break;
                    case "4": /************** consultarTots(); ***************************************/         
                    /*************** HAS DE COMPLETAR EL CODI ******************/ 
                        break;
                    case "5": /************** modificarEstat(); **************************************/        
                    /*************** HAS DE COMPLETAR EL CODI ******************/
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

    private void carregarXml(){

        Path xmlFile = Path.of("pacientes_bluebutton");

        try{
            List<Pacient> llistaP = LectorXML.llegirPacients(xmlFile);
            if(llistaP != null){
                for(Pacient item: llistaP){
                    System.out.println(item);
                }
            }

            List<MalaltiaPacient> llistaM = LectorXML.llegirMalalties(xmlFile);
            if(llistaM != null){
                for(MalaltiaPacient item: llistaM){
                    System.out.println(item);
                }
            }


        } catch (IOException ex) {
            System.out.println("Missatge: " + ex.getMessage());
        } catch (ParserConfigurationException ex){
            System.out.println("Missatge: " + ex.getMessage());
        } catch (SAXException ex) {
            System.out.println("Missatge: " + ex.getMessage());
        } catch (Exception ex){
            System.out.println("Missatge: " + ex.getMessage());
        }
    }

    private void consultarInfoPersonal(){
        MenuView menuView = new MenuView(); 
        
        try{
            String dni = menuView.demana("Escriu el DNI de la persona a Consultar");
        } catch (IOException ex){
            System.out.println("Missatge: " + ex.getMessage());
        }
    }


}
