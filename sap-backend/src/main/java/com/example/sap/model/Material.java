package com.example.sap.model;

public class Material {

    private String matnr;
    private String ersda;
    private String ernam;
    private String pstat;
    private String mtart;
    private String mbrsh;
    private String matkl;

    // --- Constructor ---
    public Material(String matnr, String ersda, String ernam,
                    String pstat, String mtart, String mbrsh, String matkl) {
        this.matnr = matnr;
        this.ersda = ersda;
        this.ernam = ernam;
        this.pstat = pstat;
        this.mtart = mtart;
        this.mbrsh = mbrsh;
        this.matkl = matkl;
    }

    // --- Getters ---
    public String getMatnr() { return matnr; }
    public String getErsda() { return ersda; }
    public String getErnam() { return ernam; }
    public String getPstat() { return pstat; }
    public String getMtart() { return mtart; }
    public String getMbrsh() { return mbrsh; }
    public String getMatkl() { return matkl; }

    // --- Setters ---
    public void setMatnr(String matnr) { this.matnr = matnr; }
    public void setErsda(String ersda) { this.ersda = ersda; }
    public void setErnam(String ernam) { this.ernam = ernam; }
    public void setPstat(String pstat) { this.pstat = pstat; }
    public void setMtart(String mtart) { this.mtart = mtart; }
    public void setMbrsh(String mbrsh) { this.mbrsh = mbrsh; }
    public void setMatkl(String matkl) { this.matkl = matkl; }
}
