package com.example.demo.contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.Factory;
import com.example.demo.service.DoucumentService;
import com.example.demo.service.ExcelService;
import com.example.demo.service.PdfService;

@RestController
public class DucumentController {
	
	@GetMapping("print/{type}")
	public static  String invoiprint(@PathVariable String type) {
		
		
		DoucumentService ds = Factory.creteObjcet(type);
		
		
		
		ds.readDataForDb();
		ds.prosessData();
	return  ds.printData();
		
	
	}
}