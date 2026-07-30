package com.ecommerce.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

	public static void captureScreenshot(WebDriver driver,String testName) {
		
         	File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	
         	String timeStamp = LocalDateTime.now()
         			.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
         	
         	  File dest = new File("Screenshots/" + testName + "_" + timeStamp + ".png");
         	  
         	  try {
         		  FileUtils.copyFile(src, dest);
         		  
         		  System.out.println("Screenshot: " + dest.getAbsolutePath());
         	  }
         	  catch(IOException e){
         		  e.printStackTrace();
         	  }
	}
}
