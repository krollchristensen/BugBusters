package dk.zealand.bugbusters.validate;

public interface ValidationStrategy {

    String validateEmail(String email);
    String validatePassword(String password);
    String validateUsername(String username);
}