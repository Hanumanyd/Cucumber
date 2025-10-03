package com.gmail.pages;

import com.UI.UIDriver;

import java.util.logging.Logger;

//parent class
public class BasePage {
    protected UIDriver UIDriver;

    public static Logger log;

    public BasePage()
    {
        UIDriver = UIDriver.getUIDriver();
    }

    public void goToURL()
    {
        UIDriver.navigate("http://accounts.google.com/");
    }
}
