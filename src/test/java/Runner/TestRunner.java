package Runner;

import org.junit.platform.suite.api.*;

import static io.cucumber.core.options.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("Features")

@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "Steps"
)

@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, " +
                "html:target/cucumber-report.html, " +
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
)

@ConfigurationParameter(
        key = ANSI_COLORS_DISABLED_PROPERTY_NAME,
        value = "true"
)

public class TestRunner {

}