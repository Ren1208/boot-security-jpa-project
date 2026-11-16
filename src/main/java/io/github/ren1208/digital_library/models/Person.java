package io.github.ren1208.digital_library.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * @author Artyom Semenchenko
 */

@Data
@Entity
@Table(name = "Person")
public class Person {

    @Id
    @Column(name = "person_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int personId;

    @OneToMany(mappedBy = "owner", fetch = FetchType.EAGER)
    private List<Book> books;

    @NotBlank(message = "Логин не может быть пустым")
    @Size(min = 4, max = 50, message = "Логин должен содержать от 4 до 50 символов")
    @Pattern(
            regexp = "^[a-zA-Z0-9._-]+$",
            message = "Логин может содержать только латиницу, цифры, точку, подчёркивание и дефис"
    )
    @Column(name = "login", unique = true, nullable = false)
    private String login;

    @Pattern(
            regexp = "^(?=.{4,50}$)(?!\\s*$)[А-ЯЁ][а-яё]+\\s[А-ЯЁ][а-яё]+(?:\\s[А-ЯЁ][а-яё]+)?$",
            message = "Неверный формат ФИО. Требования: 1) Непустое поле; 2) От 4 до 50 символов; 3) Формат 'Фамилия Имя (Отчество)'; 4) Только кириллица, каждое слово с заглавной буквы"
    )
    @Column(name = "name")
    private String name;

    @Past
    @NotNull
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name = "must_change_password")
    private boolean mustChangePassword = false;

    @Column(name = "is_active")
    private boolean isActive = true;

}
