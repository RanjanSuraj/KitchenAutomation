package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.TablePage;

public class TableTest extends BaseTest {

    @Test
    public void testTableColumnClicks() {

        TablePage tablePage = new TablePage(driver);

        tablePage.openTableSection();
        tablePage.clickNameColumn();
        tablePage.clickTypeColumn();
        tablePage.clickFlavorColumn();
    }
}
