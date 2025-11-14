package javafx;

import javafx.entities.Person;
import javafx.services.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonServiceCompleteTest {

    Person person;
    IPersonService service;

    @BeforeEach
    void setup(){
        person = new Person("João", "Saldanha", "jsaldanha@gmail.com");
        service = new PersonService();
    }


    @Test
    @DisplayName("When Create a Person With Success Should Contains FirstName in Returned a Person Object")
    void testCreatePerson_WhenSuccess_ShouldContainsFirstNameInReturnedPersonObject(){
        //Given / Arrange
//        IPersonService service = new PersonService();

//        Person person = new Person("João", "Saldanha", "jsaldanha@gmail.com");

        //When / Act
        Person actual = service.createPerson(person);

        //Then / Assert
//        assertNotNull(actual, "The createPerson should not have returned null");
        assertNotNull(person.getId(), () -> "Person Id is missing");
        assertEquals(person.getFirstName(), actual.getFirstName(), () -> "The Person FirstName is Incorrect");
        assertEquals(person.getLastName(), actual.getLastName(), () -> "The Person LastName is Incorrect");
        assertEquals(person.getEmail(), actual.getEmail(), () -> "The Person Email is Incorrect");
    }

    @Test
    @DisplayName("When Create a Person with null Email Should Throw Exception")
    void testCreatePerson_WithNullEmail_ShouldThrowIllegalArgumentException(){

        //Given / Arrange
//        IPersonService service = new PersonService();
        person.setEmail(null);

        //adicionar esta variável apenas no passo 26, quando refatorar
        var expectedMessage = "The Person email is null or empty";

        //When / Act

        //Then / Assert
        //adicionar esta variável apenas no passo 26, quando refatorar
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.createPerson(person),
                () -> "Empty email should have cause an IllegalArgumentException");

//        assertThrows(IllegalArgumentException.class,
//                () -> service.createPerson(person),
//                () -> "Empty email should have cause an IllegalArgumentException");

        //adicionar este assert apenas no passo 26, quando refatorar
        assertEquals(expectedMessage, exception.getMessage(), () -> "Exception error message is incorrect");
    }
}
