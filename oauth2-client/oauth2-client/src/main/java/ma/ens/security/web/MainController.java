package ma.ens.security.web;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String homePage() {
        return "home";
    }

    @GetMapping("/signin")
    public String loginPage() {
        return "signin";
    }

    @GetMapping("/profile")
    public String userProfile(@AuthenticationPrincipal OAuth2User principal, Model model) {
        Map<String, Object> userData = extractUserData(principal);

        model.addAttribute("fullName", userData.get("name"));
        model.addAttribute("emailAddress", userData.get("email"));
        model.addAttribute("avatar", userData.get("picture"));

        return "profile";
    }

    private Map<String, Object> extractUserData(OAuth2User principal) {
        String name = readAttribute(principal, "name");
        String email = readAttribute(principal, "email");
        String picture = readAttribute(principal, "picture");

        return Map.of(
                "name", name,
                "email", email,
                "picture", picture
        );
    }

    private String readAttribute(OAuth2User principal, String key) {
        Object value = principal.getAttributes().get(key);
        return value != null ? value.toString() : "Non disponible";
    }
}