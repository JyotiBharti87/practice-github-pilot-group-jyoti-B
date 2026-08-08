package org.example.ClassManager.repositories;
import org.example.ClassManager.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<Person,Integer> {
}
