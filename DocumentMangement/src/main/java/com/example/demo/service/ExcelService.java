package com.example.demo.service;

public class ExcelService  implements DoucumentService{

	@Override
	public void readDataForDb() {
		// TODO Auto-generated method stub
		System.out.println("raed data from excel");
		
	}

	@Override
	public void prosessData() {
		// TODO Auto-generated method stub
		System.out.println("proess data from excel");
		
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("print data excel");
		return "excel" ;
	}

}
