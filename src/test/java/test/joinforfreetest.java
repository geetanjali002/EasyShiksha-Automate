package test;

import base.base;
import java.util.Scanner;
import org.testng.annotations.Test;
import page.joinforfree;

public class joinforfreetest extends base {
    @Test
    public void verifyJoinForFreeSignup() throws InterruptedException {
        joinforfree joinPage = new joinforfree(this.driver);
        joinPage.clickjoinforfree();
        Thread.sleep(2000L);
        joinPage.enterFullName("Test User");
        joinPage.enterEmail("test121@yopmail.com");
        joinPage.enterPhone("6987457845");
        joinPage.enterPassword("test@123");
        joinPage.clickRegister();
        System.out.println("Signup form submitted successfully. Please enter OTP received on WhatsApp manually...");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Press Enter after you have entered OTP: ");
        scanner.nextLine();
        System.out.println("OTP entered manually. Continuing test...");
    }
}