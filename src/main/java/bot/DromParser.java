package bot;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class DromParser {

    public static void parse() {

        try {

            Document doc = Jsoup.connect("https://auto.drom.ru/all/")
                    .userAgent("Mozilla/5.0")
                    .followRedirects(true)
                    .timeout(10000)
                    .get();

            System.out.println("URL: " + doc.location());
            System.out.println("TITLE: " + doc.title());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}