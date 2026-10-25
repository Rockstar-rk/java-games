package game;


//Board class
public class Board{


  //attributes of Board class
  private String boardGrid [][] = new String [14][20];
  public int [][] randScore = new int [14][20];
  private int totalScore;
  private int shapesDrawn;

  //colors
  public static final String RESET       = "\033[0m";
  public static final String DARK        = "\033[90m";
  public static final String COL_SQUARE  = "\033[93m";
  public static final String COL_Z       = "\033[96m";
  public static final String COL_STAR    = "\033[95m";



  //constructor
  
  public Board(){

    if (boardGrid!=null){
      for(int row = 0; row<14; row++){
        for(int col = 0; col<20; col++){
  
          boardGrid [row][col] ="  - ";
  
          
        }
      }
    }
    
  }



  //getter

  public int getScore(){
    return totalScore;
  }

  public int getShapesDrawn(){
    return shapesDrawn;
  }
  
  public String[][] getBoardGrid(){

    return boardGrid;
  
  }


//setter
  
  public void setBoardGrid(int row, int col, String c){

    if(row >= 0 && row<= 14 && col >= 0 && col<=20){
      boardGrid[row][col] = c;
    }
    else{
      throw new IllegalArgumentException("row must between 0-9 and column must be between 0-15");
    }
    
  }

  public void setScore(int total){
    if (total>=0)
      System.out.println(total);
    else
      throw new IllegalArgumentException("The total score cannot be a negative number!");
  }

  public void setShapesDrawn(int shapes){
    if (shapes>=0)
      System.out.println(shapes);
    else
      throw new IllegalArgumentException("The number of shapes drawn cannot be a negative number!");
  }


//instance methods



  public String toString(){


    String output = "";
    

    int num = 0;

    output+= "\n       0   1   2   3   4   5   6   7   8   9   10  11  12  13  14  15  16  17  18  19\n";

    for(int row = 0; row<14; row++){
      for(int col = 0; col<20; col++){
        
        if(col == 0 && row<10){
          output += (num + "   |");
          num++;
        }else if (col==0 && row>=10){
          output += (num+"  |");
          num++;
        }
        if(col!=19)
          output += boardGrid [row][col];
        else
          output+=(boardGrid[row][col]+"  |");
       

        

      }
      output+= "\n";
      
      }

    return output;
  }


  //instance methods



//randomizes scores for 20 random cells 
  
  public int[][] randomizeScore(){

    int x=0;

    

    while(x<20){
      int randNum = (int)(9*Math.random())+1;
      int randRow = (int)(14*Math.random());
      int randCol = (int)(20*Math.random());

      if(randScore[randRow][randCol]>0)
        x--;
      else
        randScore[randRow][randCol] = randNum;

      x++;
    }

    return randScore;
  }


//resets board

  public void resetBoard(){
    for(int row = 0; row<14; row++){
      for(int col = 0; col<20; col++){

        boardGrid [row][col] = RESET+"  - ";

        
        }
    }
    
  }


  //update score

  public int updateScore(){

    totalScore=0;
    
    for(int row = 0; row<14; row++){
      for(int col = 0; col<20; col++){

          if(boardGrid[row][col].contains("  O ") && randScore[row][col]>0 ){
            totalScore += randScore[row][col];
          }

        
        }
    }

    return totalScore;

    
  }


  
  
  



  
  
}
