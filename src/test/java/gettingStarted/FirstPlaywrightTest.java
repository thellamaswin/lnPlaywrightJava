package gettingStarted;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class FirstPlaywrightTest {

	public static void main(String[] args) {
		//my first program
		// Creates a new instance of the Playwright engine and
		// do a connection between Java and playwright with Websocket-WS
		Playwright pw = Playwright.create();

		BrowserType browsertype = pw.chromium();

		Browser browser = browsertype.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));

		Page page = browser.newPage();

//		page.pause();

		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		String title = page.title();

		String URL = page.url();

		System.out.println("page title is " + title);

		System.out.println("page URL is " + URL);

		page.getByPlaceholder("Username").click();
		page.getByPlaceholder("Username").fill("admin");

		page.getByPlaceholder("Password").fill("admin123");
		
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example.png")));

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

		page.locator(".oxd-topbar-header-userarea").click();
		page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Logout")).click();

		
		page.close();

		browser.close();

		pw.close();

	}

}
