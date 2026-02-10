package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.AlertsPage;

public class AlertsTest extends BaseTest {

    @Test
    public void testAllAlerts() {

        AlertsPage alertsPage = new AlertsPage(driver);

        // Click on Alert section
        alertsPage.openAlertSection();
       
        // Handle simple alert
        alertsPage.handleSimpleAlert();

        // Handle confirmation alert
        alertsPage.handleConfirmationAlert();
       
        // Handle prompt alert
        alertsPage.handlePromptAlert();
        System.out.println("1Case Execution Complete");
    }
}
