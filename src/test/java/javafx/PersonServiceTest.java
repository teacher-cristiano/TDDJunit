package javafx;

import javafx.entities.Person;
import javafx.services.PersonService;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PersonServiceTest {

    Person person;

    @BeforeEach
    void setup(){
        person = new Person("João", "Saldanha", "jsaldanha@gmail.com");
    }

    @Test
    @DisplayName("When Create a Person With Success Should Return a Person Object")
    void testCreatePerson_WhenSuccess_ShouldReturnPersonObject(){
        //Given / Arrange
        IPersonService service = new PersonService();

//        Person person = new Person("João", "Saldanha", "jsaldanha@gmail.com");

        //When / Act
        Person actual = service.createPerson(person);

        //Then / Assert
       assertNotNull(actual, "The createPerson should not have returned null");
    }

    @Test
    @DisplayName("When Create a Person With Success Should Contains FirstName in Returned a Person Object")
    void testCreatePerson_WhenSuccess_ShouldContainsFirstNameInReturnedPersonObject(){
        //Given / Arrange
        IPersonService service = new PersonService();

//        Person person = new Person("João", "Saldanha", "jsaldanha@gmail.com");

        //When / Act
        Person actual = service.createPerson(person);

        //Then / Assert
        assertEquals(person.getFirstName(), actual.getFirstName(), () -> "The createPerson should not have returned null");
    }
}
