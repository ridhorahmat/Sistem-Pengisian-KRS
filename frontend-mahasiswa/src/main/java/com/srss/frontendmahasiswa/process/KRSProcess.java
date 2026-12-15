package com.srss.frontendmahasiswa.process;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.srss.frontendmahasiswa.model.KRS;
import com.srss.frontendmahasiswa.model.KRSResponse;

@Component
public class KRSProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String API_URL = "http://localhost:8090/krs";

    // Mengambil seluruh data KRS
    public List<KRS> getAllKRS() {

        String url = API_URL + "/getAll";

        ResponseEntity<KRSResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<KRSResponse>() {}
                );

        if (response.getBody() == null ||
                response.getBody().getKrsList() == null) {
            throw new RuntimeException("Response backend kosong");
        }

        return response.getBody().getKrsList();
    }

    // Mengambil KRS berdasarkan ID
    public KRS getKRSById(Long id) {

        String url = API_URL + "/getById/" + id;

        ResponseEntity<KRSResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<KRSResponse>() {}
                );

        if (response.getBody() == null ||
                response.getBody().getKrsList() == null ||
                response.getBody().getKrsList().isEmpty()) {

            throw new RuntimeException("Data KRS tidak ditemukan");
        }

        return response.getBody().getKrsList().get(0);
    }

    // Menambahkan KRS
    public void tambahKRS(KRS krs) {

        String url = API_URL + "/add";

        restTemplate.postForObject(
                url,
                krs,
                Object.class
        );
    }

    // Mengubah KRS
    public void updateKRS(Long id, KRS krs) {

        String url = API_URL + "/update/" + id;

        restTemplate.put(url, krs);
    }

    // Menghapus KRS
    public void hapusKRS(Long id) {

        String url = API_URL + "/deleteById/" + id;

        restTemplate.delete(url);
    }
}
