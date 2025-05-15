public class Main {
 public static void main(String[] args) {
   Perlin3D noise = new Perlin3D(10, 10, 10);
   double k = 0;
   while (true) {
     for (double i = 0; i < 10; i += 0.2) {
       for (double j = 0; j < 10; j += 0.1) {
         double number = noise.get(i, j, k);
         System.out.print(number >= 0.5? "@":
           number >= 0.3? "X":
           number >= 0.1? "+":
           number >= -0.1? "|":
           number >= -0.3? "-":
           number >= -0.5? ".":
           " ");
       }
       System.out.println();
     }
     try {
       Thread.sleep(100);
     } catch (InterruptedException e) {
       e.printStackTrace();
     }
     k += 0.1;
   }
 }
}
class Perlin3D {
 private final Vector3D[][][] MEMORY;
  public Vector3D[][][] getMemory() {
   return MEMORY;
 }
  public Perlin3D(int x, int y, int z) {
   MEMORY = new Vector3D[x][y][z];
   for (int i = 0; i < x; i++) {
     for (int j = 0; j < y; j++) {
       for (int k = 0; k < z; k++) {
         Vector3D gradient = Vector3D.random();
         MEMORY[i][j][k] = gradient;
       }
     }
   }
 }
  private Vector3D mem(int x, int y, int z) {
   return MEMORY[x % MEMORY.length]
     [y % MEMORY[0].length]
     [z % MEMORY[0][0].length];
 }
  private double in(double a, double b, double wt) {
   wt = 6 * Math.pow(wt, 5) - 15 * Math.pow(wt, 4) + 10 * Math.pow(wt, 3);
   return a + (b - a) * wt;
 }
  public double get(double x, double y, double z) {
   int l = (int) Math.floor(x);
   int r = l + 1;
   int d = (int) Math.floor(y);
   int u = d + 1;
   int b = (int) Math.floor(z);
   int f = b + 1;
  
   Vector3D toLDB = new Vector3D(x - l, y - d, z - b);
   Vector3D toRDB = new Vector3D(x - r, y - d, z - b);
   Vector3D toLUB = new Vector3D(x - l, y - u, z - b);
   Vector3D toRUB = new Vector3D(x - r, y - u, z - b);
   Vector3D toLDF = new Vector3D(x - l, y - d, z - f);
   Vector3D toRDF = new Vector3D(x - r, y - d, z - f);
   Vector3D toLUF = new Vector3D(x - l, y - u, z - f);
   Vector3D toRUF = new Vector3D(x - r, y - u, z - f);
  
   double dpLDB = toLDB.dotProduct(mem(l, d, b));
   double dpRDB = toRDB.dotProduct(mem(r, d, b));
   double dpLUB = toLUB.dotProduct(mem(l, u, b));
   double dpRUB = toRUB.dotProduct(mem(r, u, b));
   double dpLDF = toLDF.dotProduct(mem(l, d, f));
   double dpRDF = toRDF.dotProduct(mem(r, d, f));
   double dpLUF = toLUF.dotProduct(mem(l, u, f));
   double dpRUF = toRUF.dotProduct(mem(r, u, f));
  
   double reUB = in(dpLUB, dpRUB, x - l);
   double reDB = in(dpLDB, dpRDB, x - l);
   double reDF = in(dpLDF, dpRDF, x - l);
   double reUF = in(dpLUF, dpRUF, x - l);
  
   double reB = in(reDB, reUB, y - d);
   double reF = in(reDF, reUF, y - d);
  
   double re = in(reB, reF, z - b);
  
   return re;
 }
}
class Vector3D {
 private double i;
 private double j;
 private double k;
  public Vector3D(double i, double j, double k) {
   this.i = i;
   this.j = j;
   this.k = k;
 }
  public double dotProduct(Vector3D that) {
   return this.i * that.i + this.j + that.j + this.k * that.k;
 }
  public static Vector3D random() {
   double x, y, z, dist;
   do {
     x = 2 * Math.random() - 1;
     y = 2 * Math.random() - 1;
     z = 2 * Math.random() - 1;
     dist = Math.sqrt(x * x + y * y + z * z);
   } while (dist > 1);
   x /= dist;
   y /= dist;
   z /= dist;
   return new Vector3D(x, y, z);
 }
  public String toString() {
   String re = "⟨"+
     this.i + ", " + this.j + ", " + this.k +
     "⟩";
   return re;
 }
}