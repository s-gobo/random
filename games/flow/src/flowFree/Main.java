/*
TODO

- corners are walls too
- pseudowalls? (nonempty nonends)

 */

package flowFree;

import java.util.*;
import java.io.*;
import java.util.function.*;

public class Main {
  public static class Logger {
    public static enum Level {
      OFF(0),
      OUT(1),
      IN(2),
      ONE_IN_1000(5),
      NORMAL(100),
      SPLIT(700),
      SPLIT_FINE(701),
      WALL(800),
      OPTIONLESS(900),
      ALL(10000),
      ;
      
      int depth;
      private Level(int i) {
        depth = i;
      }
    }
    
    Level level;
    int looper;
    
    public Logger() {
      level = Level.ALL;
    }
    public Logger(Level l) {
      level = l;
    }
    
    public static List<Integer> stops = new ArrayList<>();
    
    protected void print(Object s) {
      System.out.println(s + "   hs:" + s.hashCode());
      if (stops.contains(s.hashCode())) {
        int stophere = 0;
      }
    }
    
    public void log(Level l, Object s) {
      if (willLog(l)) {
        print(s);
      }
    }
    public void log(Object s) {
      log(Level.NORMAL, s);
    }
    public void log(Level l, Supplier<Object> s) {
      if (willLog(l)) {
        print(s.get());
      }
    }
    public void log(Supplier<Object> s) {
      log(Level.NORMAL, s);
    }
    public void log(Level l) {
      log(l, "");
    }
    public void log() {
      log("");
    }
    
    public boolean willLog(Level l) {
      if (l == Level.ONE_IN_1000) {
        if (level != l) {
          return false;
        }
        if (looper > 100_000) {
          looper = 0;
        }
        return looper++ == 0;
      }
      return l.depth <= level.depth;
    }
    
    public void last() {}
  }
  public static class FileLogger extends Logger {
    static BufferedWriter file;
    public FileLogger() {
      this(Logger.Level.NORMAL);
    }
    
    public FileLogger(Logger.Level l) {
      super(l);
      try {
        file = new BufferedWriter(new FileWriter("log.txt"));
      } catch (Exception e) {
        System.out.println(e);
      }
    }
    
    @Override
    protected void print(Object s) {
      try {
        file.write(s + "\n");
      } catch (Exception e) {
        System.out.println(e);
      }
    }
    
    @Override
    public void last() {
      try {
        file.close();
      } catch (Exception e) {
        System.out.println(e);
      }
    }
  }
  
  final static Logger logger = new Logger(Logger.Level.ALL);
  
  public static void main(String[] args) {
    Board b = new Board(TestBuilds.aliceWantsToKnowA);
    logger.stops.add(-126188118);
    
    logger.log("hi");
    
    if (logger.willLog(Logger.Level.IN)) logger.print(ColorPrinter.color(b));
    
    var start = System.nanoTime();
    
    connect(b);
    
    setLiberties(b);
    advOptionlessAll(b);
    
    setWallDir(b);
    advWallAll(b);
    
    if (b.ends.size() == 0) {
      if (logger.willLog(Logger.Level.OUT)) logger.print(ColorPrinter.color(b));
      var end = System.nanoTime();
      logger.log(Logger.Level.OUT, "1 solution found in %dms".formatted((end - start) / 1000_000));
      logger.last();
      return;
    }
    
    var queue = new ArrayDeque<QueueItem>();
    queue.add(new QueueItem(b, 2));
    int max = 0;
    for (var r : b.map.g()) {
      for (var e : r) {
        if (e > max) {
          max = e;
        }
      }
    }
    max *= 2;
    max += 1;
    
    var sols = advSplit(queue, max);
    
    logger.log("No more solutions found.");
    
    
    var end = System.nanoTime();
    logger.log(Logger.Level.OUT, "%d solution(s) found in %dms".formatted(sols.size(), (end - start) / 1000_000));
    logger.last();
  }
  
  public static record QueueItem(Board b, int roller) {
  }
  
  public static void setLiberties(Board b) {
    for (var colorEnds : b.ends.values()) {
      for (var end : colorEnds) {
        setLiberty(b, end);
      }
    }
  }
  
  public static void setLiberty(Board b, Board.End end) {
    end.liberties.clear();
    dirs: for (var dir : Board.Direction.values()) {
      var next = end.p.towards(dir);
      if (!b.isOpen(next)) {
        continue;
      }
      if (canLoop(b, end, next, dir)) {
        continue dirs;
      }
      
      end.liberties.add(dir);
    }
  }
  
  public static void updateLiberties(Board b) {
    for (var colorEnds : b.ends.values()) {
      for (var end : colorEnds) {
        for (int i = 0; i < end.liberties.size(); i++) {
          var dir = end.liberties.get(i);
          var next = end.p.towards(dir);
          if (!b.isOpen(next) || canLoop(b, end, next, dir)) {
            end.liberties.remove(dir);
            i--;
          }
        }
      }
    }
  }
  
