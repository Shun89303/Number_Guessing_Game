package numberGuessingGame;

import javax.swing.*;
import java.awt.*;
public class GameGui extends Number_Finder
{
	JFrame frame;
	
	public GameGui() 
	{
		createFrame();
		designFrame();
	}
	
		void createFrame() 
		{
			frame = new JFrame("Number Guessing Game");
			frame.setSize(500, 300);
			frame.setLocation(400, 250);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		}
		
		void designFrame() 
		{
			Container con = frame.getContentPane();
			con.setLayout(new FlowLayout());
			con.setBackground(Color.LIGHT_GRAY);
		}
		
		void welcomeMessage() 
		{
			String welcome = welcome();
			JOptionPane.showMessageDialog(null, welcome);
		}
		
		int userNumber() 
		{
			return inputSafety();
		}
		
		void wrongInputExplain() 
		{
			String explain = invalidInputExplain();
			JOptionPane.showMessageDialog(null, explain);
		}
		
		int inputSafety() 
		{
			while(true) 
			{
				int userNumber = 0;
				
				String input = JOptionPane.showInputDialog(null, guess());
				
				if (input==null) 
				{
					JOptionPane.showMessageDialog(null, "Game Cancelled.");
					return -1;
				}
				
				if (input.trim().isEmpty()) 
				{
					wrongInputExplain();
					continue;
				}
				
				try 
				{
					userNumber = Integer.valueOf(input);
						if (userNumber>=minNumber && userNumber<=maxNumber) 
						{
							return userNumber;
						}
						else 
						{
							wrongInputExplain();
							continue;
						}
				} 
				catch (NumberFormatException e) 
				{
					wrongInputExplain();
					continue;
				}
			}
		}
		void checkUserNumber(int userNumber) 
		{
			String scenario = check(userNumber);
			JOptionPane.showMessageDialog(null, scenario);
			String continuation = continuation(scenario);
			JOptionPane.showMessageDialog(null, continuation);
			String last = last(continuation);
			if (last==null) {}
			else 
			{
				JOptionPane.showMessageDialog(null, last);
			}
		}

			void flow() 
			{
				welcomeMessage();
				while (true) 
				{
					int userNumber = userNumber();
					if (userNumber==-1) 
					{
						break;
					}
					checkUserNumber(userNumber);
					if ( attempt==0 ) 
					{
						break;
					}
				}
			}
}