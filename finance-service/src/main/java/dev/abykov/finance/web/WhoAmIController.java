package dev.abykov.finance.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WhoAmIController {

    @GetMapping("/whoami")
    public Map<String, Object> whoAmI(
            @AuthenticationPrincipal Saml2AuthenticatedPrincipal principal
    ) {
        return Map.of(
                "name", principal.getName(),
                "attributes", principal.getAttributes()
        );
    }

    @GetMapping("/")
    public Map<String, String> root() {
        return Map.of("status", "ok", "hint", "open /whoami after SAML login");
    }
}
