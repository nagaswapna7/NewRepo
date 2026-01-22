package practice_xml;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromTestNG_XMLTest
{
	@Test
	public void sampleTest(XmlTest test)
	{
		System.out.println("Execute sampleTest");
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
	}
	
}