  public static boolean canLoop(Board b, Board.End end, Board.Point next, Board.Direction dir) {
    for (var d : Board.Direction.values()) {
      if (b.isWall(next.towards(d))) {
        continue;
      }
      if (dir.clockwise().clockwise() == d) {
        continue;
      }
      if (b.map.at(next.towards(d)) == end.color) {
        var endPair = b.ends.get(end.color);
        var otherEnd = endPair.get(0) == end ? endPair.get(1) : endPair.get(0);
        if (!otherEnd.p.equals(next.towards(d))) {
          logger.log(Logger.Level.OPTIONLESS, "killed %s->%s->%s".formatted(end, dir, d));
          return true;
        }
      }
    }
    return false;
  }
  
  public static boolean checkLiberties(Board b) {
    for (var colorEnd : b.ends.values()) {
      for (var end : colorEnd) {
        if (!checkLiberty(b, end)) {
          return false;
        }
      }
    }
    return true;
  }
  
  public static boolean checkLiberty(Board b, Board.End end) {
    return end.liberties.size() != 0;
  }
  
  public static void advOptionlessAll(Board b) {
    logger.log("optionless started");
    while (true) {
      if (logger.willLog(Logger.Level.OPTIONLESS)) logger.print(ColorPrinter.color(b));
      if (logger.willLog(Logger.Level.OPTIONLESS)) printLiberties(b);
      logger.log(Logger.Level.OPTIONLESS);
      
      var success = advOptionless(b);
      if (!success) {
        break;
      }
      
      connect(b);
      updateLiberties(b);
    }
    logger.log("done with optionless.");
  }
  
  public static boolean advOptionless(Board b) {
    var re = false;
    for (var colorEnds : b.ends.values()) {
      for (var end : colorEnds) {
        if (end.liberties.size() == 1) {
          end.move(end.liberties.get(0));
          setLiberty(b, end);
          re = true;
          break;
        }
      }
    }
    return re;
  }
  
  public static boolean connect(Board b) {
    var re = false;
    Set<Integer> toRemove = new HashSet<>();
    for (var color : b.ends.entrySet()) {
      var colorEnds = color.getValue();
      if (colorEnds.get(0).taxicab(colorEnds.get(1)) == 1) {
        b.solved.add(color.getKey());
        toRemove.add(color.getKey());
        re = true;
        logger.log(color.getKey() + " COMPLETE!!");
      }
    }
    for (var color : toRemove) {
      b.ends.remove(color);
    }
    return re;
  }
  
  public static void printLiberties(Board b) {
    String re = "";
    for (var colorEnd : b.ends.entrySet()) {
      var e = colorEnd.getKey();
      var l = colorEnd.getValue();
      re += e + " " + l.get(0).liberties + " " + l.get(1).liberties;
    }
    logger.log(re);
  }
  
  public static void setWallDir(Board b) {
    for (var colorEnds : b.ends.values()) {
      end: for (var end : colorEnds) {
        for (var dir : Board.Direction.values()) {
          if (b.isWall(end.p.towards(dir))) {
            end.wallDir = dir;
            continue end;
          }
        }
        end.wallDir = null;
      }
    }
  }
  
  public static void printWallDir(Board b) {
    String re = "";
    for (var colorEnd : b.ends.entrySet()) {
      var e = colorEnd.getKey();
      var l = colorEnd.getValue();
      re += e + " " + l.get(0).wallDir + " " + l.get(1).wallDir;
    }
    logger.log(re);
  }
  
  public static boolean advWallAll(Board b) {
    while (true) {
      if (logger.willLog(Logger.Level.WALL)) printWallDir(b);
      logger.log("wall started.");
      
      var success = advWall(b);
      if (!success) {
        break;
      }
      
      logger.log(Logger.Level.WALL, "wall done.");
      if (logger.willLog(Logger.Level.WALL)) logger.print(ColorPrinter.color(b));
      logger.log();
      updateLiberties(b);
      if (logger.willLog(Logger.Level.OPTIONLESS)) printLiberties(b);
      
      advOptionlessAll(b);
      if (!checkLiberties(b)) {
        return false;
      }
      
      setWallDir(b);
    }
    
    logger.log("wall finished.");
    return true;
  }
  
