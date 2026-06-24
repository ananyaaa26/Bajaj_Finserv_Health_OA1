package com.ananya.bfhl.service;

import com.ananya.bfhl.dto.BfhlRequest;
import com.ananya.bfhl.dto.BfhlResponse;

public interface BfhlService {

    BfhlResponse processData(BfhlRequest request);

}