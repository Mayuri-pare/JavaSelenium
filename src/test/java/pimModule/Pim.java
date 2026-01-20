package pimModule;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.baseClass.HomePageBase;
import com.crm.javaUtility.GenerateDynamicData;
import com.crm.pom.HomePagePom;
import com.crm.pom.PimPom;

public class Pim extends HomePageBase{

	@Test
	public void tc_0001() {
		HomePagePom home = new HomePagePom(driver);
		home.pim().click();
		
		PimPom pim = new PimPom(driver);
		pim.addPlus().click();
		pim.firstName().sendKeys("Mayuri");
		//pim.middleName().sendKeys("Magandas");
		pim.lastName().sendKeys("pare");
		
		int empid = GenerateDynamicData.empid(null);
		System.out.println(empid);
		pim.empid().sendKeys(String.valueOf(empid));
		pim.save().click();
		
		WebElement EmpList = driver.findElement(By.xpath("//a[text()='Employee List']"));
		EmpList.isDisplayed();
		Reporter.log("Employee is added successfully...",true);
	}
	
}
