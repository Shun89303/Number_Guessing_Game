package numberGuessingGame;

public class Number_Finder 
{
	int minNumber = 0;
	int maxNumber = 30;
	int realNumber = (int) ( Math.random()*31 ); 
	static int attempt = 3;
	
	String welcome() 
	{
		return "Welcome to Number Guessing Game";
	}
	
	String guess() 
	{
		return "Guess The Number Between ('"+minNumber+"' And '"+maxNumber+"').";
	}
	
	String invalidInputExplain() 
	{
		return "Invalid. Enter a number between "+ minNumber +" and "+ maxNumber ;
	}
	
	String complete() 
	{
		return "Congratulations, you guessed correct!";
	}
	
	String greater()
	{
		int min = realNumber-4;
		int max = realNumber+3;
		
		if (min<0) 
		{
			min = 0;
		}
		
		if (max>30) 
		{
			max = 30;
		}
		
		return "Too big, the number is between "+min+" and "+max;
	}
	
	String smaller() 
	{
		int min = realNumber-4;
		int max = realNumber+3;
		
		if (min<0) 
		{
			min = 0;
		}
		
		if (max>30) 
		{
			max = 30;
		}
		
		return "Too small, the number is between "+min+" and "+max;
	}
	
	String attempt() 
	{
		return "Remaining attempt(s): "+ attempt ;
	}
	
	String again() 
	{
		return "Do You Want To Play Again?";
	}
	
	String check(int userNumber) 
	{
		int sameCase = 0;
		int greaterCase = 0;
		int smallerCase = 0;
		
		if (userNumber==realNumber) 
		{
			sameCase++;
		}
		
		if (userNumber>realNumber) 
		{
			greaterCase++;
		}
		
		if (userNumber<realNumber) 
		{
			smallerCase++;
		}
		
		
		if (sameCase>0) 
		{
			return complete();
		}
		
		if (greaterCase>0) 
		{
			attempt--;
			return greater();
		}
		
		if (smallerCase>0) 
		{
			attempt--;
			return smaller();
		}
		
			else 
			{
				return null;
			}
	}
	
	String continuation(String string) 
	{
		if (string.equalsIgnoreCase( complete() ) ) 
		{
			return again();
		}
		
		if (string.equalsIgnoreCase( greater() ) ) 
		{
			return attempt();
		}
		
		if (string.equalsIgnoreCase( smaller() ) ) 
		{
			return attempt();
		}
		
			else 
			{
				return null;
			}
	}
	
	String gameOver() 
	{
		return "Out Of Attempts. Game Over.";
	}
	
	String last(String continuation) 
	{
		if (continuation.equalsIgnoreCase(attempt())) 
		{
			if (attempt==0)
			{
				return gameOver();
			}
			
			else 
			{
				return null;
			}
		}
		
		else 
		{
			return null;
		}
		
	}
}