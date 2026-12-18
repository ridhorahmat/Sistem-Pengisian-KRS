package com.srss.frontendmahasiswa.process;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.srss.frontendmahasiswa.exception.ServiceException;
import com.srss.frontendmahasiswa.model.Nilai;
import com.srss.frontendmahasiswa.model.NilaiResponse;
import com.srss.frontendmahasiswa.model.Status;

@Component
public class NilaiProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String srssUrl = "http://localhost:8090";

    // Mengambil semua data nilai
    public NilaiResponse getAllNilai() throws Exception {
        NilaiResponse nilaiResponse = new NilaiResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/nilai/getAll";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<NilaiResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    NilaiResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    nilaiResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(NilaiResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return nilaiResponse;
    }

    // Mengambil nilai berdasarkan ID
    public NilaiResponse getNilaiById(Long id) throws Exception {
        NilaiResponse nilaiResponse = new NilaiResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/nilai/getById";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url)
                .queryParam("id", id);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<NilaiResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    NilaiResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    nilaiResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(NilaiResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return nilaiResponse;
    }

    // Menyimpan data nilai
    public Status saveNilai(Nilai nilai) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/nilai/add";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(nilai, headers);
        ResponseEntity<Status> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.POST,
                    entity,
                    Status.class);
            if (response != null) {
                if (response.getBody().getResponseCode() == 200) {
                    status = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(Status.class).getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return status;
    }

    // Mengubah data nilai
    public Status updateNilai(Nilai nilai) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/nilai/update/" + nilai.getId();
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(nilai, headers);
        ResponseEntity<Status> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.PUT,
                    entity,
                    Status.class);
            if (response != null) {
                if (response.getBody().getResponseCode() == 200) {
                    status = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(Status.class).getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return status;
    }

    // Menghapus data nilai
    public Status deleteNilaiById(Long id) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/nilai/deleteById/" + id;
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<Status> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.DELETE,
                    entity,
                    Status.class);
            if (response != null) {
                if (response.getBody().getResponseCode() == 200) {
                    status = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(Status.class).getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return status;
    }
}
