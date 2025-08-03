package model;

import constants.Paths;

import static utils.RandomUtils.getRandomString;

public class PostPhoto {

    // Array containing contents
    String[] contents = {
            "Thành công bắt đầu từ sự kiên trì.",
            "Mẹ ơi, Noel là gì?",
            "Là củi cháy trong bếp lửa",
            "Bão tuyết thét gào ngoài cửa",
            "Cỗ xe tuần lộc vẫn đi",
            "Mẹ ơi, Noel là gì?",
            "Là một ông già hiền hậu",
            "Không ngại đêm đen, đường xấu",
            "Đến đây mang quà cho con",
            "Mẹ ơi, Noel là gì?",
            "Là vui rộn ràng trong ngực",
            "Là hát bài ca háo hức",
            "Rung chuông, rung chuông, rung chuông…"
    };

    // Array containing image names
    String[] images = {
            "img1.jpg", "img2.jpg","canh.jpeg", "img3.jpg", "img4.jpg", "img5.png", "img6.jpg", "eye.jpeg","doraemon.png"
    };

    String content;
    String image;
    String fileName;

    public PostPhoto()
    {
        content = getRandomString(contents);
    }

    public String getContent() {
        return content;
    }

    public String getImage() {
        image = getRandomString(images);  // Chọn ảnh ngẫu nhiên
        return image;
    }

    public String getFileName() {
        // Handle random image names
        fileName = getProjectPath() + "\\src\\test\\resources\\images\\" + getImage();
        return fileName;
    }

    // Method to get path of project
    public String getProjectPath() {
        // Get Current Directory using Property user.dir
        return Paths.CURRENT_PROJECT_PATH;
    }
}
