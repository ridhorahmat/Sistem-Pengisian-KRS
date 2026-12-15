package com.srss.frontendmahasiswa.model;

import java.util.List;

public class KRSResponse {

    private Status status;
    private List<KRS> krsList;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<KRS> getKrsList() {
        return krsList;
    }

    public void setKrsList(List<KRS> krsList) {
        this.krsList = krsList;
    }

    public static class Status {

        private int responseCode;
        private String responseMessage;

        public int getResponseCode() {
            return responseCode;
        }

        public void setResponseCode(int responseCode) {
            this.responseCode = responseCode;
        }

        public String getResponseMessage() {
            return responseMessage;
        }

        public void setResponseMessage(String responseMessage) {
            this.responseMessage = responseMessage;
        }
    }
}
