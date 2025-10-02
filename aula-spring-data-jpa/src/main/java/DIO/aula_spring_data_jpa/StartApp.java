package DIO.aula_spring_data_jpa;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import DIO.aula_spring_data_jpa.dio.aula.model.user;
import DIO.aula_spring_data_jpa.dio.aula.model.repository.UserRepository;

@Component
public class StartApp implements CommandLineRunner {
    @Autowired
    private UserRepository repository;

    @Override
    public void run(String... args) throws Exception {
        user userObj = new user();
        userObj.setName("Ozik");
        userObj.setUsername("igorozik");
        userObj.setPassword("91223290");

        repository.save(userObj);

        for (user u : repository.findAll()) {
            System.out.println(u);
        }
    }
}
