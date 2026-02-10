package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.NotificationPage;

public class NotificationTest extends BaseTest {

    @Test
    public void testNotificationPopup() {

        NotificationPage notificationPage = new NotificationPage(driver);

        notificationPage.openNotificationSection();
        notificationPage.triggerNotificationAndAccept();
    }
}
