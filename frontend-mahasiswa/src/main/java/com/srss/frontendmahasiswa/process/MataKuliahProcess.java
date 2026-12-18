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
import com.srss.frontendmahasiswa.model.MataKuliah;
import com.srss.frontendmahasiswa.model.MataKuliahResponse;
import com.srss.frontendmahasiswa.model.Status;

@Component
public class MataKuliahProcess {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String srssUrl = "http://localhost:8090";

    // Mengambil semua data mata kuliah
    public MataKuliahResponse getAllMataKuliah() throws Exception {
        MataKuliahResponse mataKuliahResponse = new MataKuliahResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mata-kuliah/getAll";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<MataKuliahResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    MataKuliahResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    mataKuliahResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(MataKuliahResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return mataKuliahResponse;
    }

    // Mengambil mata kuliah berdasarkan ID
    public MataKuliahResponse getMataKuliahById(String id) throws Exception {
        MataKuliahResponse mataKuliahResponse = new MataKuliahResponse();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mata-kuliah/getById/" + id;
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<MataKuliahResponse> response = null;

        try {
            response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.GET,
                    entity,
                    MataKuliahResponse.class);
            if (response != null) {
                if (response.getBody().getStatus().getResponseCode() == 200) {
                    mataKuliahResponse = response.getBody();
                }
            }
        } catch (HttpClientErrorException | HttpServerErrorException he) {
            throw new ServiceException(he.getResponseBodyAs(MataKuliahResponse.class).getStatus().getResponseMessage());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        return mataKuliahResponse;
    }

    // Menyimpan data mata kuliah
    public Status saveMataKuliah(MataKuliah mataKuliah) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mata-kuliah/add";
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(mataKuliah, headers);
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

    // Mengubah data mata kuliah
    public Status updateMataKuliah(MataKuliah mataKuliah) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mata-kuliah/update/" + mataKuliah.getKodeMataKuliah();
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        HttpEntity<?> entity = new HttpEntity<>(mataKuliah, headers);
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

    // Menghapus data mata kuliah
    public Status deleteMataKuliahById(String id) throws Exception {
        Status status = new Status();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String url = srssUrl + "/mata-kuliah/deleteById/" + id;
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
