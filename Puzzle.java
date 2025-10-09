
public class Puzzle 
{
	private int puzzleSize;		//puzzle size
	private char[][] puzzle;	//puzzle 
	private int endSlot;		//last position in puzzle
	
	//public constructor 
	public Puzzle(int puzzleSize , char[][] puzzle)
	{
		this.puzzleSize = puzzleSize;
		this.puzzle = puzzle;
		this.endSlot = (puzzleSize*puzzleSize)-1;
	}
	
	//method solves the puzzle
	public void solve()
	{
		if(fill(0))
			display();
		else
			System.out.println("No solution");
	}
	
	//method fills the puzzle
	private boolean fill(int location)
	{
		int x = location/puzzleSize;              //find x,y coordinates of
        int y = location%puzzleSize;              //current location
        int value;
        
		
		if(location >endSlot)	//if location exceeds board
			return true;		//whole board is filled
		else if(puzzle[x][y] == 'b' || Character.isDigit(puzzle[x][y])) //if location already has 
			return fill(location+1);											   //a value , fill rest of board
		else
		{
			char slotType = puzzle[x][y];
			
			for(value = 1 ; value <= puzzleSize ; value++)
			{
				if (slotType == 'e' && value % 2 != 0) 
					continue;   // even slot, odd value -> skip
			    if (slotType == 'o' && value % 2 != 1) 
			    	continue;   // odd slot, even value -> skip

			    char oneChar = (char) ('0' + value);

			    if (check(x, y, oneChar))
			    {
			        char save = puzzle[x][y];
			        puzzle[x][y] = oneChar;                
			        
			        if (fill(location + 1)) 			    // place
			        	return true;   					   // recurse once
			        
			        puzzle[x][y] = save;                   // backtrack
			    }     
			}
		
		}
		
		
		  return false;                //empty the location and backtrack
	}
	
	
	
	//method checks whether a value at a given location causes any conflicts 
	private boolean check(int x , int y , char oneChar)
	{

		int i, j;
		
		//check value causes conflict in row
	    for (j = 0; j < puzzleSize; j++) {
	        if (j != y && puzzle[x][j] == oneChar)
	        	return false;
	    }
	    //check value causes conflict in column
	    for (i = 0; i < puzzleSize; i++) {
	        if (i != x && puzzle[i][y] == oneChar) 
	        	return false;
	    }
	    
	    int regionSize = (int) Math.sqrt(puzzleSize);
		
	    int r0 = (x / regionSize) * regionSize;                // region start row
	    int c0 = (y / regionSize) * regionSize;                // region start col

	    for (int r = r0; r < r0 + regionSize; r++)
	        for (int c = c0; c < c0 + regionSize; c++)
	            if ((r != x || c != y) && puzzle[r][c] == oneChar)
	                return false;


	   
        
		return true;
	}
	
	//method displays the puzzle
	private void display()
	{
      for (int i = 0; i < puzzleSize; i++)
      {
          for (int j = 0; j < puzzleSize; j++)
              System.out.print(puzzle[i][j] + " ");
          System.out.println();
      }	
	}
	
	
	
}
