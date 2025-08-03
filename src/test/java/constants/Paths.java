package constants;

import model.Candidate;

public class Paths {
    public static Candidate candidate = new Candidate();

    public static String CURRENT_PROJECT_PATH = System.getProperty("user.dir");
    public static String DOWNLOAD_PATH = CURRENT_PROJECT_PATH + "\\src\\test\\resources\\downloads";
    public static String PATH_FILE = DOWNLOAD_PATH + "\\" + candidate.getFileCV();
}
