package com.srss.frontendmahasiswa.process;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.srss.frontendmahasiswa.model.MataKuliah;
import com.srss.frontendmahasiswa.model.MataKuliahResponse;

@Component
public class MataKuliahProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String API_URL =
            "http://localhost:8090/mata-kuliah";

    // Mengambil seluruh data mata kuliah
    public List<MataKuliah> getAllMataKuliah() {

        String url = API_URL + "/getAll";

        ResponseEntity<MataKuliahResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<MataKuliahResponse>() {}
                );

        if (response.getBody() == null ||
                response.getBody().getMataKuliahList() == null) {

            throw new RuntimeException(
                    "Response backend mata kuliah kosong");
        }

        return response.getBody().getMataKuliahList();
    }
}
