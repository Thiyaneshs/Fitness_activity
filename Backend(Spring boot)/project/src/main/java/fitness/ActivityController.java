package fitness;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/activities")
public class ActivityController {

    private final ActivityRepository repo;

    public ActivityController(ActivityRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Activity> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Activity add(@RequestBody Activity a) {
        return repo.save(a);
    }

    @PutMapping("/{id}")
    public Activity update(@PathVariable String id, @RequestBody Activity a) {
        a.setId(id);
        return repo.save(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repo.deleteById(id);
    }
}