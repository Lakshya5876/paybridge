package com.paybridge.service;

import com.paybridge.model.Merchant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class MerchantService {

    private final Map<String, Merchant> merchants = new ConcurrentHashMap<>();

    public Merchant register(Merchant merchant) {
        merchants.put(merchant.getMerchantId(), merchant);
        return merchant;
    }

    public Merchant findById(String merchantId) {
        return merchants.get(merchantId);
    }
}
