package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class joinforfree {
    WebDriver driver;
    private By joinForFreeBtn = By.xpath("//*[@id='ctl00_act_signin']");
    private By fullName = By.xpath("//*[@id='m_name']");
    private By email = By.xpath("//*[@id='m_email']");
    private By phone = By.xpath("//*[@id='newphonenumber']");
    private By password = By.xpath("//*[@id='m_password']");
    private By registerBtn = By.xpath("//*[@id='register-m_log']");

    public joinforfree(WebDriver driver) {
        this.driver = driver;
    }

    public void clickjoinforfree() {
        this.driver.findElement(this.joinForFreeBtn).click();
    }

    public void enterFullName(String name) {
        this.driver.findElement(this.fullName).sendKeys(new CharSequence[]{name});
    }

    public void enterEmail(String emailId) {
        this.driver.findElement(this.email).sendKeys(new CharSequence[]{emailId});
    }

    public void enterPhone(String phoneNumber) {
        this.driver.findElement(this.phone).sendKeys(new CharSequence[]{phoneNumber});
    }

    public void enterPassword(String pwd) {
        this.driver.findElement(this.password).sendKeys(new CharSequence[]{pwd});
    }

    public void clickRegister() {
        this.driver.findElement(this.registerBtn).click();
    }
}