package flip;

import java.util.List;
import java.util.ArrayList;

public class Flipper {
  public static void main(String[] args) {
    List<Fliterator> sols = flip(7);
    
    for (int i = 0; i < sols.size(); i++) {
      System.out.println("SOLUTION " + (i + 1) + "/" + sols.size());
      
      sols.get(i).print();
    }
  }
  
  public static List<Fliterator> flip(int x) {    
    List<Fliterator> boards = new Fliterator(x).birth();
    for (int i = 0; i < x - 1; i++) {
      // boards.forEach(n -> n.debug());
      System.out.println();
      
      int size = boards.size();
      for (int j = 0; j < size; j++) {
        boards.addAll(boards.remove(0).birth());
      }
    }
    boards.removeIf(n -> !n.solution());
    
    return boards;
  }
  
  private static class Fliterator {
    private Fliterator parent;
    
    private boolean[] board;
    private int start;
    private int end;
    private int gap;
    
    public Fliterator(int x) {
      board = new boolean[x * 6];
      start = 2 * x;
      end = 4 * x;
      for (int i = start; i < end; i += 2) {
        board[i] = true;
      }
      gap = -1;
      
      // debug();
    }
    
    private Fliterator(Fliterator parent, boolean[] board, int start, int end, int gap) {
      this.parent = parent;
      this.board = board;
      this.start = start;
      this.end = end;
      this.gap = gap;
      
      // debug();
    }
    
    public void debug() {
      for (int i = 0; i < board.length; i++) {
        System.out.print(
          i < start ? "." :
          i >= end ? "," :
          gap >= 0 && (i == gap || i == gap + 1) ? " " :
          board[i] == true ? "X" : "O"
        );
      }
      System.out.println();
    }
    
    private char dotAt(int x) {
      return i < start ? '.' :
        i >= end ? ',' :
        gap >= 0 && (i == gap || i == gap + 1) ? " " :
        board[i] == true ? 'X' : 'O';
    }
    
    public List<Fliterator> birth() {
      List<Fliterator> children = new ArrayList<>();
      
      for (int i = start; i < end - 1; i++) {
        if (gap >= 0) {
          if (i == gap || i == gap + 1 || i == gap - 1) {
            continue;
          }
          
          boolean tar1 = board[i];
          boolean tar2 = board[i + 1];
          if (board[gap - 1] != tar1 && board[gap + 2] != tar2) {
            continue;
          }
          
          boolean[] newBoard = board.clone();
          newBoard[gap] = tar1;
          newBoard[gap + 1] = tar2;
          
          if (i == start) {
            children.add(new Fliterator(this, newBoard, start + 2, end, -1));
          } else if (i == end - 2) {
            children.add(new Fliterator(this, newBoard, start, end - 2, -1));
          } else {
            children.add(new Fliterator(this, newBoard, start, end, i));
          }
        } else {
          boolean tar1 = board[i];
          boolean tar2 = board[i + 1];
          
          if (i != start && board[start] == tar2) {
            boolean[] newBoard = board.clone();
            newBoard[start - 2] = tar1;
            newBoard[start - 1] = tar2;
            
            if (i == end - 2) {
              children.add(new Fliterator(this, newBoard, start - 2, end - 2, -1));
            } else {
              children.add(new Fliterator(this, newBoard, start - 2, end, i));
            }
          }
          
          if (i != end - 2 && board[end - 1] == tar1) {
            boolean[] newBoard = board.clone();
            newBoard[end] = tar1;
            newBoard[end + 1] = tar2;
            
            if (i == start) {
              children.add(new Fliterator(this, newBoard, start + 2, end + 2, -1));
            } else {
              children.add(new Fliterator(this, newBoard, start, end + 2, i));
            }
          }
        }
      }
      
      return children;
    }
    
    public boolean solution() {
      if (gap != -1) {
        return false;
      }
      for (int i = start; i < (start + end) / 2; i++) {
        if (board[i]) {
          return false;
        }
      }
      return true;
    }
    
    public void print() {
      if (parent != null) {
        parent.print();
      }
      debug();
    }
  }
}