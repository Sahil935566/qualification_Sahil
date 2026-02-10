package com.example.bfhl.controller;

import com.example.bfhl.dto.ApiResponse;
import com.example.bfhl.service.AIService;
import com.example.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class BfhlController {

    @Value("${official.email}")
    private String email;

    @Autowired
    private BfhlService service;

    @Autowired
    private AIService aiService;

    @GetMapping("/health")
    public ApiResponse<Void> health() {
        return new ApiResponse<>(true, email, null);
    }

    @PostMapping("/bfhl")
    public ResponseEntity<?> bfhl(@RequestBody Map<String, Object> body) {

        int count = body.size();
        if (count != 1) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(false, email, "Please send only one operation at a time")
            );
        }

        try {
            if (body.containsKey("fibonacci"))
                return ResponseEntity.ok(
                        new ApiResponse<>(true, email,
                                service.getFibonacci((int) body.get("fibonacci")))
                );

            if (body.containsKey("prime"))
                return ResponseEntity.ok(
                        new ApiResponse<>(true, email,
                                service.filterPrimes((List<Integer>) body.get("prime")))
                );

            if (body.containsKey("lcm"))
                return ResponseEntity.ok(
                        new ApiResponse<>(true, email,
                                service.getLCM((List<Integer>) body.get("lcm")))
                );

            if (body.containsKey("hcf"))
                return ResponseEntity.ok(
                        new ApiResponse<>(true, email,
                                service.getHCF((List<Integer>) body.get("hcf")))
                );

            if (body.containsKey("AI"))
                return ResponseEntity.ok(
                        new ApiResponse<>(true, email,
                                aiService.getAIAnswer((String) body.get("AI")))
                );

            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(false, email, "Invalid key")
            );

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    new ApiResponse<>(false, email, e.getMessage())
            );
        }
    }
}
