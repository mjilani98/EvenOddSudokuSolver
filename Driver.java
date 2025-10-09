import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Driver 
{
	
	public static void main(String[] args)
	{
		//scanner object
		Scanner input = new Scanner(System.in);
		
		Scanner fin = null; 
		
		//getting the input file name
		System.out.println("Enter an input file name : ");
		String inputName = input.nextLine();
		
		System.out.println("Enter an output file name");
		String outputName = input.nextLine();
		
		int puzzleSize = 0 ;	//puzzle size
		String[][] board = null;//string puzzle
		int[][] puzzle = null;  //numerical puzzle
		
		
		//open an input file and getting the puzzle 
		try
		{
			File inputFile = new File(inputName);
			
			fin = new Scanner(inputFile);
			
			//get the puzzle size 
			puzzleSize = fin.nextInt();

			//Initialize String board
			board = new String[puzzleSize][puzzleSize];
			
			for (int x = 0; x < puzzleSize; x++) 
			{          
	            for (int y = 0; y < puzzleSize; y++) 
	            {
	                if (fin.hasNext()) 
	                {            
	                    board[x][y] = fin.next();
	                }
	            }
			}
			
			//initializing puzzle
			puzzle = new int[puzzleSize][puzzleSize];
			
			//converting string board to numerical array
			for(int x = 0 ; x < puzzleSize ; x++)
			{
				for(int y = 0 ; y < puzzleSize ; y++)
				{
					//b -> blocked 
					if(board[x][y].equals("b"))
						puzzle[x][y] = -1;
					//w -> can store numbers 1-n
					else if(board[x][y].equals("w"))
						puzzle[x][y] = 0;
					//e -> only even numbers
					else if(board[x][y].equals("e"))
						puzzle[x][y] = 100;
					//o -> only odd numbers
					else if(board[x][y].equals("o"))
						puzzle[x][y] = 101;
					else//else store the number from file
						puzzle[x][y] = Integer.parseInt(board[x][y]);
					
					
				}
			}

			
		}
		catch(FileNotFoundException ex)
		{
			System.out.println(ex.getMessage());
		}
		
		//create a puzzle 
		Puzzle object = new Puzzle(puzzleSize,puzzle);
		
		//send output file name to class
		object.setoutPutFile(outputName);
		
		//solve the puzzle 
		object.solve();
		
				
	}
	
}
