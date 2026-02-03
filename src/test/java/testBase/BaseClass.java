package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v144.bluetoothemulation.model.CharacteristicProperties;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	protected static WebDriver driver;
	protected Logger logger;
	protected Properties p= new Properties();
	@BeforeClass(groups = {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os,String br) throws IOException {
		FileReader file= new FileReader("./src//test//resources//config.properties");
		
		p.load(file);
		logger=LogManager.getLogger(getClass());
		
		DesiredCapabilities capability=new DesiredCapabilities();
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			if(os.equalsIgnoreCase("windows")) {
				capability.setPlatform(Platform.WIN10);
			}else if(os.equalsIgnoreCase("mac")) {
				capability.setPlatform(Platform.MAC);
			}else if(os.equalsIgnoreCase("linux")) {
				capability.setPlatform(Platform.LINUX);
			}else {
				System.out.println("Invalid OS");
				return;
			}
			switch(br.toLowerCase()) {
			case "chrome":capability.setBrowserName("chrome");break;
			case "edge":capability.setBrowserName("msedge");break;
			case "firefox":capability.setBrowserName("firefox");break;
			default:System.out.println("Invalid browser");return;
			}
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capability);
		}
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch(br.toLowerCase()) {
			case "chrome":driver=new ChromeDriver();break;
			case "edge":driver=new EdgeDriver();break;
			case "firefox":driver=new FirefoxDriver();break;
			default:System.out.println("Invalid browser");;return;
			}
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("openCartURL"));
		driver.manage().window().maximize();
	}
	@AfterClass(groups = {"Sanity","Regression","Master"})
	public void tearDown() {
		driver.quit();
	}
	@SuppressWarnings("deprecation")
	public String randomValue() {
		return RandomStringUtils.randomAlphabetic(5);
	}
	
	@SuppressWarnings("deprecation")
	public String randomNumber() {
		return RandomStringUtils.randomNumeric(10);
	}
	
	@SuppressWarnings("deprecation")
	public String randomAlphaNumeric() {
		return (RandomStringUtils.randomAlphabetic(5)+"@"+RandomStringUtils.randomNumeric(10));
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" 
				+ tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;
	}

}
