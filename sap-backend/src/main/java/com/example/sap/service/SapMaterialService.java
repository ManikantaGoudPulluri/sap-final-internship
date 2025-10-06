package com.example.sap.service;

import com.example.sap.model.Material;
import com.example.sap.model.SapMaterialResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

@Service
public class SapMaterialService {

    private static final Logger log = LoggerFactory.getLogger(SapMaterialService.class);

    @Value("${sap.s4hana.url}")
    private String baseUrl;

    @Value("${sap.s4hana.username}")
    private String username;

    @Value("${sap.s4hana.password}")
    private String password;

    @Value("${sap.s4hana.service}")
    private String service;

    private final WebClient webClient;

    public SapMaterialService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public Flux<Material> fetchMaterials() {
        if (isBlank(baseUrl) || isBlank(username) || isBlank(password)) {
            log.warn("⚠️ S/4HANA configuration missing, returning demo data.");
            return getDemoMaterials();
        }

        String endpoint = baseUrl + service + "/ymaraSet?$top=10&$format=json";
        log.info("📡 Calling S/4HANA endpoint: {}", endpoint);

        return webClient.get()
                .uri(endpoint)
                .headers(h -> h.setBasicAuth(username, password, StandardCharsets.UTF_8))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(SapMaterialResponse.class)
                .flatMapMany(wrapper -> {
                    if (wrapper == null || wrapper.getD() == null || wrapper.getD().getResults() == null) {
                        log.warn("⚠️ Empty response from S/4HANA, using demo fallback.");
                        return getDemoMaterials();
                    }

                    return Flux.fromIterable(wrapper.getD().getResults())
                            .filter(Objects::nonNull)
                            .map(m -> new Material(
                                    m.getMatnr(),
                                    m.getErsda(),
                                    m.getErnam(),
                                    m.getPstat(),
                                    m.getMtart(),
                                    m.getMbrsh(),
                                    m.getMatkl()
                            ));
                })
                .onErrorResume(e -> {
                    log.error("❌ Error fetching from S/4HANA: {}", e.getMessage());
                    return getDemoMaterials();
                });
    }

    private Flux<Material> getDemoMaterials() {
        return Flux.just(
                new Material("MAT-1001", "2024-01-01", "ADMIN", "A", "RAW", "MFG", "D100"),
                new Material("MAT-1002", "2024-02-01", "TEST", "B", "FG", "SALE", "D200"),
                new Material("MAT-1003", "2024-03-01", "USER", "C", "SPARE", "PUR", "D300")
        );
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
