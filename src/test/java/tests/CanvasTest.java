package tests;

import base.BaseTest;

import org.testng.annotations.Test;
import pages.CanvasPage;

public class CanvasTest extends BaseTest {

    @Test
    public void testCanvasLetsEat() throws InterruptedException {

        CanvasPage canvas = new CanvasPage(driver);

        canvas.openCanvas();
        canvas.scrollDown();
        canvas.clickLetsEatProperly();
    }
}