  public static boolean advWall(Board b) {
    var re = false;
    var toRemove = new ArrayList<>();
    for (var colorEntry: b.ends.entrySet()) {
      var colorEnd = colorEntry.getValue();
      var color = colorEntry.getKey();
      var end1 = colorEnd.get(0);
      var end2 = colorEnd.get(1);
      if (end1.wallDir == null || end2.wallDir == null) {
        continue;
      }
      
      logger.log("WALL ON " + color);
      var path1 = traceWall(b, end1, color, end2);
      var path2 = traceWall(b, end2, color, end1);
      
      logger.log(Logger.Level.WALL, path1 + "\n" + path2);
      
      if ((path1 == null) == (path2 == null)) {
        continue;
      }
      re = true;
      var path = path1 == null ? path2 : path1;
      
      for (var p : path) {
        b.map.set(p, color);
      }
      toRemove.add(color);
      b.solved.add(color);
    }
    
    for (var color : toRemove) {
      b.ends.remove(color);
    }
    return re;
  }
  
  public static List<Board.Point> traceWall(Board b, Board.End e, int color, Board.End e2) {
    var path = new ArrayList<Board.Point>();
    var dir = e.wallDir;
    var point = e.p;
    
    var turnTimesWIthoutMovingForward = 0;
    
    while (true) {
      var next = point.towards(dir);
      if (!b.isWall(point.towards(dir.counterclockwise())) &&
          !b.isWall(point.towards(dir)) &&
          !b.isWall(point.towards(dir).towards(dir.counterclockwise()))) {
        return null;
      }
      if (!b.isOpen(next)) {
        if (next.equals(e2.p)) {
          break;
        }
        turnTimesWIthoutMovingForward++;
        if (turnTimesWIthoutMovingForward > 3) {
          return null;
        }
        dir = dir.clockwise();
        continue;
      }
      turnTimesWIthoutMovingForward = 0;
      point = next;
      if (path.contains(point)) {
        return null;
      }
      path.add(point);
      dir = dir.counterclockwise();
    }
    return path;
  }
  
  public static List<Board> advSplit(ArrayDeque<QueueItem> queue, int max) {
    var re = new ArrayList<Board>();
    while (queue.size() > 0) {
      var tar = queue.remove();
      var b = tar.b;
      var roller = tar.roller;
      
      var rollerStart = roller;
      var splitNumber = 2;
      while (!b.ends.containsKey(roller / 2) || 
          b.ends.get(roller / 2).get(roller % 2).liberties.size() > splitNumber) {
        roller++;
        if (roller > max) {
          roller = 2;
        }
        if (roller == rollerStart) {
          splitNumber++;
          logger.log(Logger.Level.SPLIT, "we splitting %d now!".formatted(splitNumber));
        }
      }
      
      var nextRoller = roller + 1;
      if (nextRoller > max) {
        nextRoller = 2;
      }
      
      var clones = new Board[splitNumber];
      clones[0] = b;
      for (int i = 1; i < splitNumber; i++) {
        var b2 = b.clone();
        setLiberties(b2);
        setWallDir(b2);
        clones[i] = b2;
      }
      
      logger.log("--splitting-- " + roller / 2 + " " + roller % 2);
      if (logger.willLog(Logger.Level.SPLIT)) logger.print(ColorPrinter.color(b));
      if (logger.willLog(Logger.Level.ONE_IN_1000)) logger.print(ColorPrinter.color(b));
      var dirs = b.ends.get(roller / 2).get(roller % 2).liberties;
      
      for (int i = 0; i < splitNumber; i++) {
        clones[i].ends.get(roller / 2).get(roller % 2).move(dirs.get(i));
      }
      
      for (int i = 0; i < splitNumber; i++) {
        b = clones[i];
        connect(b);
        setLiberties(b);
        logger.log(Logger.Level.SPLIT_FINE, b.ends);
        if (b.ends.containsKey(roller / 2) && !checkLiberty(b, b.ends.get(roller / 2).get(roller % 2))) {
          if (logger.willLog(Logger.Level.SPLIT)) logger.print(ColorPrinter.color(b));
          logger.log("---discarded for nonsense");
          continue;
        }
        advOptionlessAll(b);
        if (!checkLiberties(b)) {
          if (logger.willLog(Logger.Level.SPLIT)) logger.print(ColorPrinter.color(b));
          logger.log("---discarded for input");
          continue;
        }
        setWallDir(b);
        if (!advWallAll(b)) {
          if (logger.willLog(Logger.Level.SPLIT)) logger.print(ColorPrinter.color(b));
          logger.log("---discarded for whale subterfuge");
          continue;
        }
        
        if (logger.willLog(Logger.Level.SPLIT)) logger.print(ColorPrinter.color(b));
        logger.log(Logger.Level.SPLIT_FINE, b.ends);
        logger.log(Logger.Level.SPLIT);
        
        if (b.ends.size() == 0) {
          logger.log(Logger.Level.OUT, "### SOLUTION ");
          if (logger.willLog(Logger.Level.OUT)) logger.print(ColorPrinter.color(b));
          re.add(b);
          continue;
        }
        
        queue.add(new QueueItem(b, nextRoller));
        logger.log(Logger.Level.SPLIT_FINE, "added to Q");
      }
      
      if (queue.isEmpty()) {
        break;
      }
    }
    return re;
  }
}