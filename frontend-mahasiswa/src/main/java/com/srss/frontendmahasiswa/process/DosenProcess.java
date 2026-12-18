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
import com.srss.frontendmahasiswa.model.Dosen;
import com.srss.frontendmahasiswa.model.DosenResponse;
import com.srss.frontendmahasiswa.model.Status;

@Component
public class DosenProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String srssUrl = "http://localhost:8090";

    // Mengambil semua data dosen
    public DosenResponse getAllDosen() throws Exception {
        DosenResponse dosenResponse = new DosenResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/dosen/getAll";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<DosenResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    DosenResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    dosenResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(DosenResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return dosenResponse;
    }

    // Mengambil dosen berdasarkan ID
    public DosenResponse getDosenById(String id) throws Exception {
        DosenResponse dosenResponse = new DosenResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/dosen/getById/" + id;
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<DosenResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    DosenResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    dosenResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(DosenResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return dosenResponse;
    }

    // Menyimpan data dosen
    public Status saveDosen(Dosen dosen) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/dosen/add";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(dosen, headers);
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

    // Mengubah data dosen
    public Status updateDosen(Dosen dosen) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/dosen/update/" + dosen.getNidn();
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(dosen, headers);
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

    // Menghapus data dosen
    public Status deleteDosenById(String id) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/dosen/deleteById/" + id;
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
