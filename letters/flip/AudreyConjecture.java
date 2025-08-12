/*
 * THE AUDREY CONJECTURE
 * 
 * For odd numbers of pairs where # of pairs > 3
 * 
 * 1) move last "OX" to front
 * 2) move center pair
 *     - center is between the indicies # of pairs and # of pairs + 1
 * 3) move "OX" pair closest to center on right side
 * 4) repeat until last 2 moves:
 *     a) A = letter to the right of empty space
 *     b) if empty space is right of center
 *        move first pair w/A on right that can move on LS
 *     c) if empty space is left of center
 *        move first pair w/A on right that can move on RS
 * 
 *     - can move if both of the following:
 *         > not in first "OXXO" AND
 *         > one of the following:
 *             i.   not splitting matching pair OR
 *             ii.  splitting matching pair but the part of the pair that is not moved is on the LS if "O" or RS if "X" and creates matching pairs when moved OR
 *             iii. entire matching pair is moved and is "XX" if on left or "OO" if on right
 * 5) move first "XX"
 * 6) move last "OO"
 */

/* 
 * corrected can move condition:
 * 
 * can move if both of the following:
 *     > not in first "OXXO" AND
 *     > one of the following:
 *         i.  both of the following:
 *             - not entire matching pair is moved AND
 *             - one of the following:
 *                  a. not splitting matching pair OR
 *                  b. splitting matching pair but the part of the pair that is not moved is on the LS if "O" or RS if "X" and creates matching pairs when moved OR
 *         ii. entire matching pair is moved and is "XX" if on left or "OO" if on right
 */

public class AudreyConjecture {
  public static void main(String[] args) {
    
    int i = 31;
    System.out.println("\n" + i);
    try {
      System.out.println(testConjecture(i));
    } catch (Exception e) {
      System.err.println(e);
    }
    
    // boolean works = true;
    // int i = 3;
    // while (works) {
    //   i += 2;
    //   System.out.print(i + ": ");
    //   try {
    //     System.out.println(works = testConjecture(i));
    //   } catch (Exception e) {
    //     System.err.println(e);
    //     break;
    //   }
    //   // try {
    //   //   Thread.sleep(1000);
    //   // } catch (InterruptedException e) {}
    // }
    
    
  }
  
  public static boolean testConjecture(int numberOfPairs) throws Exception {
    String board = "  " + "XO".repeat(numberOfPairs);
    System.out.println(board);
    
    // 1
    board = move(board, board.length() - 3);
    System.out.println(board);
    
    // 2
    board = move(board, numberOfPairs - 1);
    System.out.println(board);
    
    // 3
    board = move(board, board.indexOf("OX", numberOfPairs + 1));
    System.out.println(board);
    
    // 4
    for (int i = 0; i < numberOfPairs - 5; i++) {
      
      // a
      char a = board.charAt(board.indexOf("  ") + 2);
      
      // b
      if (board.indexOf("  ") > numberOfPairs - 1) {
        int firstPair = firstCanMovePair(board, a, numberOfPairs, true);
        if (firstPair == -1) {
          throw new Exception("no first pair w/A on right that can move on LS");
        }
        board = move(board, firstPair);
      }
      
      // c
      else if (board.indexOf("  ") < numberOfPairs - 1) {
        int firstPair = firstCanMovePair(board, a, numberOfPairs, false);
        if (firstPair == -1) {
          throw new Exception("no first pair w/A on right that can move on RS");
        }
        board = move(board, firstPair);
      }
      
      else {
        throw new Exception("empty space is neither right nor left of center");
      }
      
      System.out.println(board);
    }
    
    // 5
    if (board.indexOf("XX") == -1) {
      throw new Exception("no first \"XX\"");
    }
    board = move(board, board.indexOf("XX"));
    System.out.println(board);
    
    // 6
    if (board.lastIndexOf("OO") == -1) {
      throw new Exception("no last \"OO\"");
    }
    board = move(board, board.lastIndexOf("OO"));
    System.out.println(board);
    
    return board.contains("O".repeat(numberOfPairs) + "X".repeat(numberOfPairs));
  }
  
  private static String move(String board, int i) {
    int space = board.indexOf("  ");
    if (i > space) {
      return board.substring(0, space) + board.substring(i, i + 2) + board.substring(space + 2, i) + "  " + board.substring(i + 2);
    }
    return board.substring(0, i) + "  " + board.substring(i + 2, space) + board.substring(i, i + 2) + board.substring(space + 2);
  }
  
  private static int firstCanMovePair(String board, char a, int numberOfPairs, boolean isLeft) {
    for (int i = isLeft ? 4 : numberOfPairs; i < (isLeft ? numberOfPairs - 2: board.length() - 1); i++) {
      if (board.charAt(i + 1) != a) {
        continue;
      }
      
      if (board.charAt(i) == a ? a == (isLeft ? 'X' : 'O') :
          board.charAt(i) != board.charAt(i - 1) && (board.length() < i + 2 || board.charAt(i + 2) != a) ||
          
          (board.charAt(i) != board.charAt(i - 1) || board.charAt(i) == 'O' == (i - 1 < numberOfPairs)) &&
          (board.length() >= i + 2 || board.charAt(i + 2) == a || board.charAt(i + 2) == 'O' == (i + 2 < numberOfPairs)) &&
          board.charAt(i) == board.charAt(board.indexOf("  ") - 1)
      ) {
        return i;
      }
    }
    
    return -1;
  }
}