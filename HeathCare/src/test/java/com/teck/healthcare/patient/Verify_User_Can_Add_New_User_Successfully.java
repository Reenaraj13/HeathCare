package com.teck.healthcare.patient;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.teck.healthcare.generic.basetest.BaseTest;
import com.teck.healthcare.generic.objectrepo.HomePage;
import com.teck.healthcare.generic.objectrepo.PatientPage;

public class Verify_User_Can_Add_New_User_Successfully extends BaseTest {

	
	@Test
	public void addNewUser() throws EncryptedDocumentException, IOException {
		
		HomePage hp=new HomePage(driver);
		PatientPage pp=new PatientPage(driver);
		
		String title= eUtl.getDataFromEXcel("PatientPage ", 10, 2);
		String firstName= eUtl.getDataFromEXcel("PatientPage ", 10, 3);
		String lasttName= eUtl.getDataFromEXcel("PatientPage ", 10, 4);
		String gender= eUtl.getDataFromEXcel("PatientPage ", 10, 5);
		String dom= eUtl.getDataFromEXcel("PatientPage ", 10, 6);
		
		hp.clickOnPatientModule();
		pp.addNewPatient(title, firstName, lasttName, gender, dom);
	
		
		
	}
}
