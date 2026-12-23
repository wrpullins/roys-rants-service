package wrpullins.roys.rants.blog.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BlogEntryResponse {
    private Long id;
    private String creationUser;
    private LocalDateTime creationDateTime;
    private LocalDateTime modificationDateTime;
    private String title;
    private String content;
}