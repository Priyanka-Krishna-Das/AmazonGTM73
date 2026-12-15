package Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer{
	
	int currCount=0;
	int retry=3;
	
	@Override
	public boolean retry(ITestResult result) {
		if(currCount<retry)
		{
			currCount++;
			System.out.println("Retry Count: " + currCount);
			return true;
		}
		return false;
	}

}
