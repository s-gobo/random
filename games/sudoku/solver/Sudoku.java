import java.util.*;

public class Sudoku {
  public static void main(String[] args) {
    String test = "\n\n\n\n6\n\n\n9\n7\n\n3\n\n\n\n\n\n\n\n4\n\n9\n3\n\n\n\n\n1\n\n\n8\n7\n\n\n\n\n9\n\n\n6\n8\n\n1\n7\n\n\n3\n\n\n\n\n9\n5\n\n\n8\n\n\n\n\n2\n9\n\n3\n\n\n\n\n\n\n\n2\n\n1\n4\n\n\n3\n\n\n\n\n";
    
    List<List<List<Integer>>> grid = new ArrayList<>();
    
    List<Integer> possibilities = new ArrayList<>();
    for (int i = 1; i <= 9; i++) {
      possibilities.add(i);
    }
    
    for (int i = 0; i < 9; i++) {
      List<List<Integer>> row = new ArrayList<>();
      for (int j = 1; j <= 9; j++) {
        row.add(new ArrayList<>(possibilities));
      }
      grid.add(row);
    }
    
    // for (List<List<Integer>> row : grid) {
    //   for (List<Integer> cell : row) {
    //     System.out.println(cell);
    //   }
    //   System.out.println();
    // }
    
    /** INPUT */
    
    try (Scanner in = new Scanner(test)) {
      for (int i = 1; i <= 9; i++) {
        fill: for (int j = 1; j <= 9; j++) {
          System.out.print("Row " + i + " Col " + j + ": ");
          String ln;
          int num;
          
          get: do {
            ln = in.nextLine();
            try {
              num = Integer.parseInt(ln);
            } catch (NumberFormatException e){
              continue fill;
            }
            
            if (num > 9 || num < 1) {
              System.out.print("Number must be between 1 and 9 inclusive: ");
              continue get;
            }
            
            boolean result = add(grid, i, j, num);
            
            if (!result) {
              System.out.println("ERROR");
            }
            
            
            // System.out.println();
            // for (List<List<Integer>> row : grid) {
            //   for (List<Integer> cell : row) {
            //     System.out.printf("%-28s", cell);
            //   }
            //   System.out.println();
            // }
            
            break;
          } while (true);
        }
      }
    }
    
    List<List<List<List<Integer>>>> solutions = new ArrayList<>();
    split(solutions, grid);
    
    
    System.out.println();
    for (List<List<Integer>> row : grid) {
      for (List<Integer> cell : row) {
        System.out.printf("%-20s", cell);
      }
      System.out.println();
    }
  }
  
  private static boolean add(List<List<List<Integer>>> grid, int i, int j, int num) {
    List<Integer> possibilities = grid.get(i - 1).get(j - 1);
    if (!possibilities.contains(num)) {
      return false;
    }
    possibilities.clear();
    possibilities.add(num);
    
    for (int k = 1; k <= 9; k++) {
      remove(grid, i, k, num);
    }
    for (int k = 1; k <= 9; k++) {
      remove(grid, k, j, num);
    }
    
    
    for (int k = 1; k <= 3; k++) {
      for (int l = 1; l <= 3; l++) {
        remove(grid, (i - 1) / 3 * 3 + k, (j - 1) / 3 * 3 + l, num);
      }
    }
    
    return true;
  }
  
  private static void remove(List<List<List<Integer>>> grid, int i, int j, int num) {
    List<Integer> possibilities = grid.get(i - 1).get(j - 1);
    if (possibilities.size() <= 1) {
      return;
    }
    possibilities.remove((Integer) num);
    if (possibilities.size() == 1) {
      add(grid, i, j, possibilities.get(0));
    }
  }
  
  private static void split(List<List<List<List<Integer>>>> solutions,
      List<List<List<Integer>>> grid) {for (List<List<Integer>> row : grid) {
    for (List<Integer> cell : row) {
      System.out.printf("%-15s", cell);
    }
    System.out.println();
    }
  }
}
