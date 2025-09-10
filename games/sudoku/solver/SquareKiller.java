import java.util.*;

public class SquareKiller extends Sudoku {
  public static void main(String[] args) {
    // String test = "\n".repeat(81);
    // Board board = input(new Scanner(test));
    
    Board board = new Board();
    board.debugPrintGrid();
    
    long timeSt = System.nanoTime();
    
    List<Board> solutions = new ArrayList<>();
    
    split(solutions, board);
    
    
    System.out.println();
    long timeEnd = System.nanoTime();
    System.out.println(solutions.size() + " solution(s) found in " + (timeEnd - timeSt) / 1_000_000.0 + " ms");
  }
  
  static int counter = 0;
  
  protected static Board input(Scanner input) {
    Sudoku.Board board = Sudoku.input(input);
    
    return new Board(board);
  }
  
  protected static void split(List<Board> solutions, Board target) {
    counter++;
    if (counter % 100000 == 0) {
      target.print();
      System.out.println(counter + "th iteration");
    }
    
    if (solutions.size() > 0) {
      return;
    }
    
    if (target.unsureJ >= 9) {
      solutions.add(target);
      
      System.out.println("\n\nSOLUTION " + solutions.size() + ":");
      target.print();
      return;
    }
    
    int minSize = 100;
    int min9IJ = 0;
    for (int i = 0; i < 81; i++) {
      if (target.grid.get(i / 9).get(i % 9).size() == 1) {
        continue;
      }
      if (!Board.cageMap.containsKey(i)) {
        if (minSize == 100) {
          minSize = 99;
          min9IJ = i;
        }
        continue;
      }
      int cage = Board.cageMap.get(i);
      int size = Board.cageSizes.get(cage) - target.cageNums.get(cage).size();
      if (size == 0) {
        continue;
      }
      if (size < minSize) {
        minSize = size;
        min9IJ = i;
      }
    }
    int unsureI = min9IJ / 9;
    int unsureJ = min9IJ % 9;
    List<Integer> unsure = target.grid.get(unsureI).get(unsureJ);
    
    for (int i = 0; i < unsure.size(); i++) {
      
      Board child = new Board(target);
      
      boolean result = child.add(unsureI + 1, unsureJ + 1, unsure.get(i));
      
      if (!result) {
        continue;
      }
      
      split(solutions, child);
    }
  }
  
  public static class Board extends Sudoku.Board {
    
    static Map<Integer, Integer> cageMap = new HashMap<>();
    static List<Integer> cageSizes = new ArrayList<>(24);
    static {
      int[][][] cages = {
        {{0, 0}, {0, 1}},
        {{0, 2}, {0, 3}},
        {{0, 4}, {1, 3}, {1, 4}},
        {{0, 5}, {0, 6}, {1, 5}},
        {{0, 7}, {1, 6}, {1, 7}, {2, 6}},
        {{0, 8}, {1, 8}, {2, 8}},
        {{1, 0}, {2, 0}, {3, 0}},
        {{1, 1}, {1, 2}, {2, 1}, {2, 2}, {3, 1}},
        {{2, 3}, {2, 4}, {2, 5}},
        {{2, 7}, {3, 6}, {3, 7}},
        {{3, 8}, {4, 7}, {4, 8}},
        {{4, 0}, {4, 1}, {4, 2}, {5, 0}},
        {{4, 6}, {5, 6}, {5, 7}},
        {{5, 8}, {6, 8}},
        {{6, 0}, {7, 0}},
        {{6, 1}, {6, 2}},
        {{6, 3}, {6, 4}, {7, 3}, {7, 4}},
        {{6, 5}, {7, 5}, {8, 5}},
        {{6, 6}, {6, 7}},
        {{7, 1}, {7, 2}},
        {{7, 6}, {7, 7}, {7, 8}},
        {{8, 0}, {8, 1}, {8, 2}},
        {{8, 3}, {8, 4}},
        {{8, 6}, {8, 7}, {8, 8}},
      };
      
      for (int i = 0; i < 24; i++) {
        cageSizes.add(cages[i].length);
        for (int[] cage : cages[i]) {
          cageMap.put(cage[0] * 9 + cage[1], i);
        }
      }
    }
    
