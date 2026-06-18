package parser;

import model.CarListing;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class DromParser {

    public static void main(String[] args) throws Exception {

        Document doc = Jsoup.connect("https://auto.drom.ru/")
                .userAgent("Mozilla/5.0")
                .get();

        List<CarListing> cars = new ArrayList<>();

        Elements links = doc.select("a[href]");

        for (Element link : links) {

            String href = link.attr("href");
            String text = link.text().trim();

            if (href.contains(".html")
                    && href.contains("auto.drom.ru")
                    && !text.isEmpty()) {

                cars.add(new CarListing(text, href));
            }
        }

        CarListing car = cars.get(0);

        Document carDoc = Jsoup.connect(car.url())
                .userAgent("Mozilla/5.0")
                .get();

        System.out.println("Авто: " + car.title());
        System.out.println("Ссылка: " + car.url());
        System.out.println("Картинки:");

        Elements images = carDoc.select("img");

        int count = 0;

        for (Element image : images) {

            String src = image.attr("src");

            if (!src.isEmpty()) {
                System.out.println(src);
                count++;

                if (count >= 20) {
                    break;
                }
            }
        }
    }
}