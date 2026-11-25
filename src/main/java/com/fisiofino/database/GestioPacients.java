package com.fisiofino.database;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.fisiofino.model.MalaltiaPacient;
import com.fisiofino.model.Pacient;

public class GestioPacients {

//Apartat 1: Insercions a partir del XML
       public int CreatePatient(Pacient p) throws SQLException {

        int idPacient = 0;

        String sql = "INSERT INTO patient (given_name, family_name, nif, birth_date, gender, "
           + "address, city, postal_code, country, telephone, email) "
           + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Connexio.getConnexio();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getGivenName());
            ps.setString(2, p.getFamilyName());
            ps.setString(3, p.getDni());
            ps.setDate(4, java.sql.Date.valueOf(p.getBirthDate()));
            ps.setString(5, p.getGender());
            ps.setString(6, p.getAddress());
            ps.setString(7, p.getCity());
            ps.setString(8, p.getPostalCode());
            ps.setString(9, p.getCountry());
            ps.setString(10, p.getTelephone());
            ps.setString(11, p.getEmail());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    idPacient = rs.getInt("id_patient");
                }
            }
        }

        return idPacient;
    }

    public boolean CreateMalaltia(MalaltiaPacient mp) throws SQLException {

        boolean malaltiaCreada = false;

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "INSERT INTO disease (snomed_code, name_disease) VALUES (?, ?)";
        try(Connection con = Connexio.getConnexio();
            PreparedStatement ps = con.prepareStatement(sql)){

                ps.setString(1, mp.getCode());
                ps.setString(2, mp.getName());

                int filesAfectades = ps.executeUpdate();
                malaltiaCreada = filesAfectades > 0;
        }
        
        return malaltiaCreada;
    }    

    public boolean CreateMalaltiaPacient(MalaltiaPacient mp) throws SQLException {

        boolean malaltiaPacientCreada = false;

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "INSERT INTO patient_disease (id_patient, snomed_code, status, treatment) "
           + "VALUES ((SELECT id_patient FROM patient WHERE nif = ?), ?, ?, ?)";
        
        return malaltiaPacientCreada;
    }    

//Apartat 2: Cerca de pacient per DNI
    public Pacient findBydniNie(String dni_nie) throws SQLException {
            
        Pacient p = null;

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "SELECT id_patient, given_name, family_name, nif, birth_date, gender, "
           + "address, city, postal_code, country, telephone, email "
           + "FROM patient WHERE nif = ?";

        return  p;
    }

//Apartat 3: Malalties del pacient
    public List<MalaltiaPacient> findDiseaseBydniNie(String dni_nie) throws SQLException {
        List<MalaltiaPacient> malaltiespacient = new ArrayList<MalaltiaPacient>();

        /**************** HAS DE COMPLETAR EL CODI *******************/    
        String sql = "SELECT p.given_name, p.family_name, d.snomed_code, d.name_disease, "
           + "pd.status, pd.treatment "
           + "FROM patient p "
           + "JOIN patient_disease pd ON p.id_patient = pd.id_patient "
           + "JOIN disease d ON pd.snomed_code = d.snomed_code "
           + "WHERE p.nif = ?";

        return malaltiespacient;
    }

//Apartat 4: Llistar tots els pacients
    public List<Pacient> findAllPacients () throws SQLException {
        List<Pacient> pacients = new ArrayList<>();

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "SELECT id_patient, given_name, family_name, nif, birth_date, gender, "
           + "address, city, postal_code, country, telephone, email FROM patient";

        return pacients;
    }

//Apartat 5: Modificar l'estat d'una malaltia d'un pacient
    public boolean updateStatus (int idPacient, String snomedCode, String status) throws SQLException {
        boolean modificat = false;

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "UPDATE patient_disease SET status = ? WHERE id_patient = ? AND snomed_code = ?";


        return  modificat;
    }

// funcions i mètodes accesoris i necessaris per saber si s'ha d'insertar o modificar    
    public boolean findMalaltia (String SnomedCode) throws SQLException {
        boolean esMalaltia = false;
        
        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "SELECT 1 FROM disease WHERE snomed_code = ?";
        
        return esMalaltia;
    }

    public boolean findMalaltiaPacient (String dniPacient, String SnomedCode, String status) throws SQLException {
        boolean esMalaltiaPacient = false;

        /**************** HAS DE COMPLETAR EL CODI *******************/
        String sql = "SELECT 1 FROM patient_disease pd "
           + "JOIN patient p ON p.id_patient = pd.id_patient "
           + "WHERE p.nif = ? AND pd.snomed_code = ? AND pd.status = ?";
        
        return esMalaltiaPacient;
    }


}
