import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Puzzle 
{
	private int puzzleSize;		//puzzle size
	private int[][] puzzle;		//puzzle 
	private int endSlot;		//last position in puzzle
	private int rangeOfnumbers; //number from to n
	private String outputFile;  //name of an output file 
	
	//public constructor 
	public Puzzle(int puzzleSize , int[][] puzzle)
	{
		this.puzzleSize = puzzleSize;
		this.puzzle = puzzle;
		this.endSlot = (puzzleSize*puzzleSize)-1;
		this.rangeOfnumbers = puzzleSize;
	}
	
	//method solves the puzzle
	public void solve()
	{
		if(fill(0))
		{
			display();	//display solution
			writeFile();//write solution to a file
			
		}
		else
			System.out.println("No solution");
	}
	
	//method fills the puzzle
	private boolean fill(int location)
	{
		int x = location/puzzleSize;              //find x,y coordinates of
        int y = location%puzzleSize;              //current location
        int value;
        
        
        if(location > endSlot)					  //if location exceeds last slot
        	return true;						  //all slots are filled , return true
        
        else if(puzzle[x][y] == -1)					  // if current location is blocked
        	return fill(location+1);
		
        else if(puzzle[x][y]>=1 && puzzle[x][y] <= rangeOfnumbers) // if current location is filled with 1-n
        	return fill(location+1);
        
        else //otherwise
        {
        	int save = puzzle[x][y];

        	//try numbers 1-n
        	for(value = 1 ; value <= rangeOfnumbers ; value++)
        	{
        		//check if the current value can be placed at current location
        		if(isValidPlacment(save,value))
        		{
        			//place value in location
        			puzzle[x][y] = value;	
        			
        			if (check(x, y) && fill(location+1))
                        return true;
        			
        		}
        		
        	}
        	
        	puzzle[x][y] = save;
        	return false;
        }
		          
	}
	
	//method checks of value is placed in a right location 
	private boolean isValidPlacment(int slot , int value)
	{
		//check for even slot 
		if(slot == 100)
			return value % 2 == 0 ;
		//check for odd slot
		else if(slot == 101)
			return value % 2 == 1;
		else //normal slot that takes any number 
			return true;
	}
	
	//method checks whether a value at a given location causes any conflicts 
	private boolean check(int x , int y )
	{
		int a, b, i, j;
		
		int squareRt = (int) Math.sqrt(puzzleSize);
	        
        for (j = 0; j < puzzleSize; j++)         //check value causes conflict in row
            if (j != y && puzzle[x][j] == puzzle[x][y])
                return false;   
                
        for (i = 0; i < puzzleSize; i++)         //check value causes conflict in column
            if (i != x && puzzle[i][y] == puzzle[x][y])
                return false;
            
        a = (x/squareRt)*squareRt;
        b = (y/squareRt)*squareRt;
	   
        for (i = 0; i < squareRt; i++) 
        {
            for (j = 0; j < squareRt; j++)
            {
                if (a + i == x && b + j == y)
                	continue;          // skip only the current cell
                if (puzzle[a + i][b + j] == puzzle[x][y])
                	return false;
            }
        }

        
		return true;
	}
	
	//method displays the puzzle
	private void display()
	{
      for (int x = 0; x < puzzleSize; x++)
      {
          for (int y = 0; y < puzzleSize; y++)
          {
        	  if(puzzle[x][y] == -1)
        		  System.out.print("b ");
        	  else
        		  System.out.print(puzzle[x][y]+" ");
          }
          System.out.println();
      }	
	}
	
	 //method sets the output file name
   	public void setoutPutFile(String outputFile)
   	{
   		this.outputFile = outputFile;
   	}
   	
	//method writes the solved puzzle to file 
	private void writeFile()
	{
		//creating output file
  		File resultFile = new File(outputFile);
  		
  		try
  		{
			//write to file using printWriter
			PrintWriter outptF = new PrintWriter(resultFile);
			
			//converting string board to numerical array
			for(int x = 0 ; x < puzzleSize ; x++)
			{
				for(int y = 0 ; y < puzzleSize ; y++)
				{
					if(puzzle[x][y] == -1)
						outptF.print("b ");
					else
						outptF.print(puzzle[x][y]+" ");
				}
				outptF.println();
			}
			
			
			//close the file 
  			outptF.close(); 	
  		}
  		catch(FileNotFoundException e)
  		{
  			System.out.println(e);
  		}
	}
	
}
