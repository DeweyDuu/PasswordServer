package passwordserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homepage {

    @GetMapping("/")
    public String home() {
        return "<h1>Password server</h1>" +
               "<p>This is a REST server for retrieving and storing passwords. " +
               "Here are the following links to services provide on the server.</p>" +
               "<ul>" +
               "<li><b>/requests</b>: a JSON list of all the people that have requested passwords.</li>" +
               "<li><b>/auth</b>: a JSON list of all the people that have successfully submitted their password</li>" +
               "<li><b>/requests/{username}</b>: A request for a password for the username provided.</li>" +
               "<li><b>/auth/{username}/{password}</b>: Attempts to authenticate the password for the username provided.</li>" +
               "</ul>";
    }
}