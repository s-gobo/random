package flowFree;

public class ColorPrinter {
  public static final boolean USE_BRIGHT = true;
  public static final boolean DISCORD_ANSI = false;
  
  public static enum Color {
    NOTHING("39"),
    RED("91", 196),
    // GREEN("92", 46),
    YELLOW("93", 226),
    BLUE("94", 21),
    MAGENTA("95", 201),
    CYAN("96", 51),
    WHITE("97", 231),
    // GRAY("90", 252),
    ORANGE("38;5;214", 214),
    BROWN("38;5;88", 88),
    MINT("38;5;154"),
    DGREEN("38;5;34"),
    PURPLE("38;5;54"),
    ;
    
    public String code;
    public String bright;
    // public String discord;
    
    private Color(String code) {
      this.code = "\u001B[%sm".formatted(code);
      bright = this.code;
    }
    private Color(String code, int bright) {
      this.code = "\u001B[%sm".formatted(code);
      this.bright = "\u001B[38;5;%dm".formatted(bright);
      // this.discord = "\u001B[0;%dm".formatted(dc);
    }
    
    @Override
    public String toString() {
      return /* DISCORD_ANSI ? discord :  */USE_BRIGHT ? bright : code;
    }
  }
  
  public static String color(Board b) {
    String re = "";
    for (var r : b.map.g()) {
      for (var e : r) {
        re += Color.values()[e];
        if (e == 0) {
          re += ". ";
          continue;
        }
        re += "%-2d".formatted(e);
      }
      re += "\n";
    }
    re += Color.NOTHING;
    return re;
  }
}

