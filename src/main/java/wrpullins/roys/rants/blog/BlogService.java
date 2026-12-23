package wrpullins.roys.rants.blog;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import wrpullins.roys.rants.blog.dto.BlogEntryResponse;
import wrpullins.roys.rants.blog.dto.CreateBlogEntryRequest;
import wrpullins.roys.rants.exceptions.ResourceNotFoundException;

import java.security.Principal;
import java.util.List;

@Service
@AllArgsConstructor
public class BlogService {

    private final BlogEntryRepository blogEntryRepository;

    public List<BlogEntryResponse> getAllEntries() {
        return blogEntryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public BlogEntryResponse createEntry(CreateBlogEntryRequest request, Principal principal) {
        String username = principal.getName();

        BlogEntryDbo saved = blogEntryRepository.save(
                BlogEntryDbo.builder()
                        .creationUser(username)
                        .title(request.getTitle())
                        .content(request.getContent())
                        .build()
        );

        return toResponse(saved);
    }

    public BlogEntryResponse updateEntry(Long id, CreateBlogEntryRequest request) {
        BlogEntryDbo existing = blogEntryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Blog entry not found for id: " + id));

        BlogEntryDbo updated = existing.toBuilder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        BlogEntryDbo saved = blogEntryRepository.save(updated);
        return toResponse(saved);
    }

    public void deleteEntry(Long id) {
        BlogEntryDbo existing = blogEntryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Blog entry not found for id: " + id));

        blogEntryRepository.delete(existing);
    }

    private BlogEntryResponse toResponse(BlogEntryDbo dbo) {
        return BlogEntryResponse.builder()
                .id(dbo.getId())
                .creationUser(dbo.getCreationUser())
                .creationDateTime(dbo.getCreationDateTime())
                .modificationDateTime(dbo.getModificationDateTime())
                .title(dbo.getTitle())
                .content(dbo.getContent())
                .build();
    }
}