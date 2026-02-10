package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.SelectPage;

public class SelectTest extends BaseTest {

    @Test
    public void testSelectDropdowns() {

        SelectPage selectPage = new SelectPage(driver);

        selectPage.openSelectSection();

        // pause just to visually confirm
        try { Thread.sleep(2000); 
        } catch (Exception e) {}

        selectPage.selectSingleDropdownValue();

        try { Thread.sleep(2000); 
        } catch (Exception e) {}

        selectPage.selectMultipleDropdownValues();
        
        try {Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
