package Starting.st_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class St1Application implements CommandLineRunner {
    @Autowired
            //it tells if u have been then inject here
    paymentService paymentService;
	public static void main(String[] args) {
		SpringApplication.run(St1Application.class, args);
        // bean -> is something that injected via Dependency Injection
        //notation -> is something that signifies to java  compiler
        //IOC -> Inversion of control , Bean factory
        //POJO -> plane old java obj


	}

    @Override
    public void run(String... args) throws Exception {
        paymentService.pay();
    }

//    beans lifeCycle
//     Beans created -> Dependency Injected -> Bean Initialized -> Bean is used ->Bean is Destroyed

}
