package dev.hcl.studyspring;

public class TodoService {
    private  TodoRepository todoRepository;

    public TodoService()
    {
        todoRepository=new TodoRepository();
    }
    public void printtodo()
    {
        System.out.println(todoRepository.getAllTodo());
    }
}
