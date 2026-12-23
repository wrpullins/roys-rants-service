package wrpullins.roys.rants.blog;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wrpullins.roys.rants.blog.dto.BlogEntryResponse;
import wrpullins.roys.rants.blog.dto.CreateBlogEntryRequest;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/blog")
public class BlogController {

    private final BlogService blogService;

    @GetMapping
    public List<BlogEntryResponse> getAllBlogEntries() {
        return blogService.getAllEntries();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogEntryResponse createBlogEntry(@Valid @RequestBody CreateBlogEntryRequest request, Principal principal) {
        return blogService.createEntry(request, principal);
    }

    @PutMapping("/{id}")
    public BlogEntryResponse updateBlogEntry(@PathVariable Long id, @Valid @RequestBody CreateBlogEntryRequest request) {
        return blogService.updateEntry(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBlogEntry(@PathVariable Long id) {
        blogService.deleteEntry(id);
    }
}