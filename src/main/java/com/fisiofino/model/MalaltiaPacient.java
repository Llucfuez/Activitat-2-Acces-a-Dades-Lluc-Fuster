package com.fisiofino.model;

public class MalaltiaPacient {

    private String dniPacient;
    private String code;     
    private String name;      
    private String status;
    private String treatment;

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
