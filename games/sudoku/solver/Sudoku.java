import java.util.*;

/*
 * Solves a sudoku using 3 strategies:
 * 1) what numbers can be in a cell stored in "grid"
 * 2) what cells can have a number stored in "targets"
 * 3) guess and check DFS run by "split"
 */

public class Sudoku {
  public static void main(String[] args) {
    // String test = "7\n\n\n\n5\n8\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n9\n7\n8\n\n3\n2\n5\n\n\n\n\n2\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n8\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n7\n8\n\n3\n\n\n";
    // String test = "7\n\n\n\n5\n\n\n\n2\n6\n\n5\n\n\n2\n\n\n9\n2\n\n9\n\n7\n\n\n3\n8\n\n\n7\n8\n\n3\n\n5\n\n\n\n\n\n\n\n\n1\n3\n3\n4\n\n1\n9\n\n6\n\n\n\n\n3\n\n\n\n\n9\n\n8\n\n\n\n3\n\n7\n\n\n\n2\n6\n\n\n\n\n\n\n";
    // String test = "\n\n\n\n6\n\n\n9\n7\n\n3\n\n\n\n\n\n\n\n4\n\n9\n3\n\n\n\n\n1\n\n\n8\n7\n\n\n\n\n9\n\n\n6\n8\n\n1\n7\n\n\n3\n\n\n\n\n9\n5\n\n\n8\n\n\n\n\n2\n9\n\n3\n\n\n\n\n\n\n\n2\n\n1\n4\n\n\n3\n\n\n\n\n";
    // String test = "3\n\n\n\n4\n\n\n7\n\n\n\n6\n\n2\n\n\n\n\n5\n\n\n7\n\n6\n\n\n9\n\n\n5\n3\n\n1\n\n2\n\n\n\n\n\n6\n\n\n\n\n9\n\n\n\n\n\n8\n\n\n\n3\n\n\n\n\n\n\n2\n\n\n\n4\n\n\n\n\n\n\n\n1\n5\n\n7\n\n3\n\n";
    String test = "7\n\n\n\n5\n\n\n\n\n6\n\n5\n\n\n2\n\n\n9\n\n\n9\n\n7\n\n\n3\n8\n\n9\n7\n8\n\n3\n\n5\n\n\n\n\n\n\n\n\n\n3\n3\n4\n\n1\n9\n\n6\n\n\n\n\n\n\n\n\n\n9\n\n8\n\n\n\n\n\n\n\n\n\n2\n6\n7\n8\n\n\n\n\n";
    
    Board board = input(new Scanner(System.in));
    
    // board.debugPrintGrid();
    
    long timeSt = System.nanoTime();
    
    List<Board> solutions = new ArrayList<>();
    
    split(solutions, board);
    
    
    System.out.println();
    long timeEnd = System.nanoTime();
    System.out.println(solutions.size() + " solution(s) found in " + (timeEnd - timeSt) / 1_000_000.0 + " ms");
  }
  
