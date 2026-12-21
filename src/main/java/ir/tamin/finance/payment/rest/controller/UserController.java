package ir.tamin.finance.payment.rest.controller;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.service.UserService;
import ir.tamin.finance.payment.util.ResponseHelper;
import ir.tamin.portal.model.org.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/${central-payment.version}/users")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    private final UserService userService;

    @GetMapping("/current")
    public ResponseEntity<?> getCurrentUser(@AuthenticationPrincipal Jwt jwt) {
        if (jwt == null) {
            return ResponseHelper.of(HttpStatus.UNAUTHORIZED, "JWT token is missing");
        }

        String username = jwt.getClaimAsString("sub");
        if (username == null || username.isEmpty()) {
            return ResponseHelper.of(HttpStatus.UNAUTHORIZED, "JWT token does not contain 'sub' claim");
        }

        try {
            User user = userService.getUserByUsername(username);
            return ResponseHelper.ok(user);
        } catch (Exception e) {
            return ResponseHelper.of(HttpStatus.UNAUTHORIZED, "Failed to retrieve user: " + e.getMessage());
        }
    }

}
