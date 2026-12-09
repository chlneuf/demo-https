package org.ldv.demohttps
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HomeController {
    @GetMapping("/")
    fun home(): String =
        "<h1>Bienvenue sur le serveur HTTPS Spring Boot</h1>" +
                "<p>Ce site utilise un certificat autosigné.</p>"
}