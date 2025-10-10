package com.itccloud.mwccdc.controller;

import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.util.*;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping; 

@Controller
public class HomeController {

		@GetMapping("/")
		public String index(Model model) throws IOException {
			List<Person> people = CsvFilehandling2.main();
			model.addAttribute("people", people);
			
			return "index-form";
		
		}
		
		@GetMapping("/home")
		public String home(Model model) {
			return "home-form";
		}
		
		@GetMapping("/person1")
		public String person1(Model model) {
			return "person1-form";
		}
		
		@GetMapping("/bootstrap-home")
		public String bootstrapHome(Model model) {
			return "bootstrap-home-form";
		}
		
		@GetMapping("/bootstrap-persons-info-table")
		public String bootstrapPersonsInfoTable(Model model) throws IOException {
			List<Person> people = CsvFilehandling2.main();
			model.addAttribute("people", people);
			return "bootstrap-persons-info-table-form";
		}
}
