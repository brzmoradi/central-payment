package ir.tamin.finance.payment.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.service.UserService;
import ir.tamin.portal.model.org.User;
import ir.tamin.springframework.logging.logger.AppLogger;
import ir.tamin.springframework.security.model.AccessTokenData;
import ir.tamin.springframework.security.tokenmanager.AccessTokenManager;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final AppLogger appLogger;
    private final Environment environment;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final AccessTokenManager accessTokenManager;

    @Cacheable(value = CacheKeyConstants.USER_CACHE_NAME, key = "#username")
    public User getUserByUsername(String username) {
        try {
            String userInfoUrl = environment.getProperty("user.base").replace("{nationalCode}", username);
            URI uri = new URI(userInfoUrl);
            AccessTokenData accessTokenData = accessTokenManager.requestTokenWithClientCredentials(uri);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("Authorization", String.format("Bearer %s", accessTokenData.getAccessToken()));
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<String> exchange = this.restTemplate.exchange(userInfoUrl, HttpMethod.GET, entity, String.class);

            JSONObject jsonObject = new JSONObject(exchange.getBody());
            return objectMapper.readValue(jsonObject.get("data").toString(), User.class);
        } catch (Exception e) {
            e.printStackTrace();
            appLogger.infoLog(
                    "get-user-exception",
                    "get-user-exception",
                    username,
                    e.getMessage()
            );
            throw new BusinessException("ex.global.exception.get.user", username);
        }
    }


}
