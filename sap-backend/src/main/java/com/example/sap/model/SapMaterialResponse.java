package com.example.sap.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class SapMaterialResponse {

    @JsonProperty("d")
    private D d;

    public D getD() {
        return d;
    }

    public void setD(D d) {
        this.d = d;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class D {
        @JsonProperty("results")
        private List<Result> results;

        public List<Result> getResults() {
            return results;
        }

        public void setResults(List<Result> results) {
            this.results = results;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {

        @JsonProperty("Matnr")
        private String Matnr;

        @JsonProperty("Mtart")
        private String Mtart;

        @JsonProperty("Mbrsh")
        private String Mbrsh;

        @JsonProperty("Ernam")
        private String Ernam;

        @JsonProperty("Ersda")
        private String Ersda;

        @JsonProperty("Pstat")
        private String Pstat;

        @JsonProperty("Matkl")
        private String Matkl;

        // --- Getters ---
        public String getMatnr() { return Matnr; }
        public String getMtart() { return Mtart; }
        public String getMbrsh() { return Mbrsh; }
        public String getErnam() { return Ernam; }
        public String getErsda() { return Ersda; }
        public String getPstat() { return Pstat; }
        public String getMatkl() { return Matkl; }

        // --- Setters ---
        public void setMatnr(String matnr) { Matnr = matnr; }
        public void setMtart(String mtart) { Mtart = mtart; }
        public void setMbrsh(String mbrsh) { Mbrsh = mbrsh; }
        public void setErnam(String ernam) { Ernam = ernam; }
        public void setErsda(String ersda) { Ersda = ersda; }
        public void setPstat(String pstat) { Pstat = pstat; }
        public void setMatkl(String matkl) { Matkl = matkl; }
    }
}
