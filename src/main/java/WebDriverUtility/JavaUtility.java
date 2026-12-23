package WebDriverUtility;

import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random rand=new Random();
		int randNum=rand.nextInt();
		return randNum;
	}
}
