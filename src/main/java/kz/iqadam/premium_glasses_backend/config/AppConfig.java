package kz.iqadam.premium_glasses_backend.config;

import java.time.Clock;
import kz.iqadam.premium_glasses_backend.infrastructure.security.JwtProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({JwtProperties.class, AdminBootstrapProperties.class})
public class AppConfig {
    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
