package io.github.ren1208.digital_library.repositories;

import io.github.ren1208.digital_library.models.Book;
import io.github.ren1208.digital_library.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @author Artyom Semenchenko
 */

@Repository
public interface PeopleRepository extends JpaRepository<Person, Integer> {
    Optional<Person> findByLogin(String login);
    List<Person> findByNameStartingWithIgnoreCaseOrLoginStartingWithIgnoreCase(String name, String login);
}
