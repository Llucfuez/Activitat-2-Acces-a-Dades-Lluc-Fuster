package com.fisiofino.model;

import java.time.LocalDate;

/*
 * Model (la "M" de MVC): representa un pacient de la clínica.
 * Cada objecte equival a una fila de la taula patient de la base de dades.
 *
 * És una classe de dades simple: té atributs, constructor, getters i toString, però cap
 * lògica ni accés a la base de dades (d'això s'ocupa GestioPacients).
 */

public class Pacient {

    // id generat per la base de dades (SERIAL). Val 0 mentre el pacient encara no s'ha desat.
    private int idPatient;
    private String givenName;
    private String familyName;
    private String dni;
    private LocalDate birthDate;
    private String gender;
    private String address;
    private String city;
    private String postalCode;
    private String country;
    private String telephone;
    private String email;

    // Constructor buit: el fa servir LectorXML (new Pacient()) i després omple els camps amb els setters.
    public Pacient() {
    }

    // Constructor sense id: per als pacients llegits de l'XML, que encara no són a la BD.
    public Pacient(String givenName, String familyName, String dni, LocalDate birthDate,
                   String gender, String address, String city, String postalCode,
                   String country, String telephone, String email) {
        this.givenName = givenName;
        this.familyName = familyName;
        this.dni = dni;
        this.birthDate = birthDate;
        this.gender = gender;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
        this.telephone = telephone;
        this.email = email;
    }

    // Constructor amb id: per als pacients llegits de la BD.
    public Pacient(int idPatient, String givenName, String familyName, String dni,
                   LocalDate birthDate, String gender, String address, String city,
                   String postalCode, String country, String telephone, String email) {
        this(givenName, familyName, dni, birthDate, gender, address, city,
                postalCode, country, telephone, email);
        this.idPatient = idPatient;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public String getGivenName() {
        return givenName;
    }

    public String getFamilyName() {
        return familyName;
    }

    public String getDni() {
        return dni;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public void setGivenName(String givenName) {
        this.givenName = givenName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Pacient{" +
                "idPatient=" + idPatient +
                ", givenName='" + givenName + '\'' +
                ", familyName='" + familyName + '\'' +
                ", dni='" + dni + '\'' +
                ", birthDate=" + birthDate +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", postalCode='" + postalCode + '\'' +
                ", country='" + country + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}