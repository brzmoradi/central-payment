package ir.tamin.finance.payment.client.impl;

import ir.tamin.finance.payment.client.TokenResolver;
import ir.tamin.finance.payment.client.dto.TokenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefahBankTokenResolver implements TokenResolver {


    @Override
    public TokenResponse getToken() {
        return null;
    }
}
