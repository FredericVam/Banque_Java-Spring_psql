package com.example.habilitations;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Disabled("Désactivé temporairement car nécessite la configuration complète PostgreSQL/LDAP")
@SpringBootTest
class HabilitationsApplicationTests {

    @Test
    void contextLoads() {
    }
}