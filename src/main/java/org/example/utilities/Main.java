package org.example.utilities;

import javax.inject.Inject;

import org.example.service.UserService;

public class Main {
	
	@Inject 
	public static UserService userService;

	public  static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			userService.getAllUsers();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void test() {
		try {
			try {
				userService.getAllUsers();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
