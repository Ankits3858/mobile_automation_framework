package com.tmb.pages;

import com.tmb.pages.bdd.*;
import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    private final WebDriver driver;
    
    private LoginPage loginPage;
    private DragAndDropPage dragAndDropPage;
    private ProfilePage profilePage;
    private HomePage homePage;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

    public DragAndDropPage getDragAndDropPage() {
        if (dragAndDropPage == null) {
            dragAndDropPage = new DragAndDropPage(driver);
        }
        return dragAndDropPage;
    }

    public ProfilePage getProfilePage() {
        if (profilePage == null) {
            profilePage = new ProfilePage(driver);
        }
        return profilePage;
    }

    public HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage(driver);
        }
        return homePage;
    }
}
