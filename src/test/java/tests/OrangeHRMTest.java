package tests;

import constants.TextConstant;
import model.Account;
import model.Candidate;
import model.PostPhoto;
import model.User;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.util.HashMap;

import static constants.MenuBar.*;
import static control.Browsers.*;
import static pages.AdminPage.*;
import static pages.BuzzPage.*;
import static pages.CommonPage.navigateToPage;
import static pages.MyInfoPage.*;
import static pages.Recruitment.downloadFile;
import static pages.Recruitment.verifyFileDownloaded;

public class OrangeHRMTest extends BaseTest {

    private final String nameUser = ConfigReader.getProperties("nameUser");
    private final String actualUsername = ConfigReader.getProperties("actualUsername");
    private final String expectedUsername = ConfigReader.getProperties("expectedUsername");

    //Test method for performing login and verifying user actions on the Admin page
    @Test(description = "Test search and verify info user")
    public void tc01_testSearchAndVerifyUser() {
        //S1-S2: are in the Base Test
        // After logging in, perform actions on the Admin page
        //S3: click on the Admin menu
        navigateToPage(ADMIN.getMenu());
        //S4: enter the username field in System Users and S5 press Enter
        searchByUsername(nameUser);
        //S6: confirm results username can be found
        confirmFindUser(actualUsername, expectedUsername);
    }

    @Test(description = "Test update and verify info")
    public void tc02_testUpdateAndVerifyInfo() {
        //S1-S2: are in the Base Test
        HashMap<String, String> user = User.getUserInfo();
        //S3: click on the My Info menu
        navigateToPage(MYINFO.getMenu());
        //S4: enter all information at Personal Details
        uploadInfo(user);
        //S5: click Save
        clickBtnSave();
        //S6: Confirm the loading icon is displayed
        verifyIconLoadingDisplay();
        //S7: Confirm the successful update message is displayed
        verifyNotificationDisplay();
        //S8: Confirm all updated information is displayed correctly
        verifyAllInformation(user);
    }

    @Test(description = "Test share and verify information of the post just shared")
    public void tc03_testShareAndVerifyBuzz() {
        PostPhoto postPhoto = new PostPhoto();
        //S1-S2: are in the Base Test
        //S3: click vào menu Buzz
        navigateToPage(BUZZ.getMenu());
        //S4: click vào Share Photos
        clickBtnSharePhoto();
        //S5: xác nhận popup Share Photos hiển thị
        verifyPopUpDisplay();
        //S6: xác nhận nội dung mặc định hiển thị của textarea là "What's on your mind?"
        verifyContentTextArea(TextConstant.TEXT_DEFAULT_TA_BUZZ);
        //S7: nhập tất cả thông tin và upload hình ảnh sau đó nhấn Share
        inputInformationPost(postPhoto);
        //S8: xác nhận nội dung vừa share được hiển thị
        verifyResultPostShared(postPhoto);
    }

    @Test(description = "Test add employee")
    public void tc04_testAddEmployee() {
        Account account = new Account();
        //S1-S2: are in the Base Test
        //S3: click vào menu Admin sau đó chọn "+ Add"
        navigateToPage(ADMIN.getMenu());
        clickBtnAdd();
        //S4: Mở 1 tab mới
        openNewTabViewUsers();
        //S5: Quay lại tab thứ nhất.
        switchToDefaultTab();
        //Thực hiện Add một user với Employee Name
        addUser(account);
        clickSaveButton();
        // S6: Quay lại tab thứ hai.Reload lại page
        switchToLastTab();
        refresh();
        // S7: Kiểm tra user đã add ở tab 1 được hiển thị
        verifyAdminInfo(account);
    }

    @Test
    public void tc05_testDownloadFileRecruitment() {
        Candidate candidate = new Candidate();
        //S1-S2: are in the Base Test
        //S3: click vào menu Recruitment
        navigateToPage(RECRUITMENT.getMenu());
        //S4: click icon download của Candidate là "Phil Hughes"
        downloadFile(candidate.getCandidate(), candidate.getFileCV());
        //S5: xác nhận file đã tải về
        verifyFileDownloaded(candidate.getFileCV());
    }
}