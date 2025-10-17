package fr.eni.tpbasket.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class SecurityTest {

    @Autowired

    private PasswordEncoder passwordEncoder;

    @Test
    public void securityTest()
    {
        String password = passwordEncoder.encode("Pa$$w0rd");
        System.out.println(password);
    }
}

