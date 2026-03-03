package flowFree;
import java.util.*;

public class Board {
  public static record Point(int x, int y) {
    public Point towards(Direction d) {
      return new Point(x + d.x, y + d.y);
    }
    
    @Override
    public boolean equals(Object o) {
      var that = (Point) o;
      return this.x == that.x && this.y == that.y;
    }
    
    @Override
    public final String toString() {
      return "(%d, %d)".formatted(x, y);
    }
  }
  public static enum Direction {
    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1),
    ;
    
    final int x, y;
    private Direction(int i, int j) {
      x = i;
      y = j;
    }
    
    public Direction clockwise() {
      switch (this) {
        case UP: return RIGHT;
        case RIGHT: return DOWN;
        case DOWN: return LEFT;
        case LEFT: return UP;
        default: return null;
      }
    }
    public Direction counterclockwise() {
      switch (this) {
        case UP: return LEFT;
        case LEFT: return DOWN;
        case DOWN: return RIGHT;
        case RIGHT: return UP;
        default: return null;
      }
    }
  }
  
  public class End {
    Point p;
    List<Direction> liberties;
    Direction wallDir;
    final int color;
    
    public End(int x, int y, int color) {
      p = new Point(x, y);
      liberties = new ArrayList<>(4);
      this.color = color;
    }
    public End(Point p, int color) {
      this.p = p;
      liberties = new ArrayList<>(4);
      this.color = color;
    }
    
    public void move(Point p2) {
      map.set(p2, map.at(p));
      p = p2;
    }
    public void move(Direction dir) {
      move(p.towards(dir));
    }
    
    public int taxicab(End that) {
      return Math.abs(this.p.x - that.p.x) + Math.abs(this.p.y - that.p.y);
    }
    
    @Override
    public String toString() {
      return p.toString();
    }
  }
  public static record Grid(int[][] g) {
    public int at(Point p) {
      return at(p.x, p.y);
    }
    public int at(int x, int y) {
      return g[x][y];
    }
    public void set(Point p, int e) {
      g[p.x][p.y] = e;
    }
    public int length() {
      return g.length;
    }
    public int width() {
      return g[0].length;
    }
  }
  
  Grid map;
  Map<Integer, List<End>> ends;
  Set<Integer> solved;
  
  public Board(int[][] m) {
    map = new Grid(m);
    findEndPoints();
    solved = new HashSet<>();
    
    // print();
    // System.out.println(ends);
  }
  
  private void findEndPoints() {
    ends = new HashMap<>();
    
    for (int i = 0; i < map.length(); i++) {
      for (int j = 0; j < map.width(); j++) {
        var e = map.at(i, j);
        if (e == 0) {
          continue;
        }
        if (!ends.containsKey(e)) {
          ends.put(e, new ArrayList<>(2));
        }
        ends.get(e).add(new End(i, j, e));
      }
    }
  }
  
  public boolean isWall(Point p) {
    if (isInBounds(p)) {
      return true;
    }
    // for (var colorEnds : ends.values()) {
    //   for (var end : colorEnds) {
    //     if (end.p.equals(p)) {
    //       return false;
    //     }
    //   }
    // }
    // return !isOpen(p);
    
    if (map.at(p) == 0) {
      return false;
    };
    return solved.contains(map.at(p));
  }
  
  public boolean isOpen(Point p) {
    if (isInBounds(p)) {
      return false;
    }
    return map.at(p) == 0;
  }
  
  public boolean isInBounds(Point p) {
    return p.x() < 0 || p.x() >= map.length() || p.y() < 0 || p.y() >= map.width();
  }
  
  public void print() {
    for (var r : map.g()) {
      for (var e : r) {
        if (e == 0) {
          System.out.print(". ");
          continue;
        }
        System.out.print(e + " ");
      }
      System.out.println();
    }
  }
  
  @Override
  protected Board clone() {
    return new Board(this);
  }
  
  private Board(Board b) {
    var g = new int[b.map.length()][0];
    for (int i = 0; i < b.map.length(); i++) {
      g[i] = b.map.g[i].clone();
    }
    map = new Grid(g);
    
    ends = new HashMap<Integer, List<End>>();
    for (var color : b.ends.entrySet()) {
      var colorEnds = new ArrayList<End>(2);
      for (var end : color.getValue()) {
        colorEnds.add(new End(end.p, color.getKey()));
      }
      ends.put(color.getKey(), colorEnds);
    }
    
    solved = new HashSet<>(b.solved);
  }
  
  @Override
  public String toString() {
    print();
    return super.toString() + " grid: " + map + " " + map.g[0] +
    " ends: " + ends + ends.get(2).get(0).liberties + " " + solved;
  }
}