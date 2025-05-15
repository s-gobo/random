package flip;

import java.util.Arrays;
import java.util.*;

public class Flipper {
  public static void main(String[] args) {
    flip(3);
  }
  
  public static void flip(int dots) {
    Deque<Board> stack = new ArrayDeque<>();
    
    {
      Board board = new Board(dots);
      for (int i = 1; i <= dots * 2 - 3; i += 2) {
        if (board.swap(i, 1)) {
          stack.add(board);
          board = new Board(dots);
        }
        if (board.swap(i, 3)) {
          stack.add(board);
          board = new Board(dots);
        }
      }
    }
    
    stack.forEach(e -> System.out.println(e));
    System.out.println();
    
    while (true) {
      Board board = stack.removeLast();
      Board newBoard = board.clone();
      
      for (int i = board.getStart(); i < board.getEnd() - 1; i++) {
        System.out.println(i);
        if (newBoard.swap(i, 2)) {
          
          System.out.println(newBoard);
          stack.add(newBoard);
          newBoard = board.clone();
        }
      }
      return;
    }
  }

  public static void print(int[][] moves) {
  }
}

class Board {
  private boolean[] board;
  private int start;
  private int end;
  private int space;
  private final int offset;
  
  /*
   * these are the indices
   * XXXXXXXXX XXXXXXXXX
   * ^        ^         ^
   * start    space     end
   *
   * -2  -1  0   1   2   
   * 0   1   2   3   4   
   * ^
   * offset
   */
  
  public Board(int dots) {
    board = new boolean[dots * 6];
    start = 0;
    end = dots * 2;
    
    offset = dots * 2;
    space = board.length;
    
    for (int i = start; i < end; i += 2) {
      board[i + offset] = true;
    }
  }
  
  private Board(boolean[] board, int start, int end, int space, int offset) {
    this.board = board;
    this.start = start;
    this.end = end;
    this.space = space;
    this.offset = offset;
  }

  public boolean isClear() {
    // TODO Auto-generated method stub
    return false;
  }
  
  public void show() {
    System.out.println(this);
  }
  
  @Override
  public String toString() {
    String re = "_".repeat(offset + start);
    for (int i = start + offset; i < end + offset; i++) {
      re += i == space || i - 1 == space ? "_" : board[i] ? "X" : "O";
    }
    re += "_".repeat(board.length - end - offset);
    return re;
  }
  
  // "swap internal" without checks
  private void swapI(int from, int to) {
    to += offset;
    from += offset;
    board[to] = board[from];
    board[to + 1] = board[from + 1];
    board[from] = false;
    board[to] = false;
    
    space = from;
  }
  
  public boolean getFirst() {
    return board[start];
  }
  
  public boolean getLast() {
    return board[end - 1];
  }
  
  public int getStart() {
    return start;
  }
  
  public int getEnd() {
    return end;
  }
  
  public boolean swap(int i, int j) {
    if (j == 1) {
      start -= 2;
      swapI(i, start);
    } else if (j == 2) {
      swapI(i, space);
    } else {
      swapI(i, end);
      end += 2;
    }
    return true;
  }
  
  public Board clone() {
    return new Board(board.clone(), start, end, space, offset);
  }
}