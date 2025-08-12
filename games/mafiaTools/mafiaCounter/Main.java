import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    System.out.println("[players, mafia]");
    
    GameState init = GameState.init(16, 4);
    List<GameState> perms = init.run();
    
    double won = 0;
    double lost = 0;
    
    for (GameState perm : perms) {
      System.out.println(perm);
      if (perm.hasWon()) {
        won += perm.getProbability();
      } else {
        lost += perm.getProbability();
      }
    }
    
    System.out.println("win % = " + Math.round(won * 1000) / 10.);
    System.out.println("lose % = " + Math.round(lost * 1000) / 10.);
  }
  
  private static class GameState {
    private int players;
    private int mafia;
    private double probability;
    private GameState prev;
    
    private GameState() {}
    
    public static GameState init(int p, int m) {
      GameState re = new GameState();
      re.players = p;
      re.mafia = m;
      re.probability = 1;
      return re;
    }
    
    @Override
    public String toString() {
      return (prev != null ? prev +
        (mafia != 0 ? " -> [" + (players + 1) + ", " + mafia + "]" : " -> ") : "") +
        "[" + players + ", " + mafia + "]" +
        (mafia == 0 ? " WIN" : mafia * 2 >= players ? " LOSE" : "") +
        (mafia == 0 || mafia * 2 >= players ? " " + Math.round(probability * 1000) / 10. + "%": "");
    }
    
    public double getProbability() {
      return probability;
    }
    
    public boolean hasWon() {
      return mafia == 0;
    }
    
    public List<GameState> run() {
      List<GameState> perms = new ArrayList<>();
      if (mafia == 0 || mafia * 2 >= players) {
        perms.add(this);
        return perms;
      }
      
      perms.addAll(vote(false).run());
      perms.addAll(vote(true ).run());
      
      return perms;
    }
    
    public GameState vote(boolean hasVotedMafia) {
      GameState re = new GameState();
      re.prev = this;
      
      re.mafia = mafia;
      if (hasVotedMafia) {
        re.mafia--;
      }
      re.players = players - 1;
      
      re.probability = probability;
      re.probability *= hasVotedMafia ? mafia : players - mafia;
      re.probability /= players;
      
      if (re.mafia > 0) {
        re.players--;
      }
      
      return re;
    }
  }
}