  protected static Board input(Scanner input) {
    Board board = new Board();
    
    input: try (Scanner in = input) {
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
            
            boolean result = board.add(i, j, num);
            
            if (!result) {
              System.out.println("ERROR");
            }
            
            break;
          } while (true);
          
          if (board.unsureJ >= 9) {
            System.out.println("Wow! The solution was found before you finished inputting!");
            break input;
          }
        }
      }
    }
    
    return board;
  }
  
  protected static void split(List<Board> solutions, Board target) {
    
    // System.out.println("\n sols:\n" + solutions.size());
    // System.out.println("\n checking:\n" + target);
    
    if (target.unsureJ >= 9) {
      solutions.add(target);
      
      System.out.println("\n\nSOLUTION " + solutions.size() + ":");
      target.print();
      return;
    }
    
    List<Integer> unsure = target.grid.get(target.unsureI).get(target.unsureJ);
    
    for (int i = 0; i < unsure.size(); i++) {
      
      Board child = new Board(target);
      
      // System.out.println("\n" + unsureI + ", " + unsureJ + ": " + unsure + "  -> " + unsure.get(i));
      boolean result = child.add(target.unsureI + 1, target.unsureJ + 1, unsure.get(i));
      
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
      split(solutions, child);
    }
  }
  
  public static class Board {
    List<List<List<Integer>>> grid;
    /*
     * grid: numbers that a place could be
     * row index
     * col index
     * possible numbers
     */
    int unsureI;
    int unsureJ;
    
    List<List<List<List<Integer>>>> targets;
    /* 
     * targets: places where a number could be
     * 0 = rows 1 = cols 2 = squares
     * row index
     * number searching for
     * possible col indicies
     */
    
    public Board() {
      grid = new ArrayList<>(9);
      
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
      
      targets = new ArrayList<>(3);
      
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
      
      unsureI = 0;
      unsureJ = 0;
    }
    
    public Board(Board parent) {
      grid = new ArrayList<>(9);
      
      for (int i = 0; i < 9; i++) {
        grid.add(new ArrayList<>(9));
        for (int j = 0; j < 9; j++) {
          grid.get(i).add(new ArrayList<>(parent.grid.get(i).get(j)));
        }
      }
      
      targets = new ArrayList<>(3);
      
      for (int i = 0; i < 3; i++) {
        targets.add(new ArrayList<>(9));
        for (int j = 0; j < 9; j++) {
          targets.get(i).add(new ArrayList<>(9));
          for (int k = 0; k < 9; k++) {
            targets.get(i).get(j).add(new ArrayList<>(parent.targets.get(i).get(j).get(k)));
          }
        }
      }
      
      unsureI = parent.unsureI;
      unsureJ = parent.unsureJ;
    }
    
    protected void debugPrintGrid(int spacing) {
      System.out.println();
      for (List<List<Integer>> row : grid) {
        for (List<Integer> cell : row) {
          System.out.printf("%-" + spacing + "s", cell);
        }
        System.out.println();
      }
    }
    
    protected void debugPrintGrid() {
      debugPrintGrid(28);
    }
    
    protected void print() {
      System.out.println();
      for (List<List<Integer>> row : grid) {
        for (List<Integer> cell : row) {
          System.out.printf("%-2s", cell.size() == 1 ? cell.get(0) : "?");
        }
        System.out.println();
      }
    }
    
    protected void debugPrintTargets() {
      System.out.println();
      for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 9; j++) {
          for (int k = 0; k < 9; k++) {
            System.out.print(
              (i == 0 ? "r" : i == 1 ? "c" : "b") + (j + 1) + ":" +
              (k + 1) + "@"
            );
            System.out.printf("%-20s", targets.get(i).get(j).get(k));
          }
          System.out.println();
        }
      }
    }
    
    protected boolean add(int i, int j, int num) {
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
        boolean result = exclude(i, j, k);
        if (!result) {
          return false;
        }
      }
      
      for (int k = 1; k <= 9; k++) {
        if (k == j) {
          continue;
        }
        boolean result = remove(i, k, num);
        if (!result) {
          return false;
        }
      }
      for (int k = 1; k <= 9; k++) {
        if (k == i) {
          continue;
        }
        boolean result = remove(k, j, num);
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
          boolean result = remove(i3, j3, num);
          if (!result) {
            return false;
          }
        }
      }
      
      while (unsureJ < 9 && grid.get(unsureI).get(unsureJ).size() == 1) {
        unsureI++;
        if (unsureI >= 9) {
          unsureI = 0;
          unsureJ++;
          if (unsureJ >= 9) {
            return true;
          }
        }
      }
      
      return true;
    }
    
    protected boolean remove(int i, int j, int num) {
      List<Integer> possibilities = grid.get(i - 1).get(j - 1);
      if (possibilities.size() <= 1) {
        return possibilities.get(0) != num;
      }
      possibilities.remove((Integer) num);
      boolean result = exclude(i, j, num);
      if (!result) {
        return false;
      }
      if (possibilities.size() == 1) {
        result = add(i, j, possibilities.get(0));
        return result;
      }
      
      return true;
    }
    
    /** removes from targets */
    protected boolean exclude(int i, int j, int num) {
      
      List<Integer> target0 = targets.get(0).get(i - 1).get(num - 1);
      target0.remove((Integer) j);
      if (target0.size() == 1 && grid.get(i - 1).get(target0.get(0) - 1).size() != 1) {
        // System.out.println(num + " is prolly at " + i + " " + target0.get(0) + " becuase row");
        
        boolean result = add(i, target0.get(0), num);
        if (!result) {
          return false;
        }
      }
      
      List<Integer> target1 = targets.get(1).get(j - 1).get(num - 1);
      target1.remove((Integer) i);
      if (target1.size() == 1 && grid.get(target1.get(0) - 1).get(j - 1).size() != 1) {
        // System.out.println(num + " is prolly at " + target1.get(0) + " " + j + " becuase col");
        
        boolean result = add(target1.get(0), j, num);
        if (!result) {
          return false;
        }
      }
      
      List<Integer> target2 = targets.get(2).get((i - 1) / 3 * 3 + (j - 1) / 3).get(num - 1);
      target2.remove((Integer) ((i - 1) % 3 * 3 + (j - 1) % 3 + 1));
      if (target2.size() == 1 && grid.get((i - 1) / 3 * 3 + (target2.get(0) - 1) / 3).get((j - 1) / 3 * 3 + (target2.get(0) - 1) % 3).size() != 1) {
        // System.out.println(num + " is prolly at " + ((i - 1) / 3 * 3 + (target2.get(0) - 1) / 3 + 1) +
        //   " " + ((j - 1) / 3 * 3 + (target2.get(0) - 1) % 3 + 1) + " becuase box");
        
        boolean result = add((i - 1) / 3 * 3 + (target2.get(0) - 1) / 3 + 1, (j - 1) / 3 * 3 + (target2.get(0) - 1) % 3 + 1, num);
        if (!result) {
          return false;
        }
      }
      
      return true;
    }
  }
}
