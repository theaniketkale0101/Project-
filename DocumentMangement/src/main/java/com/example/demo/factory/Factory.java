package com.example.demo.factory;

import com.example.demo.service.DoucumentService;
import com.example.demo.service.ExcelService;
import com.example.demo.service.PdfService;

public class Factory {public static  DoucumentService creteObjcet(String type){
	
	if(type.equals("pdf")) {
		
		PdfService pdfS = new PdfService();
		return pdfS ;
	}
	
	if (type.equals("excel")) {
		
		
		 ExcelService exS =new  ExcelService();
		 return exS;
	}
    	
    	return null;
    }


}
