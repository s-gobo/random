package flip;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class Flipper {
  public static void main(String[] args) {
    List<Fliterator[]> sols = flip(12);
    
    for (int i = 0; i < sols.size(); i++) {
      System.out.println("SOLUTION " + (i + 1) + "/" + sols.size());
      
      List<String> out = new ArrayList<>();
      sols.get(i)[0].print(out);
      
      int shift = out.get(out.size() - 1).lastIndexOf('.');
      
      List<String> out2 = new ArrayList<>();
      sols.get(i)[1].print(out2);
      
      shift -= out2.get(0).lastIndexOf(".");
      for (int j = 0; j < out2.size(); j++) {
        out2.set(j, shift < 0 ?
          out2.get(j).substring(-shift) + ",".repeat(-shift) :
          ".".repeat(shift) + out2.get(j).substring(0, out2.get(j).length() - shift)
        );
      }
      
      out2.remove(0);
      out.addAll(out2);
      
      // shift = 0;
      // for (String ln : out) {
      //   if (ln.lastIndexOf('.') > shift) {
      //     shift = ln.lastIndexOf('.');
      //   }
      // }
      // shift++;
      
      // for (int j = 0; j < out.size(); j++) {
      //   out.set(j, out.get(j).substring(shift, out.get(j).indexOf(',')));
      // }
      
      out.forEach(n -> System.out.println(n));
    }
  }
  
  public static List<Fliterator[]> flip(int x) {
    Set<Fliterator> seen = new HashSet<>();
    seen.add(Fliterator.start(x));
    LinkedList<Fliterator> boards = new LinkedList<>(seen);
    int halfX = x / 2;
    
    for (int i = 0; i < halfX; i += 1) {
      int printProgress = 0;
      System.out.print(i + 1 + "\t");
      
      int size = boards.size();
      for (int j = 0; j < size; j++) {
        for (Fliterator n : boards.pop().birth()) {
          if (!seen.contains(n)) {
            boards.add(n);
          }
        }
        
        while (printProgress + 1 < j * 10. / size) {
          System.out.print(".");
          printProgress++;
        }
      }
      
      System.out.println(".".repeat(10 - (int) printProgress));
      seen.addAll(boards);
    }
    
    Map<Fliterator, List<Fliterator>> meetup = new HashMap<>();
    for (Fliterator board : boards) {
      if (!meetup.containsKey(board)) {
        meetup.put(board, new ArrayList<>());
      }
      meetup.get(board).add(board);
    }
    
    // from parent
    
    seen = new HashSet<>();
    seen.add(Fliterator.end(x));
    boards = new LinkedList<>(seen);
    if (x % 2 != 0) {
      halfX++;
    }
    
    ArrayList<Fliterator[]> sols = new ArrayList<>();
    
    for (int i = 0; i < halfX; i += 1) {
      int printProgress = 0;
      System.out.print(i + 1 + "\t");
      
      int size = boards.size();
      for (int j = 0; j < size; j++) {
        for (Fliterator n : boards.pop().birth()) {
          if (!seen.contains(n)) {
            if (i == halfX - 1) {
              if (meetup.containsKey(n)) {
                for (Fliterator m : meetup.get(n)) {
                  sols.add(new Fliterator[]{m, n});
                }
              }
              continue;
            }
            boards.add(n);
          }
        }
        
        while (printProgress + 1 < j * 10. / size) {
          System.out.print(".");
          printProgress++;
        }
      }
      
      System.out.println(".".repeat(10 - (int) printProgress));
      seen.addAll(boards);
    }
    
    return sols;
  }
  
  private static class Fliterator {
    private Fliterator from;
    private boolean isReverse;
    
    private boolean[] board;
    private int start;
    private int end;
    private int gap;
    
    public static Fliterator start(int x) {
      Fliterator init = new Fliterator();
      
      init.board = new boolean[x * 6];
      init.start = 2 * x;
      init.end = 4 * x;
      for (int i = init.start; i < init.end; i += 2) {
        init.board[i] = true;
      }
      init.gap = -1;
      
      init.isReverse = false;
      
      return init;
    }
    
    public static Fliterator end(int x) {
      Fliterator init = new Fliterator();
      
      init.board = new boolean[x * 6];
      init.start = 2 * x;
      init.end = 4 * x;
      for (int i = init.start + x; i < init.end; i++) {
        init.board[i] = true;
      }
      init.gap = -1;
      
      init.isReverse = true;
      
      return init;
    }
    
    private Fliterator() {}
    
    private Fliterator(Fliterator from, boolean[] board, int start, int end, int gap, boolean isReverse) {
      this.from = from;
      this.board = board;
      this.start = start;
      this.end = end;
      this.gap = gap;
      this.isReverse = isReverse;
    }
    
    @Override
    public String toString() {
      String re = "";
      for (int i = 0; i < board.length; i++) {
        re += (
          i < start ? "." :
          i >= end ? "," :
          gap >= 0 && (i == gap || i == gap + 1) ? " " :
          board[i] == true ? "X" : "O"
        );
      }
      return re;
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
          if (board[gap - 1] == tar1 == isReverse && board[gap + 2] == tar2 == isReverse) {
            continue;
          }
          
          boolean[] newBoard = board.clone();
          newBoard[gap] = tar1;
          newBoard[gap + 1] = tar2;
          
          if (i == start) {
            children.add(new Fliterator(this, newBoard, start + 2, end, -1, isReverse));
          } else if (i == end - 2) {
            children.add(new Fliterator(this, newBoard, start, end - 2, -1, isReverse));
          } else {
            children.add(new Fliterator(this, newBoard, start, end, i, isReverse));
          }
        } else {
          boolean tar1 = board[i];
          boolean tar2 = board[i + 1];
          
          if (i != start && board[start] != tar2 == isReverse) {
            boolean[] newBoard = board.clone();
            newBoard[start - 2] = tar1;
            newBoard[start - 1] = tar2;
            
            if (i == end - 2) {
              children.add(new Fliterator(this, newBoard, start - 2, end - 2, -1, isReverse));
            } else {
              children.add(new Fliterator(this, newBoard, start - 2, end, i, isReverse));
            }
          }
          
          if (i != end - 2 && board[end - 1] != tar1 == isReverse) {
            boolean[] newBoard = board.clone();
            newBoard[end] = tar1;
            newBoard[end + 1] = tar2;
            
            if (i == start) {
              children.add(new Fliterator(this, newBoard, start + 2, end + 2, -1, isReverse));
            } else {
              children.add(new Fliterator(this, newBoard, start, end + 2, i, isReverse));
            }
          }
        }
      }
      
      return children;
    }
    
    @Override
    public boolean equals(Object other) {
      Fliterator that = (Fliterator) other;
      if (this.gap == -1) {
        if (that.gap != -1) {
          return false;
        }
      } else {
        if (this.gap - this.start != that.gap - that.start) {
          return false;
        }
      }
      
      for (int i = 0; i < this.end - this.start; i++) {
        if (this.board[this.start + i] != that.board[that.start + i] &&
            gap - start != i && gap - start != i - 1) {
          return false;
        }
      }
      
      return true;
    }
    
    @Override
    public int hashCode() {
      int children = 1;
      int gapOffset = (gap == -1) ? -1 : gap - start;

      for (int i = 0; i < end - start; i++) {
        if (gapOffset != i && gapOffset != i - 1) {
          children = 2 * children + (board[start + i] ? 1 : 0);
        }
      }
      children = 31 * children + gapOffset;

      return children;
    }

    
    public void print() {
      if (from != null && !isReverse) {
        from.print();
      }
      
      System.out.println(this);
      
      if (from != null && isReverse) {
        from.print();
      }
    }
    
    public void print(List<String> out) {
      if (from != null && !isReverse) {
        from.print(out);
      }
      
      out.add(toString());
      
      if (from != null && isReverse) {
        from.print(out);
      }
    }
  }
}