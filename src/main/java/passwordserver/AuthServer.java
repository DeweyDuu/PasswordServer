package passwordserver;
import service.PasswordService;
import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthServer {
	public AuthServer(PasswordService passwordService) {
		this.passwordService = passwordService;
	}

	PasswordService passwordService;
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping
    public String getRequest() {
		ArrayList<String> authorized = this.passwordService.getAuth();
        return "You have succesfully authrized! " + authorized.toString();
    }

	@ResponseStatus(HttpStatus.CREATED)
	@GetMapping("/{username}/{password}")
    public String auth(@PathVariable String username, @PathVariable String password){
		String result = this.passwordService.addAuth(username, Integer.parseInt(password));
        return result;
    }
}