package com.benesse.workoutbuddy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RecordController {

	
	@GetMapping("/record")
	public String showRecord() {
		return "record";
	}
}
