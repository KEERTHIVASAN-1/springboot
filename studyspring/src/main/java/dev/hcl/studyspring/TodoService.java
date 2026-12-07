package dev.hcl.studyspring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    @Autowired
    private  TodoRepository todoRepository;

    public void printtodo()
    {
        System.out.println(todoRepository.getAllTodo());
    }
}
