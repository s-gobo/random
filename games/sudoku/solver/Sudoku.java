import java.util.*;

/*
 * Solves a sudoku using 3 strategies:
 * 1) what numbers can be in a cell -DONE
 * 2) what cells can have a number -TODO
 * 3) guess and check DFS -DONE
 */

public class Sudoku {
  private static void debugPrintGrid(List<List<List<Integer>>> grid, int spacing) {
    System.out.println();
    for (List<List<Integer>> row : grid) {
      for (List<Integer> cell : row) {
        System.out.printf("%-" + spacing + "s", cell);
      }
      System.out.println();
    }
  }
  
  private static void debugPrintGrid(List<List<List<Integer>>> grid) {
    debugPrintGrid(grid, 28);
  }
  
  private static void debugPrintTargets(List<List<List<List<Integer>>>> targets) {
    System.out.println();
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 9; j++) {
        for (int k = 0; k < 9; k++) {
          System.out.print(
            (i == 0 ? "row" : i == 1 ? "col" : "box") + " " + (j + 1) + "'s " +
            (k + 1) + " at "
          );
          System.out.printf("%-28s", targets.get(i).get(j).get(k));
        }
        System.out.println();
      }
    }
  }
  
  public static void main(String[] args) {
    // String test = "7\n\n\n\n5\n8\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n9\n7\n8\n\n3\n2\n5\n\n\n\n\n2\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n8\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n7\n8\n\n3\n\n\n";
    // String test = "7\n\n\n\n5\n\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n\n7\n8\n\n3\n\n5\n\n\n\n\n\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n\n\n\n\n\n\n";
    // String test = "\n\n\n\n6\n\n\n9\n7\n\n3\n\n\n\n\n\n\n\n4\n\n9\n3\n\n\n\n\n1\n\n\n8\n7\n\n\n\n\n9\n\n\n6\n8\n\n1\n7\n\n\n3\n\n\n\n\n9\n5\n\n\n8\n\n\n\n\n2\n9\n\n3\n\n\n\n\n\n\n\n2\n\n1\n4\n\n\n3\n\n\n\n\n";
    String test = "3\n\n\n\n4\n\n\n7\n\n\n\n6\n\n2\n\n\n\n\n5\n\n\n7\n\n6\n\n\n9\n\n\n5\n3\n\n1\n\n2\n\n\n\n\n\n6\n\n\n\n\n9\n\n\n\n\n\n8\n\n\n\n3\n\n\n\n\n\n\n2\n\n\n\n4\n\n\n\n\n\n\n\n1\n5\n\n7\n\n3\n\n";
    // String test = "7\n\n\n\n5\n\n\n\n\n6\n\n5\n\n\n2\n\n\n9\n\n\n9\n\n7\n\n\n3\n8\n\n9\n7\n8\n\n3\n\n5\n\n\n\n\n\n\n\n\n\n3\n3\n4\n\n1\n9\n\n6\n\n\n\n\n\n\n\n\n\n9\n\n8\n\n\n\n\n\n\n\n\n\n2\n6\n7\n8\n\n\n\n\n";
    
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
    
    List<List<List<List<Integer>>>> targets = new ArrayList<>(3);
    /* 
     * targets: places where a number could be
     * 0 = rows 1 = cols 2 = squares
     * row index
     * number searching for
     * possible col indicies
     */
    for (int i = 0; i < 3; i++) {
      List<List<List<Integer>>> targetBoard = new ArrayList<>(9);
      targets.add(targetBoard);
      for (int j = 0; j < 9; j++) {
        List<List<Integer>> targetRow = new ArrayList<>(9);
        targetBoard.add(targetRow);
        
        for (int k = 0; k < 9; k++) {
          List<Integer> targetCell = new ArrayList<>(possibilities);
          targetRow.add(targetCell);
        }
      }
    }
    
    // debugPrintTargets(targets);
    
    
    /** INPUT */
    
    int unsureI = 0;
    int unsureJ = 0;
    
    input: try (Scanner in = new Scanner(test)) {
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
            
            boolean result = add(grid, i, j, num, targets);
            
            if (!result) {
              System.out.println("ERROR");
            }
            
            break;
          } while (true);
          
          debugPrintTargets(targets);
          debugPrintGrid(grid);
          System.out.print("");
          
          while (grid.get(unsureI).get(unsureJ).size() == 1) {
            unsureI++;
            if (unsureI >= 9) {
              unsureI = 0;
              unsureJ++;
              if (unsureJ >= 9) {
                System.out.println("Wow! The solution was found before you finished inputting!");

                break input;
              }
            }
          }
        }
      }
    }
    
    debugPrintGrid(grid, 5);
    
    // long timeSt = System.nanoTime();
    
    // List<List<List<List<Integer>>>> solutions = new ArrayList<>();
    
    // split(solutions, grid);
    
    
    // System.out.println();
    // long timeEnd = System.nanoTime();
    // System.out.println(solutions.size() + " solution(s) found in " + (timeEnd - timeSt) / 1_000_000.0 + " ms");
  }
  
  private static boolean add(List<List<List<Integer>>> grid, int i, int j, int num, List<List<List<List<Integer>>>> targets) {
    List<Integer> possibilities = grid.get(i - 1).get(j - 1);
    if (!possibilities.contains(num)) {
      return false;
    }
    possibilities.clear();
    possibilities.add(num);
    
    for (int k = 1; k <= 9; k++) {
      if (k == num) {
        continue;
      }
      exclude(grid, i, j, k, targets);
    }
    
    for (int k = 1; k <= 9; k++) {
      if (k == j) {
        continue;
      }
      boolean result = remove(grid, i, k, num, targets);
      if (!result) {
        return false;
      }
    }
    for (int k = 1; k <= 9; k++) {
      if (k == i) {
        continue;
      }
      boolean result = remove(grid, k, j, num, targets);
      if (!result) {
        return false;
      }
    }
    
    for (int k = 1; k <= 3; k++) {
      for (int l = 1; l <= 3; l++) {
        int i3 = (i - 1) / 3 * 3 + k;
        int j3 = (j - 1) / 3 * 3 + l;
        if (i3 == i && j3 == j) {
          continue;
        }
        boolean result = remove(grid, i3, j3, num, targets);
        if (!result) {
          return false;
        }
      }
    }
    
    return true;
  }
  
  private static boolean remove(List<List<List<Integer>>> grid, int i, int j, int num, List<List<List<List<Integer>>>> targets) {
    exclude(grid, i, j, num, targets);
    
    List<Integer> possibilities = grid.get(i - 1).get(j - 1);
    if (possibilities.size() <= 1) {
      return possibilities.get(0) != num;
    }
    possibilities.remove((Integer) num);
    if (possibilities.size() == 1) {
      boolean result = add(grid, i, j, possibilities.get(0), targets);
      return result;
    }
    
    return true;
  }
  
  /** removes from targets */
  public static void exclude(List<List<List<Integer>>> grid, int i, int j, int num, List<List<List<List<Integer>>>> targets) {
    // XXX convert fractal pairs to rect pairs for checking against grid (i j) to (x y)
    
    List<Integer> target0 = targets.get(0).get(i - 1).get(num - 1);
    target0.remove((Integer) j);
    if (target0.size() == 1 && grid.get(i - 1).get(j - 1).size() != 1) {
      System.out.println(num + " is prolly at (fp)" + i + " " + target0.get(0) + " becuase target0 has 1 val");
      // add(grid, i, j, target0.get(0), targets);
    }
    
    List<Integer> target1 = targets.get(1).get(j - 1).get(num - 1);
    target1.remove((Integer) i);
    if (target1.size() == 1 && grid.get(i - 1).get(j - 1).size() != 1) {
      System.out.println(num + " is prolly at (fp)" + j + " " + target1.get(0) + " becuase target1 has 1 val");
      // add(grid, i, j, target1.get(0), targets);
    }
    
    List<Integer> target2 = targets.get(2).get((i - 1) / 3 * 3 + (j - 1) / 3).get(num - 1);
    target2.remove((Integer) ((i - 1) % 3 * 3 + (j - 1) % 3 + 1));
    if (target2.size() == 1 && grid.get(i - 1).get(j - 1).size() != 1) {
      System.out.println(num + " is prolly at (fp)" + ((i - 1) / 3 * 3 + (j - 1) / 3 + 1) + " " + target2.get(0) + " becuase target2 has 1 val");
      // add(grid, i, j, target2.get(0), targets);
    }
    
  }
  
  private static void split(List<List<List<List<Integer>>>> solutions, List<List<List<Integer>>> grid, List<List<List<List<Integer>>>> targets) {
    
    int unsureI = -1;
    int unsureJ = -1;
    
    // System.out.println("\n sols:\n" + solutions.size());
    // System.out.println("\n checking:\n" + grid);
    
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
      
      System.out.println("\n\nSOLUTION " + solutions.size() + ":");
      for (List<List<Integer>> row : grid) {
        for (List<Integer> cell : row) {
          System.out.printf("%-2s", cell.get(0));
        }
        System.out.println();
      }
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
      
      
      // System.out.println("\n" + unsureI + ", " + unsureJ + ": " + unsure + "  -> " + unsure.get(i));
      boolean result = add(copy, unsureI, unsureJ, unsure.get(i), null);
      
      // System.out.println("(" + i +  ")");
      // for (List<List<Integer>> row : copy) {
      //   for (List<Integer> cell : row) {
      //     System.out.printf("%-28s", cell);
      //   }
      //   System.out.println();
      // }
      // System.out.println();
      
      if (!result) {
        // System.err.println("warning, something bad");
        continue;
      }
      split(solutions, copy, null);
    }
  }
}
