package dev.hcl.studyspring;

import dev.hcl.studyspring.model.Todo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    @Autowired
    private  TodoRepository todoRepository;

    public Todo createTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Long id)
    {
        return todoRepository.findById(id).orElseThrow (()->(new RuntimeException(" todo not found")));
    }

    public List<Todo> getallTodo()
    {
        return todoRepository.findAll();
    }

    public Todo updateTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id)
    {
        todoRepository.delete(getTodoById(id));
    }

    public Page<Todo> getallTodopage(int page,int size)
    {
        Pageable pageable=PageRequest.of(page,size);
        return todoRepository.findAll(pageable);
    }
}
