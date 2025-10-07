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
		
		
		char[][] puzzle = null;	//input puzzle
		int puzzleSize = 0 ;	//puzzle size
		
		//open an input file and getting the puzzle 
		try
		{
			File inputFile = new File(inputName);
			
			fin = new Scanner(inputFile);
			
			//get the puzzle size 
			puzzleSize = fin.nextInt();
			
			//initializing puzzle 
			puzzle = new char[puzzleSize][puzzleSize];
			 
			
			//reading the puzzle into one line
			String line = "";
			
			while(fin.hasNext())
			{
				line += fin.next()+"";
			}
			
			//turning line to the puzzle 
			int index = 0 ;				//for each character position in string line
			
			for(int x = 0 ; x < puzzleSize ; x++)
			{
				for(int y =0 ; y < puzzleSize ; y++)
				{
					puzzle[x][y] = line.charAt(index);
					index +=1;			 //move to next character in line
				}
			}
			
			
			
			
		}
		catch(FileNotFoundException ex)
		{
			System.out.println(ex.getMessage());
		}
		
		Puzzle solvePuzzle = new Puzzle(puzzleSize, puzzle);
		
		solvePuzzle.solve();
		
		System.out.println("The program ended");
		
		

		
				
	}
	
}
