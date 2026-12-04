import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class BacteriaColony {
   public static void main(String[] args) throws FileNotFoundException{
      Scanner input = new Scanner(System.in);
      
      System.out.print("Enter input file name: ");
      String inputFile = input.nextLine();
      
      System.out.print("Enter output file name: ");
      String outputFile = input.nextLine();
      
      System.out.print("Enter number of generations: ");
      int generations = input.nextInt();
      
      if(generations < 1 ){
         System.out.println("Invalid generation input!");
         return;
      }
      
      int[][] colony = readGrid(inputFile);
      
      int[][] result = simulate(colony, generations);
      
      int totalAlive = countAlive(result);
      
      System.out.println("Alive bacteria: " + totalAlive);
      
      writerGrid(outputFile, result);
      
      input.close();
   }
   
   public static int[][] readGrid(String fileName) throws FileNotFoundException {
      File file = new File(fileName);
      Scanner reader = new Scanner(file);
      
      int[][] colony = new int[Integer.parseInt(reader.next())][Integer.parseInt(reader.next())];
      
      for(int i = 0;i < colony.length;i++){
         for(int k = 0;k < colony[0].length;k++){
            colony[i][k] = Integer.parseInt(reader.next());
         }
      }
      
      reader.close();
      return colony;
   }
   
   public static int countNeighbors(int[][] grid,int row,int col){
      int count = 0;
      for(int i = col-1;i < col+2;i++){
         if(i < 0 || i > grid[0].length-1){
            continue;
         } else {
            for(int k = row-1;k < row+2;k++){
               if(k < 0 || k > grid.length-1){
                  continue;
               } else {
                  if(grid[k][i] == 1 && !(k == row && i == col)){
                     count++;
                  }
               }
            }
         }
      }
      if(count < 0){
         count = 0;
      }
      return count;  
   }
   
   public static int[][] nextGeneration(int[][] grid){
      int[][] generation = new int[grid.length][grid[0].length];
      for(int i = 0;i < grid.length;i++){
         for(int k = 0;k < grid[0].length;k++){
            if(grid[i][k] == 1){
               if(countNeighbors(grid,i,k) == 0 || countNeighbors(grid,i,k) == 1){
                  generation[i][k] = 0;
               } else if(countNeighbors(grid,i,k) == 2 || countNeighbors(grid,i,k) == 3){
                  generation[i][k] = 1;
               } else {
                  generation[i][k] = 0;
               } 
            } else {
               if(countNeighbors(grid,i,k) == 3){
                  generation[i][k] = 1;
               } else {
                  generation[i][k] = 0;
               }
            }
         }
      }
      return generation;
   }
   
   public static int[][] simulate(int[][] grid,int generations){
      
      for(int i = 0;i < generations;i++){
         grid = nextGeneration(grid);
      }
      
      return grid;
   }
   
   public static int countAlive(int[][] grid){
      int count = 0;
      for(int i = 0;i < grid.length;i++){
         for(int k = 0;k < grid[0].length;k++){
            if(grid[i][k] == 1){
               count++;
            }
         }
      }
      return count;
   }
   
   public static void writerGrid(String fileName, int[][] grid) throws FileNotFoundException{
      PrintWriter writer = new PrintWriter(fileName);
      int row = grid.length;
      int col = grid[0].length;
      
      writer.print(row + " ");
      writer.print(col);
      writer.println();
      for(int i = 0;i < row;i++){
         for(int k = 0;k < col;k++){
            writer.print(grid[i][k] + " ");
         }
         writer.println();
      }
      
      writer.close();
   }
}
