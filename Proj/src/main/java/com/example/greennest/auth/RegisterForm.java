package com.example.greennest.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterForm {
    @NotBlank(message = "Introdu numele.")
    @Size(max = 100, message = "Numele poate avea maximum 100 de caractere.")
    private String name;

    @NotBlank(message = "Introdu adresa de email.")
    @Email(message = "Introdu o adresă de email validă.")
    @Size(max = 180, message = "Adresa de email este prea lungă.")
    private String email;

    @NotBlank(message = "Introdu parola.")
    @Size(min = 8, max = 72, message = "Parola trebuie să aibă între 8 și 72 de caractere.")
    private String password;

    @NotBlank(message = "Confirmă parola.")
    private String confirmPassword;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}
