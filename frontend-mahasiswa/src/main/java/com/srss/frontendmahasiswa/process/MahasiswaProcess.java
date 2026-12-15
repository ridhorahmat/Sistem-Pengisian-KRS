package com.srss.frontendmahasiswa.process;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.srss.frontendmahasiswa.model.Mahasiswa;

@Component
public class MahasiswaProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String API_URL = "http://localhost:8090/mahasiswa";

    // Mengambil seluruh data mahasiswa
    public List<Mahasiswa> getAllMahasiswa() {

        String url = API_URL + "/getAll";

        ResponseEntity<APIResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<APIResponse>() {}
                );

        if (response.getBody() == null ||
                response.getBody().getMahasiswaList() == null) {
            throw new RuntimeException("Response backend kosong");
        }

        return response.getBody().getMahasiswaList();
    }

    // Mengambil mahasiswa berdasarkan NIM
    public Mahasiswa getMahasiswaByNim(String nim) {

        String url = API_URL + "/getById/" + nim;

        ResponseEntity<APIResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<APIResponse>() {}
                );

        if (response.getBody() == null ||
                response.getBody().getMahasiswaList() == null ||
                response.getBody().getMahasiswaList().isEmpty()) {

            throw new RuntimeException("Data mahasiswa tidak ditemukan");
        }

        return response.getBody().getMahasiswaList().get(0);
    }

    // Menambahkan mahasiswa
    public void tambahMahasiswa(Mahasiswa mahasiswa) {

        String url = API_URL + "/add";

        restTemplate.postForObject(
                url,
                mahasiswa,
                Object.class
        );
    }

    // Mengubah mahasiswa
    public void updateMahasiswa(String nim, Mahasiswa mahasiswa) {

        String url = API_URL + "/update/" + nim;

        restTemplate.put(url, mahasiswa);
    }

    // Menghapus mahasiswa
    public void hapusMahasiswa(String nim) {

        String url = API_URL + "/deleteById/" + nim;

        restTemplate.delete(url);
    }

    // Struktur response JSON dari backend
    public static class APIResponse {

        private Status status;
        private List<Mahasiswa> mahasiswaList;

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }

        public List<Mahasiswa> getMahasiswaList() {
            return mahasiswaList;
        }

        public void setMahasiswaList(List<Mahasiswa> mahasiswaList) {
            this.mahasiswaList = mahasiswaList;
        }
    }

    // Struktur status response backend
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
