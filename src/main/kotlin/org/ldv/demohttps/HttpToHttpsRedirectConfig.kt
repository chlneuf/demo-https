package org.ldv.demohttps

import org.apache.catalina.connector.Connector
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory
import org.springframework.boot.web.server.WebServerFactoryCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class HttpToHttpsRedirectConfig {

    @Bean
    fun containerCustomizer(): WebServerFactoryCustomizer<TomcatServletWebServerFactory> {
        return WebServerFactoryCustomizer { factory ->
            val connector = Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL)
            connector.port = 8080
            connector.scheme = "http"
            connector.secure = false
            connector.redirectPort = 8443
            factory.addAdditionalConnectors(connector)
        }
    }
}