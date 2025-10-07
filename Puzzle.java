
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
			char save = puzzle[x][y];
			for(value = 1 ; value <= puzzleSize ; value++)
			{
				puzzle[x][y] =(char) value;     //try numbers 1-9 at the location
				
				 if (check(x, y, value) && fill(location+1))
	                    return true;  
			}
			
			puzzle[x][y] =save;             //if none of numbers 1-9 work then
            return false;                //empty the location and backtrack
		}
		
	}
	
	
	
	//method checks whether a value at a given location causes any conflicts 
	private boolean check(int x , int y , int value)
	{

		int a, b, i, j;
		
		//check if value is odd in an even position 
		if(puzzle[x][y] == 'e' && value % 2 == 1)
			return false;
		
		
		//check if value is even in an odd position  
		if(puzzle[x][y] == 'o' && value % 2 == 0)
			return false;
		
        
        for (j = 0; j < puzzleSize; j++)         //check value causes conflict in row
        {
        	if (j != y && puzzle[x][j] == puzzle[x][y])
                return false;
        }
        
        for (i = 0; i < puzzleSize; i++)         //check value causes conflict in column
        {
        	if (i != x && puzzle[i][y] == puzzle[x][y])
                return false;
        }
        
        a = (x/puzzleSize)*puzzleSize; b = (y/puzzleSize)*puzzleSize;       //check value causes conflict in
        for (i = 0; i < puzzleSize; i++)         //3x3 region
             for (j = 0; j < puzzleSize; j++)
                 if ((a + i != x) && (b + j != y) && puzzle[a+i][b+j] == puzzle[x][y])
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
