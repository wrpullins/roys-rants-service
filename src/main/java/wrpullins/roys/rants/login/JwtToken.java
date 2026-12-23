package wrpullins.roys.rants.login;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class JwtToken {
	private String token;
}
