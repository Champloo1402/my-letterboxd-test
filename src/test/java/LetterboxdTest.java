import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LetterboxdTest {
    private WebDriver webDriver;

    @BeforeEach
    public void setUp() {
        webDriver = new ChromeDriver();
    }

    @AfterEach
    public void tearDown() {
        webDriver.quit();
    }

    @Test
    public void testHomePageTitle() {
        webDriver.get("https://letterboxd.com/");

        String title = webDriver.getTitle();

        Assertions.assertTrue(title.contains("Letterboxd"));

    }

    @Test
    public void testMoviePageTitle() {
        webDriver.get("https://letterboxd.com/film/inception/");

        String title = webDriver.getTitle();

        Assertions.assertTrue(title.contains("Inception"));
    }

    @Test
    public void testMovieYear(){
        webDriver.get("https://letterboxd.com/film/inception/");

        WebElement element = webDriver.findElement(By.linkText("2010"));
        String elementText = element.getText();

        Assertions.assertEquals("2010", elementText);
    }

    @Test
    public void testFilmDirector(){
        webDriver.get("https://letterboxd.com/film/inception/");

        WebElement element = webDriver.findElement(By.cssSelector("span.creatorlist a span.prettify"));
        String elementText = element.getText();

        Assertions.assertEquals("Christopher Nolan", elementText);
    }

    @Test
    public void testCastMember(){
        webDriver.get("https://letterboxd.com/film/inception/");

        WebElement element = webDriver.findElement(By.cssSelector("a.text-slug"));
        String elementText = element.getAttribute("href");

        Assertions.assertTrue(elementText.contains("leonardo-dicaprio"));
    }

    @Test
    public void testClickIsBlocked() {
        webDriver.get("https://letterboxd.com/");

        Assertions.assertThrows(ElementClickInterceptedException.class, () -> {
            webDriver.findElement(By.className("posteritem")).click();
        });
    }

    @Test
    public void testMovieRatingExist(){
        webDriver.get("https://letterboxd.com/film/inception/");

        WebElement element = webDriver.findElement(By.cssSelector("span.average-rating a"));
        String elementText = element.getAttribute("href");

        Assertions.assertTrue(elementText.contains("/ratings/"));
    }

    @Test
    public void testDirectorPageTitle(){
        webDriver.get("https://letterboxd.com/director/christopher-nolan/");

        String title = webDriver.getTitle();

        Assertions.assertTrue(title.contains("Christopher Nolan"));
    }

    @Test
    public void testBioExists(){
        webDriver.get("https://letterboxd.com/director/christopher-nolan/");

        WebElement element = webDriver.findElement(By.cssSelector("div.js-tmdb-bio"));

        Assertions.assertNotNull(element);
    }

    @Test
    public void testBadUrl(){
        webDriver.get("https://letterboxd.com/thismoviedoesnotexist123456/");

        String title = webDriver.getTitle();

        Assertions.assertTrue(title.contains("Not Found"));
    }
}
