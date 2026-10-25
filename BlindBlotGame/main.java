import game.*;
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws InterruptedException{
        //Create scanner input 
        Scanner input = new Scanner(System.in);

        //Variables
        int choiceNum = 0, gameNum=0, shapeNum=0, moves=0, points=0, shapes=0, prevPoints=0;

        //Array List
        ArrayList <String> moveStore = new ArrayList<>();

        //Instantiating classes
        Board b1 = new Board();
        Shape s1 = new Shape("Square", b1);

        //do-while loop for the main menu
        do{
          System.out.println("\t\tShape Slinger - Main Menu\n1. New Game\n2. Instructions\n3. Quit\nChoice: ");
          try{
            choiceNum = input.nextInt();
          }catch(InputMismatchException e){
            System.out.println("Invalid input! Enter a number!");
            input.next();
          }
          //The whole game runs when choice is 1
          if (choiceNum==1){
            //Prints the board
            System.out.println(b1);
            b1.randomizeScore();
            moveStore.clear();
            moves=0;
            System.out.println("Pink - Square\tBlue - Letter S\t Yellow - Star\t- Empty");
            //Prints the main menu and presents options for the user to play the game, check move history, reset board, or main menu
            do{
              System.out.print("_______________________________________________________\n[1] Draw a shape\n[2] Move history\n[3] New board (resets score and board)\n[4] Go back to main menu\n_______________________________________________________\nChoice Number: ");
              try{
                gameNum = input.nextInt();
              }catch(InputMismatchException e){
                System.out.println("Invalid Input!");
                input.next();
              }
              //presents user with shape options if they choose to put shape
              if (gameNum==1){
                int startRow =0, startCol=0;
                do{
                  System.out.println("1. Square (5x5) \n2. Letter Z (5x5) \n3. Star (5x5)\n4. Figure 8 (Unlock at 15 points)\n5. Cancel\n_______________________");
                  try{
                    shapeNum = input.nextInt();
                  }catch(InputMismatchException e){
                    System.out.println("Invalid input! Enter a number");
                    input.next();
                  }
                   //draws the shape square if choice is 1 and adds to move history, prompts user to input row and column for shape
                  if (shapeNum==1){
                    do{
                      System.out.println("Enter the starting row of the square (0-9): ");
                       try{
                         startRow=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startRow<0 || startRow>9);
                     do{
                      System.out.println("Enter the starting column of the square (0-15): ");
                       try{
                         startCol=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startCol<0 || startCol>15);
                    s1.drawSquare(startRow, startCol);
                    moves++;
                    System.out.println(b1);
                    points = b1.updateScore();
                    System.out.println("Points: "+ points);
                    moveStore.add("Move "+moves+": Entered Square at row "+startRow+", col "+startCol+" -> "+ "+ "+(points-prevPoints)+" pts (total: "+ points+")");
                    prevPoints = b1.updateScore();
                    
                    
                     //draws the shape letter z if choice is 2 and adds to move history, prompts user to input row and column for shape
                  }else if (shapeNum==2){
                    do{
                      System.out.println("Enter the starting row of the Letter Z (0-9): ");
                       try{
                         startRow=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startRow<0 || startRow>9);
                     do{
                      System.out.println("Enter the starting column of the Letter Z (0-15): ");
                       try{
                         startCol=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startCol<0 || startCol>15);
                    s1.drawZ(startRow, startCol);
                    moves++;
                    System.out.println(b1);
                    points = b1.updateScore();
                    System.out.println("Points: "+points);
                    moveStore.add("Move "+moves+": Entered the Letter Z at row "+startRow+", col "+startCol+" -> "+ "+ "+(points-prevPoints)+" pts (total: "+ points+")");
                    prevPoints = b1.updateScore();
                     //draws the star if choice is 3 and adds to move history, prompts user to input row and column for shape
                  }else if (shapeNum==3){
                    do{
                      System.out.println("Enter the starting row of the star (0-9): ");
                       try{
                         startRow=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startRow<0 || startRow>9);
                     do{
                      System.out.println("Enter the starting column of the star (0-15): ");
                       try{
                         startCol=input.nextInt();
                       }catch(InputMismatchException e){
                         System.out.println("Invalid input! Please enter a number!");
                         input.next();
                       }
                    }while(startCol<0 || startCol>15);
                    s1.drawStar(startRow, startCol);
                    moves++;
                    System.out.println(b1);
                    points = b1.updateScore();
                    System.out.println("Points: "+points);
                    moveStore.add("Move "+moves+": Entered Star at row "+startRow+", col "+startCol+" -> "+ "+ "+(points-prevPoints)+" pts (total: "+ points+")");
                    prevPoints = b1.updateScore();
                  //draws the shape figure 8 if choice is 4 and adds to move history
                  }else if (shapeNum==4){
                    if (points>=15){
                      do{
                        System.out.println("Enter the starting row of the Figure 8 (0-9): ");
                         try{
                           startRow=input.nextInt();
                         }catch(InputMismatchException e){
                           System.out.println("Invalid input! Please enter a number!");
                           input.next();
                         }
                      }while(startRow<0 || startRow>9);
                       do{
                        System.out.println("Enter the starting column of the Figure 8 (0-15): ");
                         try{
                           startCol=input.nextInt();
                         }catch(InputMismatchException e){
                           System.out.println("Invalid input! Please enter a number!");
                           input.next();
                         }
                      }while(startCol<0 || startCol>15);
                      s1.drawEight(startRow, startCol);
                      moves++;
                      System.out.println(b1);
                      points = b1.updateScore();
                      System.out.println("Points: "+ points);
                      moveStore.add("Move "+moves+": Entered Figure 8 at row "+startRow+", col "+startCol+" -> "+ "+ "+(points-prevPoints)+" pts (total: "+ points+")");
                      prevPoints = b1.updateScore();
                    }else{
                      System.out.println("You do not have 15 points! Try putting the shape on the board once you get 15 points!");
                      Thread.sleep(3000);
                    }
                  }
                }while(shapeNum<1 || shapeNum>5 || shapeNum!=5);
                //prints board and prints points if shape menu is cancelled
                if(shapeNum==5){
                  System.out.println(b1);
                  System.out.println("Points: "+b1.updateScore());
                }
                //checks move history if any shapes are put otherwise prints a message for no move history
              }else if (gameNum==2){
                if(moves>0){
                  for (int i = 0; i<moveStore.size(); i++){
                    System.out.println(moveStore.get(i));
                  }
                }else{
                  System.out.println("You did not have any shapes, so there is no move history shown.\n");
                }
                //resets the board, the score, and the move history by clearing all of them
              }else if (gameNum==3){
                b1.randomizeScore();
                b1.resetBoard();
                System.out.println(b1);
                points = 0;
                System.out.println("Points: "+b1.updateScore());
                //clears move history when resetting the board
                moveStore.clear();
                moves=0;
              }
            }while(gameNum<1 || gameNum>4 || gameNum!=4);
            //if the game is done (returns to main menu) then points and prevPoints are set to 0 and move history is cleared, while resetting the board
            b1.resetBoard();
            points = 0;
            prevPoints=0;
             try{
                FileWriter fw = new FileWriter("moves.txt");
                PrintWriter pw = new PrintWriter(fw);
                for (int i = 0; i<moveStore.size(); i++){
                 pw.println(moveStore.get(i));
                }
                pw.close();
              }
              catch(IOException e){
                System.out.println("Error writing to file");
              }
            moves=0;
            b1.randomizeScore();
          //prints instructions  if choice is 2
          }else if (choiceNum==2){
            System.out.println("Welcome to Blind Blot! Here are the rules of this game:\nEnter in shapes to earn points and unlock shapes!\nThe points are hidden so if you gain a lot of points somehow, don't be too surprised!\nIf you get 15 points, you will unlock a cool shape! Otherwise, you cannot use the shape. \nLook at your move history when needed, and most importantly, have fun!");
            Thread.sleep(5000);
          }
        }while(choiceNum<1 || choiceNum>3 || choiceNum!=3);
      //ends program if choice is 3 and prints an exit message
      System.out.println("Thank you for playing Shape Slinger!");


        
      
    }
}
