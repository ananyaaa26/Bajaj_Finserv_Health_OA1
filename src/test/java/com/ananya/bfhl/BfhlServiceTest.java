package com.ananya.bfhl;

import com.ananya.bfhl.dto.BfhlRequest;
import com.ananya.bfhl.dto.BfhlResponse;
import com.ananya.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    void testSumCalculation() {

        BfhlRequest request = new BfhlRequest();

        request.setData(
                List.of("a", "1", "334", "4", "R", "$")
        );

        BfhlResponse response =
                bfhlService.processData(request);

        assertEquals("339", response.getSum());
    }
}