    List<List<Integer>> cageNums;
    List<Integer> cageSums;
    
    public Board(Sudoku.Board parent) {
      super(parent);
      cageNums = new ArrayList<>(24);
      cageSums = new ArrayList<>(24);
      for (int i = 0; i < 24; i++) {
        cageNums.add(new ArrayList<>(cageSizes.get(i)));
        cageSums.add(0);
      }
    }
    
    public Board(Board parent) {
      super(parent);
      
      cageNums = new ArrayList<>(24);
      cageSums = new ArrayList<>(new ArrayList<>(parent.cageSums));
      for (int i = 0; i < 24; i++) {
        cageNums.add(new ArrayList<>(parent.cageNums.get(i)));
      }
    }
    
    public Board() {
      super();
      
      cageNums = new ArrayList<>(24);
      cageSums = new ArrayList<>(24);
      for (int i = 0; i < 24; i++) {
        cageNums.add(new ArrayList<>(cageSizes.get(i)));
        cageSums.add(0);
      }
    }
    
    public static void cageColor(int i, int j) {
      if (!cageMap.containsKey(i * 9 + j)) {
        return;
      }
      if (cageMap.get(i * 9 + j) == 21) {
        System.out.print("\u001B[48;5;13m");
        return;
      }
      System.out.print("\u001B[48;5;" + (1 + cageMap.get(i * 9 + j) % 15) + "m");
      
    }
    
    @Override
    protected void debugPrintGrid(int spacing) {
      System.out.println();
      for (int i = 0; i < grid.size(); i++) {
        for (int j = 0; j < grid.get(0).size(); j++) {
          cageColor(i, j);
          System.out.printf("%-" + spacing + "s", grid.get(i).get(j));
        }
        System.out.print("\u001B[0m");
        System.out.println();
      }
    }
    
    protected void debugPrintCage() {
      System.out.println();
      for (int i = 0; i < grid.size(); i++) {
        for (int j = 0; j < grid.get(0).size(); j++) {
          cageColor(i, j);
          if (grid.get(i).get(j).size() == 1) {
            System.out.printf("%-2s", grid.get(i).get(j).get(0));
          } else {
            System.out.printf("%-2s", "?");
          }
        }
        
        System.out.print("\u001B[0m");
        System.out.print("    ");
        
        for (int j = 0; j < grid.get(0).size(); j++) {
          cageColor(i, j);
          System.out.printf("%-2s", cageMap.containsKey(i * 9 + j) ? cageSums.get(cageMap.get(i * 9 + j)) : "");
        }
        System.out.print("\u001B[0m");
        System.out.println();
      }
    }
    
    @Override
    protected void print() {
      System.out.println();
      for (int i = 0; i < grid.size(); i++) {
        for (int j = 0; j < grid.get(0).size(); j++) {
          cageColor(i, j);
          if (grid.get(i).get(j).size() == 1) {
            System.out.printf("%-2s", grid.get(i).get(j).get(0));
          } else {
            System.out.printf("%-2s", "?");
          }
          System.out.print("\u001B[0m");
        }
        System.out.println();
      }
    }
    
    @Override
    protected boolean add(int i, int j, int num) {
      if (!cageMap.containsKey((i - 1) * 9 + (j - 1))) {
        return true;
      }
      
      int cage = cageMap.get((i - 1) * 9 + (j - 1));
      
      if (cageNums.get(cage).contains(num)) {
        return false;
      }
      
      cageNums.get(cage).add(num);
      cageSums.set(cage, cageSums.get(cage) + num);
      
      if (cageNums.get(cage).size() >= cageSizes.get(cage)) {
        if (Math.sqrt(cageSums.get(cage)) % 1 != 0) {
          return false;
        }
      }
      
      boolean result = super.add(i, j, num);
      if (!result) {
        return false;
      }
      
      return true;
    }
  }
}