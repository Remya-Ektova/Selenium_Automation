package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver= new ChromeDriver();
        driver.get("https://www.cartocart.com/ecommerce");
        driver.findElement(By.xpath("//a[@id='signUpBtn']")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[@id='email0']")).sendKeys("remyarajrogersoft@gmail.com");
        driver.findElement(By.xpath("//button[@id='continueBtn']")).click();
        Thread.sleep(50000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.xpath("//input[@id='search-input-1']")).sendKeys("FINGERS S10 Wired On Ear Headphones with Adjustable Mic");
       Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='view-btn-search']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[normalize-space()='Add to Cart']")).click();

    }
}