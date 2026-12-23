package wrpullins.roys.rants.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateBlogEntryRequest {

    @NotBlank
    @Size(max = 1000)
    private String title;

    @NotBlank
    private String content;
}