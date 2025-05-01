package letters.flip;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    flip(3);
  }
  
  public static void flip(int dots) {
    List<String> threads = new ArrayList<>();
    threads.add("XO".repeat(dots));
    System.out.println(threads);
    
    for (int i = 0; i < dots; i++) {
      for (int j = threads.size() - 1; j >= 0; j--) {
        String board = threads.remove(j);
        for (int k = 0; k < board.length() - 2; k++) {
          for (int l = -2; l < board.length() + 1; l++) {
            // System.out.print(board + " " + k + " " + l + " result: ");
            if (k == l) {
            // System.out.println("false (eq)");
              continue;
            }
            String test = cutout(board, k, l);
            
            // System.out.println(test != null);
            if (test != null) {
              threads.add(test);
            }
          }
        }
      }
      System.out.println(threads);
    }
    
    for (int i = 0; i < threads.size(); i++) {
      String board = threads.get(i);
      int k = 0;
      while (board.charAt(k) == ' ') {
        k++;
      }
      String board2 = board.substring(k, k + dots * 2);
      if (board2.equals("O".repeat(dots) + "X".repeat(dots)) ||
          board2.equals("X".repeat(dots) + "O".repeat(dots))) {
        System.out.println(board);
      }
    }
  }
  
  public static String cutout(String board, int i, int j) {
    String cutout = board.substring(i, i + 2);
    board = board.substring(0, i) + "  " + board.substring(i + 2);
    
    if (j < 0) {
      board = " ".repeat(-j) + board;
      j = 0;
    } else if (j + 2 > board.length()) {
      board += " ".repeat(j - board.length() + 2);
    }
    
    if (!board.substring(j, j + 2).equals("  ")) {
      return null;
    }
    
    board = board.substring(0, j) + cutout + board.substring(j + 2);
    return board;
  }
}

