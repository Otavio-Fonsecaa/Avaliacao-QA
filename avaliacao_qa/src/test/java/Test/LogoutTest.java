package Test;

import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Page.LoginPO;
import Page.LogoutPO;


@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LogoutTest extends BaseTest {

    private static LoginPO loginPage;
    private static LogoutPO logoutPage;

    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(driver);
        loginPage.executarAcaoDeLogar("standard_user", "secret_sauce");
    }

    @Test
    public void TC013_deve_desconectar_da_conta_usando_a_funcao_logout() {
        logoutPage = new LogoutPO(driver);

        logoutPage.buttonMenu.click();

        // Aguarda até que o botão de logout esteja visível e clicável 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(logoutPage.buttonLogout)).click();

        Assert.assertTrue(loginPage.buttonLogin.isDisplayed());
    }

    @Test
    public void TC014_nao_deve_acessar_pagina_interna_sem_login() {


        driver.get("https://www.saucedemo.com/inventory.html");

        assertEquals("Epic sadface: You can only access '/inventory.html' when you are logged in.", loginPage.obterMensagem());
    }
}