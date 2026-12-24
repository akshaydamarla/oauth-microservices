package soa.service;

import java.util.HashMap;
import java.util.Map;

import soa.repository.UsersRepository;

public class UsersService {
	UsersRepository repository;

	public UsersService(UsersRepository repository) {
		this.repository = repository;
	}
	
	//login
	public Object login(String username, String password) {
		Map<String, Object> response = new HashMap<>();
		try {
			
			
		} catch (Exception e) {
			response.put("StatusCode", 404);
			response.put("message", e.getMessage());
		}
		return response;
		
	}
	

}
