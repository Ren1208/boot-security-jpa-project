package io.github.ren1208.digital_library.util;

import io.github.ren1208.digital_library.models.Person;
import io.github.ren1208.digital_library.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * @author Artyom Semenchenko
 */

@Component
public class PersonValidator implements Validator {
    private final PeopleService peopleService;

    @Autowired
    public PersonValidator(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return Person.class.equals(aClass);
    }

    @Override
    public void validate(Object o, Errors errors) {
        Person person = (Person) o;

        peopleService.getPersonByLogin(person.getLogin()).ifPresent(found -> {
            if (person.getPersonId() != found.getPersonId()) {
                errors.rejectValue("login", "", "Пользователь с таким логином уже существует");
            }
        });
    }
}
