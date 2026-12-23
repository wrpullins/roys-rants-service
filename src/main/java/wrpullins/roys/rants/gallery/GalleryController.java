package wrpullins.roys.rants.gallery;

import lombok.AllArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import wrpullins.roys.rants.gallery.dto.GalleryImageDataResponse;
import wrpullins.roys.rants.gallery.dto.GalleryImageResponse;

import java.security.Principal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/gallery")
public class GalleryController {

    private final GalleryService galleryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public GalleryImageResponse uploadGalleryEntry(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("image") MultipartFile image,
            Principal principal
    ) {
        return galleryService.uploadImage(title, description, image, principal);
    }

    @GetMapping
    public List<GalleryImageResponse> getAllGalleryImages() {
        return galleryService.getAllImages();
    }

    @GetMapping("/{id}/data")
    public ResponseEntity<byte[]> getImageData(@PathVariable Long id) {
        GalleryImageDataResponse image = galleryService.getImageData(id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(image.getContentType()));
        headers.setContentDisposition(ContentDisposition.inline().filename(image.getFileName()).build());

        return new ResponseEntity<>(image.getImageData(), headers, HttpStatus.OK);
    }
}