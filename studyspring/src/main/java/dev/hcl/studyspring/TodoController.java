package dev.hcl.studyspring;
import org.springframework.beans.factory.annotation.Autowired;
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
    @GetMapping("/strange") //To use GET of /strange comes means Cape will be printed
    String gettodo()
    {
        todoService.printtodo();
        return ("Cape");
    }

    @GetMapping ("/wong") //same as above
    String gettodoass()
    {
        return ("Portal");
    }

    @GetMapping ("/{id}")  // here endpoint is not fixed so ("/{id} or "/{name}") can be used 
    String todoid(@PathVariable long id)
    {
        return ("Doom is number"+id);
    }

    @GetMapping ("/damn")
    String todoidParam(@RequestParam("todoId") long id) //Extracts the key value and bind directly to method argument
    {
        return ("Doom is numberss "+id);
    }

    @PostMapping("/create") // The endpoints will be visible so RequestBody sent details in json format not visible to user, cannot work in getmapping
    String createUser(@RequestBody String body)
    {
        return("creates "+ body);
    }

    @PutMapping("/{id}")    //the details gets updated using pathvariable
    String updateUser(@PathVariable long id)
    {
        return("updates "+ id);
    }

    @DeleteMapping("/{id}")
    String deleteUser(@PathVariable long id)
    {
        return ("deleted " +id);
    }
}
