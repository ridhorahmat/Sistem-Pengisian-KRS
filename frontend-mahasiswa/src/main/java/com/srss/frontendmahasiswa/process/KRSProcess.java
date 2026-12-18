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
import com.srss.frontendmahasiswa.model.KRS;
import com.srss.frontendmahasiswa.model.KRSResponse;
import com.srss.frontendmahasiswa.model.Status;

@Component
public class KRSProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String srssUrl = "http://localhost:8090";

    // Mengambil semua data KRS
    public KRSResponse getAllKRS() throws Exception {
        KRSResponse krsResponse = new KRSResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/krs/getAll";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<KRSResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    KRSResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    krsResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(KRSResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return krsResponse;
    }

    // Mengambil KRS berdasarkan ID
    public KRSResponse getKRSById(Long id) throws Exception {
        KRSResponse krsResponse = new KRSResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/krs/getById";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url)
                .queryParam("id", id);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<KRSResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    KRSResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    krsResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(KRSResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return krsResponse;
    }

    // Menyimpan data KRS
    public Status saveKRS(KRS krs) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/krs/add";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(krs, headers);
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

    // Mengubah data KRS
    public Status updateKRS(KRS krs) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/krs/update/" + krs.getId();
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(krs, headers);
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

    // Menghapus data KRS
    public Status deleteKRSById(Long id) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/krs/deleteById/" + id;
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
