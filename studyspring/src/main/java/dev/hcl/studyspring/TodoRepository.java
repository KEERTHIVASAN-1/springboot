package dev.hcl.studyspring;

import dev.hcl.studyspring.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository <Todo ,Long>{

    
} 