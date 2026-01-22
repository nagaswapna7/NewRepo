package practice_maven;

import org.testng.annotations.Test;

public class ReadRunTimeMavenParameterTest {

	@Test
	public void runtimeParameterTest()
	{
		String url = System.getProperty("url");
		String username = System.getProperty("username");
		String password = System.getProperty("password");
		String browser = System.getProperty("browser");
		
		
		
		System.out.println("Env data ==> URL ==>"+url);
		System.out.println("username data ==> USERNAME ==>"+username);
		System.out.println("password data ==> PASSWORD ==>"+password);
		System.out.println("Browser data ==> BROWSER ==>"+browser);
	}

}
