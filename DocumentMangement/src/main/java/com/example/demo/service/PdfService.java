package com.example.demo.service;

public class PdfService implements DoucumentService {

	@Override
	public void readDataForDb() {
		// TODO Auto-generated method stub
		
		System.out.println("raed data from pdf");
		
	}

	@Override
	public void prosessData() {
		// TODO Auto-generated method stub
		System.out.println("proess data from pdf");
		
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		
		System.out.println("printpdf");
		return "pdf";
	}

}
