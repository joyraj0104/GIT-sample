package org.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
	String title = driver.getTitle();
	System.out.println(title);
	driver.close();
	
	
}
public void test1() {
	System.out.println("Java");

}
public void test2() {
	System.out.println("Java");

}
public void test3() {
	System.out.println("Java");
}
}

