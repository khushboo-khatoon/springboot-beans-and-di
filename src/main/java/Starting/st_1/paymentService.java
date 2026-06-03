package Starting.st_1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
// @Component is core annotation
// there are also beans exist like @Service ,@Repository etc

// there is two way to creating beans via stereotype annotations(above )
//or via using @Bean in a @Configuration class
public class paymentService {
    public void pay(){
        System.out.println("paying ...");
    }

    //@PostConstruct → Bean is initialized
    //@PreDestroy → Bean is destroyed

    @PostConstruct
    public void  initA(){
        System.out.println("before");
    }

    @PreDestroy
    public void  initB(){
        System.out.println("After");
    }
}
//without DI -> i. tight coupling
//              ii.Hard to Test
//              iii.Scattered Object Creation

