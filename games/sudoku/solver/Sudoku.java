import java.util.*;

public class Sudoku {
  public static void main(String[] args) {
    
    // String test = "7\n\n\n\n5\n8\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n9\n7\n8\n\n3\n2\n5\n\n\n\n\n2\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n8\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n7\n8\n\n3\n\n\n";
    String test = "7\n\n\n\n5\n\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n\n7\n8\n\n3\n\n5\n\n\n\n\n\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n\n\n\n\n\n\n";
    // String test = "\n\n\n\n6\n\n\n9\n7\n\n3\n\n\n\n\n\n\n\n4\n\n9\n3\n\n\n\n\n1\n\n\n8\n7\n\n\n\n\n9\n\n\n6\n8\n\n1\n7\n\n\n3\n\n\n\n\n9\n5\n\n\n8\n\n\n\n\n2\n9\n\n3\n\n\n\n\n\n\n\n2\n\n1\n4\n\n\n3\n\n\n\n\n";
    // String test = "3\n\n\n\n4\n\n\n7\n\n\n\n6\n\n2\n\n\n\n\n5\n\n\n7\n\n6\n\n\n9\n\n\n5\n3\n\n1\n\n2\n\n\n\n\n\n6\n\n\n\n\n9\n\n\n\n\n\n8\n\n\n\n3\n\n\n\n\n\n\n2\n\n\n\n4\n\n\n\n\n\n\n\n1\n5\n\n7\n\n3\n\n";
    
    List<List<List<Integer>>> grid = new ArrayList<>(9);
    
    
    List<Integer> possibilities = new ArrayList<>(9);
    for (int i = 1; i <= 9; i++) {
      possibilities.add(i);
    }
    
    for (int i = 0; i < 9; i++) {
      List<List<Integer>> row = new ArrayList<>(9);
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
            // System.out.println();
            
            break;
          } while (true);
        }
      }
    }
    
    // System.out.println();
    // for (List<List<Integer>> row : grid) {
    //   for (List<Integer> cell : row) {
    //     System.out.printf("%-28s", cell);
    //   }
    //   System.out.println();
    // }
    
    long timeSt = System.nanoTime();
    
    List<List<List<List<Integer>>>> solutions = new ArrayList<>();
    
    System.out.println(grid);
    split(solutions, grid);
    
    
    System.out.println();
    long timeEnd = System.nanoTime();
    System.out.println(solutions.size() + " solution(s) found in " + (timeEnd - timeSt) / 1_000_000.0 + " ms");
    
    for (int i = 0; i < solutions.size(); i++) {
      System.out.println("\n\nSOLUTION " + (i + 1) + ":");
      for (List<List<Integer>> row : solutions.get(i)) {
        for (List<Integer> cell : row) {
          System.out.printf("%-2s", cell.get(0));
        }
        System.out.println();
      }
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
      if (k == j) {
        continue;
      }
      boolean result = remove(grid, i, k, num);
      if (!result) {
        return false;
      }
    }
    for (int k = 1; k <= 9; k++) {
      if (k == i) {
        continue;
      }
      boolean result = remove(grid, k, j, num);
      if (!result) {
        return false;
      }
    }
    
    
    for (int k = 1; k <= 3; k++) {
      for (int l = 1; l <= 3; l++) {
        if ((i - 1) / 3 * 3 + k == i && (j - 1) / 3 * 3 + l == j) {
          continue;
        }
        boolean result = remove(grid, (i - 1) / 3 * 3 + k, (j - 1) / 3 * 3 + l, num);
        if (!result) {
          return false;
        }
      }
    }
    
    return true;
  }
  
  private static boolean remove(List<List<List<Integer>>> grid, int i, int j, int num) {
    List<Integer> possibilities = grid.get(i - 1).get(j - 1);
    if (possibilities.size() <= 1) {
      return possibilities.get(0) != num;
    }
    possibilities.remove((Integer) num);
    if (possibilities.size() == 1) {
      boolean result = add(grid, i, j, possibilities.get(0));
      return result;
    }
    return true;
  }
  
  private static void split(List<List<List<List<Integer>>>> solutions,
      List<List<List<Integer>>> grid) {
    
    int unsureI = -1;
    int unsureJ = -1;
    
    // System.out.println("\n sols:\n" + solutions.size());
    // System.out.println("\n checking:\n" + grid);
    
    System.out.println(grid.toString().equals("[[[7], [3, 8], [4, 8], [3, 4, 6, 9], [5], [1, 4, 6, 8, 9], [1, 4], [4, 6], [2]], [[6], [3, 8], [5], [3, 4], [1, 4, 8], [2], [1, 4], [4, 7], [9]], [[2], [1], [9], [4, 6], [7], [4, 6], [4, 5], [3], [8]], [[1, 9], [6, 9], [7], [8], [2, 6], [3], [2, 9], [5], [4]], [[5, 9], [5, 6, 8, 9], [2, 8], [2, 4, 6, 7], [2, 4, 6], [4, 6, 7], [2, 8, 9], [1], [3]], [[3], [4], [2, 8], [1], [9], [5], [6], [2, 8], [7]], [[1, 4, 5], [5, 7], [3], [2, 4, 5, 6, 7], [1, 2, 4, 6, 8], [1, 4, 6, 7, 8], [1, 2, 4, 5, 8], [9], [1, 5, 6]], [[8], [5, 9], [1, 4], [2, 4, 5, 6, 9], [3], [1, 4, 6, 9], [7], [2, 4, 6], [1, 5, 6]], [[1, 4, 5, 9], [2], [6], [4, 5, 7, 9], [1, 4, 8], [1, 4, 7, 8, 9], [1, 3, 4, 5, 8], [4, 8], [1, 5]]]"));
    
    search: for (int i = 0; i < grid.size(); i++) {
      List<List<Integer>> row = grid.get(i);
      for (int j = 0; j < row.size(); j++) {
        List<Integer> cell = row.get(j);
        if (cell.size() > 1) {
          unsureI = i;
          unsureJ = j;
          break search;
        }
      }
    }
    
    if (unsureI == -1) {
      solutions.add(grid);
      return;
    }
    
    List<Integer> unsure = grid.get(unsureI).get(unsureJ);
    
    unsureI++;
    unsureJ++;
    for (int i = 0; i < unsure.size(); i++) {
      
      List<List<List<Integer>>> copy = new ArrayList<>(9);
      for (List<List<Integer>> row : grid) {
        List<List<Integer>> rowCopy = new ArrayList<>(9);
        copy.add(rowCopy);
        for (List<Integer> cell : row) {
          rowCopy.add(new ArrayList<>(cell));
        }
      }
      
      // System.out.println();
      // for (List<List<Integer>> row : copy) {
      //   for (List<Integer> cell : row) {
      //     System.out.printf("%-28s", cell);
      //   }
      //   System.out.println();
      // }
      // System.out.println();
      
      boolean result = add(copy, unsureI, unsureJ, unsure.get(i));
      if (!result) {
        return;
      }
      split(solutions, copy);
    }
  }
}
