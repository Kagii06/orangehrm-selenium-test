package pages;

import model.PostPhoto;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import java.util.List;

import static control.Browsers.waitLoadPage;
import static control.WebUI.*;

public class BuzzPage extends CommonPage {
    private static final By btnSharePhoto = By.xpath("//button[text()=' Share Photos']");
    private static final By puSharePhoto = By.xpath("//div[@role='document']");
    private static final By contentPost = By.xpath("//div[@role='document']//textarea[@placeholder=\"What's on your mind?\"]");
    private static final By inputImage = By.xpath("//input[@type='file']");
    private static final By btnShare = By.xpath("//button[text()=\" Share \"]");
    private static final By lblContentResult = By.xpath("//p[contains(@class,'post-body-text')]");
    private static By taContentPost = By.xpath("//div[@role='document']//textarea[@placeholder=\"%s\"]");

    //Method to click button Share Photo
    public static void clickBtnSharePhoto() {
        //Wait for the website to finish loading
        waitLoadPage();
        webDriver.findElement(btnSharePhoto).click();
    }

    //Method to verify that the popup Share Photo is displayed
    public static void verifyPopUpDisplay() {
        verifyElementDisplay(puSharePhoto);
    }

    //Method to verify that textarea's default content is 'What's on your mind?'
    public static void verifyContentTextArea(String textDefault) {
        taContentPost = getDynamicElement(taContentPost, textDefault);
        verifyElementDisplay(taContentPost);
    }

    //Method to enter all information and upload the post image you want to share and share
    public static void inputInformationPost( PostPhoto post) {
        //enter content
        clearAndEnter(contentPost, post.getContent());
        //upload image
        uploadImage(inputImage, post.getFileName());
        //click the button Share
        webDriver.findElement(btnShare).click();
        //Wait for the website to finish loading
        waitLoadPage();
    }

    //Verify that the shared post information is displayed
    public static void verifyResultPostShared(PostPhoto post) {
         List<WebElement> contents =  getElements(lblContentResult);
        // Get the text of the first matching element
        String actualContentResult = contents.get(0).getText();
        //Check if the article content is equal to the input content
        Assert.assertEquals(actualContentResult,  post.getContent());
    }
}