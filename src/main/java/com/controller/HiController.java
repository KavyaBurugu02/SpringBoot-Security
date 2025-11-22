package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HiController {
	
	@GetMapping("/hi")
	public String hi()
	{
		return("This is spring security basic.Once the dependency spring security is added it automatically configures security."+
				"locks the APIs with username and password. For basic auth - user name is user and password is given by the spring"
				+ "(random hashcode)");
	}

}
