
package Steps;

import org.openqa.selenium.WebDriver;

public class Base {

    protected WebDriver getDriver() {

        return Hooks.getDriver();
    }
}
