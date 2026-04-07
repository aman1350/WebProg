package org.example.motorvognregister;

public class Motorvogn {
    private String bilMerke;
    private String aarsModell;
    private String eier;
    private String email;
    private String tlfNr;

    public Motorvogn(String bilMerke, String aarsModell, String eier, String email, String tlfNr) {
        this.bilMerke = bilMerke;
        this.aarsModell = aarsModell;
        this.eier = eier;
        this.email = email;
        this.tlfNr = tlfNr;
    }
    public Motorvogn(){}

    public String getBilMerke() {
        return bilMerke;
    }

    public void setBilMerke(String bilMerke) {
        this.bilMerke = bilMerke;
    }

    public String getAarsModell() {
        return aarsModell;
    }

    public void setAarsModell(String aarsModell) {
        this.aarsModell = aarsModell;
    }

    public String getEier() {
        return eier;
    }

    public void setEier(String eier) {
        this.eier = eier;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTlfNr() {
        return tlfNr;
    }

    public void setTlfNr(String tlfNr) {
        this.tlfNr = tlfNr;
    }
}
