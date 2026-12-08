package Runner;

import io.cucumber.core.backend.Glue;
import org.junit.platform.suite.api.*;

import static io.cucumber.core.options.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features") // Path to your feature files
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "Steps") // Path to your step definitions
//@ConfigurationParameter(key = FILTER_NAME_PROPERTY_NAME, value = "@login")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports.html," +
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:")
@ConfigurationParameter(key = ANSI_COLORS_DISABLED_PROPERTY_NAME, value = "true")
@ConfigurationParameter(key = PLUGIN_PUBLISH_ENABLED_PROPERTY_NAME, value = "true")

public class TestRunner {


}
