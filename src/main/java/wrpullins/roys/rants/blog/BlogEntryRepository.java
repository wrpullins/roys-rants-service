package wrpullins.roys.rants.blog;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogEntryRepository extends JpaRepository<BlogEntryDbo, Long> {
}