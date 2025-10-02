package DIO.aula_spring_data_jpa.dio.aula.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import DIO.aula_spring_data_jpa.dio.aula.model.user;

public interface UserRepository extends JpaRepository<user, Integer> {

}
