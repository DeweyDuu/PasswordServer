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
@RequestMapping("/requests")
public class RequestServer {
	
	PasswordService passwordService;
	
	public RequestServer(PasswordService passwordService) {
		this.passwordService = passwordService;
	}
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping
    public String showRequests() {
		ArrayList<String> users = this.passwordService.getUsers();
		return "Request by " + users.toString();
    }
	
	@ResponseStatus(HttpStatus.OK)
    @GetMapping("/{username}")
    public String getPasswordByName(@PathVariable String username) {
		this.passwordService.addUsers(username);
		int pass = this.passwordService.generatePassword(username);
        return String.valueOf(pass);
    }
}
