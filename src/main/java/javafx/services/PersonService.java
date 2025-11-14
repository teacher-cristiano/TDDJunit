package javafx.services;

import javafx.IPersonService;
import javafx.entities.Person;

import java.util.concurrent.atomic.AtomicLong;

public class PersonService implements IPersonService {

    @Override
    public Person createPerson(Person person) {

        if(person.getEmail() == null || person.getEmail().isBlank())
            throw new IllegalArgumentException("The Person email is null or empty");

        Long id = new AtomicLong().incrementAndGet(); //cria um id autoincremental no banco de dados
        person.setId(id);
//        return new Person();
        //a opção de baixo é par ao TDD
        return person;
    }
}
