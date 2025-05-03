/*
 * Moves pairs from alternating to straight pattern
 * Employs breadth first search
 */

package letters.flip;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    flip(8).printSteps();
  }
  
  public static Permutation flip(int dots) {
    List<String> blacklist = new ArrayList<>();
    blacklist.add("XO".repeat(dots));
    
    List<Permutation> threads = new ArrayList<>();
    threads.add(new Permutation(dots));
    
    System.out.println("START: " + threads.get(0));
    
    for (int i = 0; i < dots; i++) {
      System.out.println("\nITERATION " + (i + 1) + "/" + dots);
      for (int j = threads.size() - 1; j >= 0; j--) {
        Permutation board = threads.remove(j);
        for (int k = 0; k < board.length() - 1; k++) {
          for (int l = -2; l < board.length() + 1; l++) {
            if (k == l) {
              continue;
            }
            Permutation test = board.cutout(k, l);
            if (test != null && !blacklist.contains(test.getBoard())) {
              if (test.isStraight()) {
                return test;
              }
              threads.add(test);
              blacklist.add(test.getBoard());
            }
          }
        }
      }
      System.out.println(threads);
    }
    return null;
  }
}

class Permutation {
  List<String> history;
  String board;
  int dots;
  
  public Permutation(int dots) {
    this.dots = dots;
    board = "XO".repeat(dots);
    history = new ArrayList<>();
    history.add(board);
  }
  
  private Permutation(int dots, List<String> h, String b) {
    this.dots = dots;
    history = h;
    board = b;
  }
  
  public boolean isStraight() {
    String basicBoard = getBoard();
    int dots = basicBoard.length() / 2;
    return basicBoard.equals("O".repeat(dots) + "X".repeat(dots)) ||
        basicBoard.equals("X".repeat(dots) + "O".repeat(dots));
  }
  
  public String getBoard() {
    return disp(board);
  }
  
  /** Remove leading and trailing spaces */
  public static String disp(String orig) {
    int i = 0;
    while (orig.charAt(i) == ' ') {
      i++;
    }
    int j = orig.length();
    while (orig.charAt(j - 1) == ' ') {
      j--;
    }
    return orig.substring(i, j);
  }
  
  public int length() {
    return board.length();
  }
  
  public Permutation cutout(int i, int j) {
    String cutout = board.substring(i, i + 2);
    if (cutout.contains(" ")) {
      return null;
    }
    
    String newBoard = board.substring(0, i) + "  " + board.substring(i + 2);
    List<String> newHistory = new ArrayList<>(history);
    
    if (j < 0) {
      newBoard = " ".repeat(-j) + newBoard;
      for (int k = 0; k < newHistory.size(); k++) {
        newHistory.set(k, " ".repeat(-j) + newHistory.get(k));
      }
      j = 0;
    } else if (j + 2 > newBoard.length()) {
      newBoard += " ".repeat(j - newBoard.length() + 2);
    }
    
    if (!newBoard.substring(j, j + 2).equals("  ")) {
      return null;
    }
    
    // "senseless" does not combine to ministraight
    if ((j - 1 < 0 || newBoard.charAt(j - 1) != cutout.charAt(0)) &&
        (j + 2 >= newBoard.length() || newBoard.charAt(j + 2) != cutout.charAt(1))) {
      return null;
    }
    
    newBoard = newBoard.substring(0, j) + cutout + newBoard.substring(j + 2);
    
    String dispNewBoard = disp(newBoard);
    int numSps = 0;
    boolean isDotBefore = true;
    boolean isDot = dispNewBoard.charAt(0) != ' ';
    for (int k = 0; k < dispNewBoard.length() - 1; k++) {
      if (!isDot) {
        numSps++;
      }
      boolean isDotAfter = dispNewBoard.charAt(k + 1) != ' ';
      
      // "lonedot" there is a single dot by itself
      if (!isDotBefore && isDot && !isDotAfter) {
        return null;
      }
      isDotBefore = isDot;
      isDot = isDotAfter;
    }
    if (dispNewBoard.charAt(dispNewBoard.length() - 1) == ' ') {
      numSps++;
    }
    
    // "manyspace" there are more than two gaps on the board
    if (numSps > 2) {
      return null;
    }
    
    newHistory.add(newBoard);
    return new Permutation(dots, newHistory, newBoard);
  }
  
  @Override
  public String toString() {
    return getBoard();
  }
  
  public void printSteps() {
    String out = "======";
    for (String board : history) {
      out += "\n" + board;
    }
    System.out.println(out);
  }
}