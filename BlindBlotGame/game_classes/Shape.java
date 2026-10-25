package game;

//sets up shape class
public class Shape{

  //Attributes of shape class
  private String name;
  private boolean[][] mask;
  private Board board;

  //the static variables for different shape colours
  public static final String RESET       = "\033[0m";
  public static final String COL_SQUARE  = "\033[93m";
  public static final String COL_Z       = "\033[96m";
  public static final String COL_FIGEIGHT = "\033[92m";
  public static final String COL_STAR    = "\033[95m";


  //the boolean masks of square, star, letter z, and figure 8 (optional shape) shapes
  public static final boolean[][] SQUARE = {
    {true, true, true, true, true},
    {true, false, false, false, true},
    {true, false, false, false, true},
    {true, false, false, false, true},
    {true, true, true, true, true}
  };

  public static final boolean[][] LETTER_Z={
    {true, true, true, true, true},
    {false, false, false, true, false},
    {false, false, true, false, false},
    {false, true, false, false, false},
    {true, true, true, true, true}
  };

  public static final boolean[][] STAR={
      {false, false, true,  false, false},
      {true,  false, true,  false, true },
      {false, true,  true,  true,  false},
      {true,  false, true,  false, true },
      {false, false, true,  false, false}
    };

  public static final boolean[][] FIGURE_8={
    {true, true, true, true, true},
    {true, false, false, false, true},
    {true, true, true, true, true},
    {true, false, false, false, true},
    {true, true, true, true, true}
  };
  

  //overloaded the shape constructor
  public Shape(String n, Board b){
    name = n;
    boolean[][] mask = new boolean[5][5];
    board = b;
  }

  //getters and setters
  public String getName(){
    return name;
  }

  public Board getBoard(){
    return board;
  }

  public boolean[][] mask(){
    return mask;
  }

  public void setName(String n){
    name = n;
  }

  public void setMask(boolean[][] m){
    mask = m;
  }

//drawing square
  public void drawSquare(int startRow, int startCol){
    for (int row = 0; row<5; row++){
      for (int col = 0; col<5; col++){
        if (SQUARE[row][col] == true){
          board.setBoardGrid(startRow + row, startCol+ col, COL_SQUARE + "  O "+RESET);
        }
        else{
          board.setBoardGrid(startRow + row, startCol+ col, RESET+"  - ");
        }
      }
    }
  }

  //drawing star
  public void drawStar(int startRow, int startCol){
    for (int row = 0; row<5; row++){
      for (int col = 0; col<5; col++){
        if (STAR[row][col] == true){
          board.setBoardGrid(startRow + row, startCol+ col, COL_STAR + "  O "+RESET);
        }
      }
    }
  }

  //drawing z

  public void drawZ(int startRow, int startCol){
    for (int row = 0; row<5; row++){
      for (int col = 0; col<5; col++){
        if (LETTER_Z[row][col] == true){
          board.setBoardGrid(startRow + row, startCol+ col, COL_Z+"  O "+RESET);
        }
      }
    }
  }

  // drawing eight
  public void drawEight(int startRow, int startCol){
    for (int row = 0; row<5; row++){
      for (int col = 0; col<5; col++){
        if (FIGURE_8[row][col] == true){
          board.setBoardGrid(startRow + row, startCol+ col, COL_FIGEIGHT+"  O "+RESET);
        }
      }
    }
  }

  
  
}
