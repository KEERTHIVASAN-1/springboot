package dev.hcl.studyspring;
import dev.hcl.studyspring.model.Todo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api/phase6/doctor")//the endpoints that should be come 
                                    // in every below endpoints
public class TodoController {

    @Autowired
    private TodoService todoService;

    // @GetMapping("/strange") //To use GET of /strange comes means Cape will be printed
    // String gettodo()
    // {
    //     todoService.printtodo();
    //     return ("Cape");
    // }

    // @GetMapping ("/wong") //same as above
    // String gettodoass()
    // {
    //     return ("Portal");
    // }

    //  @GetMapping ("/damn")
    // String todoidParam(@RequestParam("todoId") long id) //Extracts the key value and bind directly to method argument
    // {
    //     return ("Doom is numberss "+id);
    // }

     @PostMapping("/create") // The endpoints will be visible so RequestBody sent details in json format not visible to user, cannot work in getmapping
    ResponseEntity<Todo> createUser(@RequestBody Todo todo)
    {
        Todo createtodo=todoService.createTodo(todo);
        return new ResponseEntity<>(createtodo, HttpStatus.CREATED);
    }

    @GetMapping ("/{id}")  // here endpoint is not fixed so ("/{id} or "/{name}") can be used 
    ResponseEntity<Todo> getTodobyId(@PathVariable long id)
    {
        try
        {
            Todo createdTodo=todoService.getTodoById(id);
            return new ResponseEntity<>(createdTodo,HttpStatus.OK);
        }
        catch  (RuntimeException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }  
    }

    @GetMapping("/all")
    ResponseEntity<List<Todo>>getallTodo()
    {
        List<Todo> allTodo=todoService.getallTodo();
        return new ResponseEntity<List<Todo>>(allTodo,HttpStatus.OK);
    }

    @PutMapping("/change")    //the details gets updated using pathvariable
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo )
    {
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable long id)
    {
        todoService.deleteTodo(id);
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodopage(@RequestParam int page, @RequestParam int size)
    {
        return new ResponseEntity<>(todoService.getallTodopage(page,size),HttpStatus.OK);
    }

}
