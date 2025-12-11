import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import page.BasePage;
import Browser.Browser;

import static Browser.Browser.driver;
import static Browser.Config.START_URL;
import static page.BasePage.*;

public class TextBoxPage {

    private String fullName = "Kachalov Mikhail Vyacheslavovich";
    private String password = "123456";

    @Test
    public void step_1(){
        driver = Browser.createDriver();
        BasePage basePage = new BasePage(driver);
        basePage.openURL(START_URL);
        basePage.setTextInput(fullName);
        basePage.setTextArea(fullName);
        basePage.setPassword(password);
        driver.quit();
    }
    @Test
    public void step_2(){
        driver = Browser.createDriver();
        BasePage basePage = new BasePage(driver);
        basePage.openURL(START_URL);
        basePage.setCheckBoxChecked("Checked",false);
        basePage.getCheckBoxCheckedState("Desktop");
        basePage.setCheckBoxDefault("Default",false);
        basePage.getCheckBoxDefaultState("Default");
        driver.quit();
    }

    @Test
    public void step_3(){
        driver = Browser.createDriver();
        BasePage basePage = new BasePage(driver);
        basePage.openURL(START_URL);
        basePage.setRadioButtonName();
        Assert.assertTrue(basePage.getStateRadioButton("Yes"));
        driver.quit();
    }

    @Test
    public void step_4(){

    }

    @Test
    public void step_5(){
        driver = Browser.createDriver();
        BasePage basePage = new BasePage(driver);
        basePage.openURL(START_URL);
        basePage.setSubmitButton();
        Assert.assertTrue(basePage.isSubmitPageOpen());
        driver.quit();
    }

    @Test
    public void step_6(){
        driver = Browser.createDriver();
        BasePage basePage = new BasePage(driver);
        basePage.openURL(START_URL);
    }
}
