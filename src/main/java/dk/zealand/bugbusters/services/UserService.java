package dk.zealand.bugbusters.services;

import  dk.zealand.bugbusters.exception.ValidationException;
import dk.zealand.bugbusters.validate.ValidationStrategy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final Map<String, ValidationStrategy> strategies;

    public UserService(Map<String, ValidationStrategy> strategies) {
        this.strategies = strategies;
    }

    public void validationChoice(String mode, String email, String password, String username) {
        ValidationStrategy validationStrategy = strategies.get(mode);

        if (validationStrategy == null) {
            throw new IllegalArgumentException("Ugyldig valideringsstrategi valgt");
        }

        List<String> errors = new ArrayList<>();

        String usernameError = validationStrategy.validateUsername(username);
        if (usernameError != null) {
            errors.add(usernameError);
        }

        String emailError = validationStrategy.validateEmail(email);
        if (emailError != null) {
            errors.add(emailError);
        }

        String passwordError = validationStrategy.validatePassword(password);
        if (passwordError != null) {
            errors.add(passwordError);
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}