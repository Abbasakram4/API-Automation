package automation;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features = "C:\\Users\\Dell\\eclipse-workspace\\000000AkramAPIOneonOne\\src\\test\\java\\automation\\login.feature"
, glue = "automation",tags = "@Regression",plugin = {"pretty","html:target/loginreports.html"})

public class Runnerclass {
	
	

}
