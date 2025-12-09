package pac1;

import org.testng.annotations.Test;

public class CreateContact {
	@Test
	public void createcontacttest() {
		
		String URL=System.getProperty("url");
		String BROWSER=System.getProperty("browser","chrome");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);


		
		System.out.println("execute create contact test");
	}
	
	@Test
	public void modifycontact() {
		System.out.println("execute modify contact");
	}

}
