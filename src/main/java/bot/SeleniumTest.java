package bot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class SeleniumTest {

    public static String test() {

        StringBuilder result = new StringBuilder();

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://www.avito.ru/moskva/avtomobili");

            Thread.sleep(5000);

            List<WebElement> links =
                    driver.findElements(By.cssSelector("a[data-marker='item-title']"));

            int count = Math.min(5, links.size());

            for (int i = 0; i < count; i++) {

                String title = links.get(i).getText();
                String url = links.get(i).getAttribute("href");

                result.append("🚗 ").append(title).append("\n");
                result.append(url).append("\n\n");
            }

        } catch (Exception e) {
            result.append("Ошибка: ").append(e.getMessage());
        } finally {
            driver.quit();
        }

        return result.toString();
    }
}