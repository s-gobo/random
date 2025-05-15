package flip;

import java.util.Arrays;
import java.util.*;
public class Flipper {
 public static void main(String[] args) {
   flip(3);
 }
  public static List<int[]> flip(int dots) {
   Board board = new Board(dots);
   List<int[]> trace = new ArrayList<>(3);
   /*
    * 0 = nothing
    * 1 = start
    * 2 = end
    * 3 = dot
    */
  
   int from = 1;
   int to = 1;
  
   while (true) {
     System.out.println(trace.size() + "  " + from + "" + to);
     boolean result = board.swap(from, to);
    
     if (result) {
       if (board.isClear()) {
         return trace;
       }
       trace.add(new int[]{from, to});
      
       if (trace.size() == dots) {
         from = 99;
         to = 99;
       } else {
         from = board.getStart() + 1;
         to = 1;
       }
      
     } else {
       to++;
     }
    
     if (to > 3) {
       to = 1;
       from++;
       while (from > board.getEnd()) {
         if (trace.size() == 0) {
           return null;
         }
         int[] previousSwap = trace.remove(trace.size() - 1);
         from = previousSwap[0];
         to = previousSwap[1] + 1;
         if (to > dots) {
           to = 1;
           from++;
         }
       }
     }
   }
 }
  public static void print(int[][] moves) {}
}
class Board {
 boolean[] board;
 int start;
 int end;
 int space;
  final int offset;
  /*
  * these are the indices
  * XXXXXXXXX  XXXXXXXXX
  * ^        ^          ^
  * start    space      end
  *
  * -2  -1  0   1   2  
  * 0   1   2   3   4  
  *         ^
  *         offset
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
   show();
 }
  public boolean isClear() {
   // TODO Auto-generated method stub
   return false;
 }
 public void show() {
   String re = "_".repeat(offset + start);
   for (int i = start + offset; i < end + offset; i++) {
     re += i == space || i - 1 == space ? "_" : board[i] ? "X" : "O";
   }
   re += "_".repeat(board.length - end - offset);
   System.out.println(re);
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
   return 0;
 }
  public int getEnd() {
   return 3;
 }
  public boolean swap(int i, int j) {
   swapI(i, 0);
   return true;
 }
}