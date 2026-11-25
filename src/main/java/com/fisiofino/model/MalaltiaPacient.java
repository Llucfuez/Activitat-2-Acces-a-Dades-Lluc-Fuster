package com.fisiofino.model;

/*
 * Model: representa una malaltia d'un pacient concret.
 * Uneix informació de les taules disease (codi i nom) i patient_disease (estat i tractament),
 * i guarda el DNI/NIE del pacient al qual pertany.
 *
 * Igual que Pacient, és una classe de dades simple: atributs, constructor, getters i toString.
 */

public class MalaltiaPacient {

    private String dniPacient;
    private String code;      // codi SNOMED de la malaltia
    private String name;      // nom de la malaltia
    private String status;
    private String treatment;

    // Constructor buit: el fa servir LectorXML (new MalaltiaPacient()) i després omple els camps amb els setters.
    public MalaltiaPacient() {
    }

    public MalaltiaPacient(String dniPacient, String code, String name,
                           String status, String treatment) {
        this.dniPacient = dniPacient;
        this.code = code;
        this.name = name;
        this.status = status;
        this.treatment = treatment;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getDniPacient() {
        return dniPacient;
    }

    public String getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public void setDniPacient(String dniPacient) {
        this.dniPacient = dniPacient;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "MalaltiaPacient{" +
                "dniPacient='" + dniPacient + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", treatment='" + treatment + '\'' +
                '}';
    }
}