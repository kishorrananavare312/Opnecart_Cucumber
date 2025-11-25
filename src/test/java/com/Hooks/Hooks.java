package com.Hooks;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.testBase.TestBase;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public class Hooks extends TestBase {
	    
	    @After
	    public void tearDown(Scenario scenario) {
	        if (scenario.isFailed()) {
	            try {
	               System.out.println("Scenario Failed: " + scenario.getName());
	               
	                // Take screenshot as file
	                File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	                // Prepare destination folder + filename
	                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	                String screenshotName = scenario.getName().replace(" ", "_") + "_" + timestamp + ".png";

	                String destPath = System.getProperty("user.dir") +
	                        "/Screenshots/" + screenshotName;

	                File target = new File(destPath);
	              //  target.getParentFile().mkdirs(); // Create folder if not exists

	                // Save screenshot to folder
	                FileUtils.copyFile(source, target);

	                System.out.println("Screenshot saved at: " + destPath);

	                // Attach screenshot inside Cucumber Report
	                /*byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	                scenario.attach(screenshotBytes, "image/png", screenshotName);
	                Allure.addAttachment(
	                        "Failed Screenshot: " + scenario.getName(),
	                        new ByteArrayInputStream(screenshotBytes)
	                );*/
	                
	                byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	                Allure.addAttachment("Failed Screenshot: ",new ByteArrayInputStream(screenshotBytes));

	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }

	        if (driver != null) {
	            driver.quit();
	        }
	    }

}
