package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static Browser.Browser.driver;

public class BasePage {

    protected WebDriver driver;
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
    public void openURL(String url){
        driver.get(url);
    }
    public void failure() {
        throw new AssertionError();
    }

    public By TextInput = By.xpath("//*[@id=\"my-text-id\"]");
    public By TextArea = By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea");
    public By Password = By.xpath("/html/body/main/div/form/div/div[1]/label[2]/input");
    public By CheckBoxChecked = By.xpath("//*[@id=\"my-check-1\"]");
    public By CheckBoxDefault = By.xpath("//*[@id=\"my-check-2\"]");
    public static final String RADIO_BUTTON_NAME_1 = "Yes";
    public By RadioButtonDefault = By.xpath("//*[@id=\"my-radio-2\"]");
    public By SubmitButton = By.xpath("/html/body/main/div/form/div/div[2]/button");

    public void setTextInput(String fullName){
        driver.findElement(TextInput).sendKeys(fullName);
    }
    public void setTextArea(String email) {

        driver.findElement(TextArea).sendKeys(email);
    }

    public void setPassword(String address) {
        driver.findElement(Password).sendKeys(address);
    }

    public boolean getCheckBoxCheckedState(String checkBoxName){
        return driver.findElement(CheckBoxChecked).isSelected();
    }
    public void setCheckBoxChecked(String checkBoxName, boolean state){
        if (!getCheckBoxCheckedState(checkBoxName)==state){
            driver.findElement(CheckBoxChecked).click();
        }
    }

    public boolean getCheckBoxDefaultState(String checkBoxName){
        return driver.findElement(CheckBoxChecked).isSelected();
    }
    public void setCheckBoxDefault(String checkBoxName, boolean state){
        if (!getCheckBoxDefaultState(checkBoxName)==state){
            driver.findElement(CheckBoxChecked).click();
        }
    }

    public boolean getStateRadioButton(String radioButtonName){
        return driver.findElement(RadioButtonDefault).isSelected();
    }

    public void setSubmitButton (){
        driver.findElement(SubmitButton).click();
    }

    public void setRadioButtonName (){
        driver.findElement(By.xpath("//*[@id=\"my-check-2\"]")).click();
    }

    public boolean isSubmitPageOpen(){
        return driver.findElement(By.xpath("/html/body/main")).isDisplayed();
    }
}
