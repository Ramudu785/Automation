
package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

public class BrokenLinks {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.cricbuzz.com/");
        
        List<WebElement> links = driver.findElements(By.tagName("a"));

        for (WebElement link : links) {
            String url = link.getAttribute("href");

//            if (url == null || !url.startsWith("http")) {
//                continue;
//            }

            try {
            	URL newurl=new URL(url);
            	URLConnection urlc=newurl.openConnection();
                HttpURLConnection http = (HttpURLConnection)urlc;
                http.setRequestMethod("HEAD");
                http.connect();
                int responseCode = http.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("Broken link: " + url);
                }
            } catch (Exception e) {
                System.out.println("Error checking link: " + url + " -> " + e.getMessage());
            }
        }

        driver.quit();
    }
}
