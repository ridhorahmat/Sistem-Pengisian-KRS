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
import com.srss.frontendmahasiswa.model.Mahasiswa;
import com.srss.frontendmahasiswa.model.MahasiswaResponse;
import com.srss.frontendmahasiswa.model.Status;

@Component
public class MahasiswaProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String srssUrl = "http://localhost:8090";

    // Mengambil semua data mahasiswa
    public MahasiswaResponse getAllMahasiswa() throws Exception {
        MahasiswaResponse mahasiswaResponse = new MahasiswaResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mahasiswa/getAll";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<MahasiswaResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    MahasiswaResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    mahasiswaResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(MahasiswaResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return mahasiswaResponse;
    }

    // Mengambil mahasiswa berdasarkan ID
    public MahasiswaResponse getMahasiswaById(String id) throws Exception {
        MahasiswaResponse mahasiswaResponse = new MahasiswaResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mahasiswa/getById/" + id;
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<MahasiswaResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    MahasiswaResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    mahasiswaResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(MahasiswaResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return mahasiswaResponse;
    }

    // Menyimpan data mahasiswa
    public Status saveMahasiswa(Mahasiswa mahasiswa) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mahasiswa/add";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(mahasiswa, headers);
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

    // Mengubah data mahasiswa
    public Status updateMahasiswa(Mahasiswa mahasiswa) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mahasiswa/update/" + mahasiswa.getNim();
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(mahasiswa, headers);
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

    // Menghapus data mahasiswa
    public Status deleteMahasiswaById(String id) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mahasiswa/deleteById/" + id;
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
