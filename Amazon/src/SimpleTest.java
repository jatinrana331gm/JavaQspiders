import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleTest {
    public static void main(String[] args) {

        // Set chrome driver path (only if needed)
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        // Launch Chrome
        ChromeDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Print title
        System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}

