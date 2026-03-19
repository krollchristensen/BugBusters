package dk.zealand.bugbusters.validate;

import org.springframework.stereotype.Component;

@Component("strict")
public class StrictValidationStrategy implements ValidationStrategy {

    @Override
    public String validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "Email skal indeholde @";
        }

        if (!(email.endsWith(".com") || email.endsWith(".net") || email.endsWith(".org"))) {
            return "Email skal slutte på .com, .net eller .org";
        }

        return null;
    }

    @Override
    public String validatePassword(String password) {
        if (password == null || password.length() < 10) {
            return "Password skal mindst være 10 tegn";
        }

        boolean harTal = password.matches(".*\\d.*");
        boolean harBogstav = password.matches(".*[a-zA-Z].*");

        if (!harTal || !harBogstav) {
            return "Password skal indeholde både tal og bogstaver";
        }

        return null;
    }

    @Override
    public String validateUsername(String username) {
        if (username == null || username.length() < 6) {
            return "Brugernavn skal mindst være 6 tegn";
        }

        if (username.contains(" ")) {
            return "Brugernavn må ikke indeholde mellemrum";
        }

        return null;
    }
}