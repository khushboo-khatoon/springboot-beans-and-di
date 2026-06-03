package Starting.st_1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    paymentService paymentService(){
        return new paymentService();
    }
}
