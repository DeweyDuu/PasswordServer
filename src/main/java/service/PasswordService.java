package service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
public class PasswordService {
	ArrayList<String> users = new ArrayList<>();
	ArrayList<String> authorized = new ArrayList<>();
	
	public int generatePassword(String name) {
		return name.hashCode();
	}
	
	
	public ArrayList<String> getUsers(){
		return this.users;
	}
	
	public void addUsers(String name) {
		this.users.add(name);
	}
	
	public ArrayList<String> getAuth(){
		return this.authorized;
	}
	
	
	public String addAuth(String name, int password) {
		
		if(this.generatePassword(name) == password) {
			
			if(!this.authorized.contains(name)) {
				this.authorized.add(name);
			}
			return "You have succesfully authrized!";
			
		}else {
			return "Wrong Password";
		}
	}
	

}