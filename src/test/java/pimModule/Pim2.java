package pimModule;

	import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

	import com.crm.baseClass.HomePageBase;
import com.crm.fileUtility.ReadFromExcel;
import com.crm.javaUtility.GenerateDynamicData;
	import com.crm.pom.HomePagePom;
	import com.crm.pom.PimPom;

	public class Pim2 extends HomePageBase{

		@Test
		public void tc_0002() throws EncryptedDocumentException, IOException {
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
			
			pim.toggleButton().click();
			
			String username = GenerateDynamicData.dynamicName(ReadFromExcel.single("C:\\Users\\lenovo\\OneDrive\\Desktop\\seleniumExcel\\pim.xlsx", "Sheet1", 1, 0));
			pim.username().sendKeys(username);
			
			String password = GenerateDynamicData.dynamicName(ReadFromExcel.single("C:\\Users\\lenovo\\OneDrive\\Desktop\\seleniumExcel\\pim.xlsx", "Sheet1", 1, 1));
			pim.password().sendKeys(password);
			pim.confirmPassword().sendKeys(password);
			pim.save().click();
			
			
			
			WebElement EmpList = driver.findElement(By.xpath("//a[text()='Add Employee']"));
			EmpList.isDisplayed();
			Reporter.log("Employee is added successfully...",true);
		}

}
