package io.github.ren1208.digital_library.services;

import io.github.ren1208.digital_library.models.Book;
import io.github.ren1208.digital_library.models.Person;
import io.github.ren1208.digital_library.repositories.PeopleRepository;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * @author Artyom Semenchenko
 */

@Service
@Transactional(readOnly = true)
public class PeopleService {

    private final PeopleRepository peopleRepository;

    @Autowired
    public PeopleService(PeopleRepository peopleRepository) {
        this.peopleRepository = peopleRepository;
    }

    public List<Person> findAll() {
        return peopleRepository.findAll();
    }

    public Person findOne(int id) {
        return peopleRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Person person){
        peopleRepository.save(person);
    }

    @Transactional
    public void update(int id, Person updatedPerson) {
        peopleRepository.findById(id).ifPresent(existing -> {
            existing.setName(updatedPerson.getName());
            existing.setDateOfBirth(updatedPerson.getDateOfBirth());
        });
    }

    @Transactional
    public void updateUserRole(Person updatedPerson, String role) {
        updatedPerson.setRole(role);
        peopleRepository.save(updatedPerson);
    }

    @Transactional
    public void delete(int id) {
        peopleRepository.findById(id).ifPresent(person -> {
            person.getBooks().forEach(book -> {
                book.setOwner(null);
                book.setTakenAt(null);
                book.setExpired(false);
            });

            peopleRepository.delete(person);
        });
    }

    public List<Book> getBooksByPersonId(int id) {
        Optional<Person> person = peopleRepository.findById(id);

        if (person.isPresent()) {
            Hibernate.initialize(person.get().getBooks());

            person.get().getBooks().forEach(book -> {
                long diffInMillies = Math.abs(book.getTakenAt().getTime() - new Date().getTime());

                if (diffInMillies > 864000000)
                    book.setExpired(true);
            });

            return person.get().getBooks();
        }
        else {
            return Collections.emptyList();
        }
    }

    public Optional<Person> getPersonByLogin(String login){
        return peopleRepository.findByLogin(login);
    }

    public List<Person> searchByNameOrLogin(String query) {
        return peopleRepository.findByNameStartingWithIgnoreCaseOrLoginStartingWithIgnoreCase(query, query);
    }

}
