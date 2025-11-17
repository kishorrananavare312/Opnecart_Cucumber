package com.stepDefination;

import com.testBase.TestBase;

public class Hooks extends TestBase {

	 //@BeforeAll
	    public  void setUp() throws Exception {
		 setup();
	    }

	 //@AfterAll
	    public void cleanUp() {
		 teardown();
	 }

}
