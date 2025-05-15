public class Network {
  public static void main(String[] args) {  
    Graph<Router> network = new Graph<>();
    Router routerA = new Router("RouterA");
    network.addVertex(routerA);
    Router routerB = new Router("RouterB");
    network.addVertex(routerB);
    Router routerC = new Router("RouterC");
    network.addVertex(routerC);
    Router routerD = new Router("RouterD");
    network.addVertex(routerD);
    Router routerE = new Router("RouterE");
    network.addVertex(routerE);

    network.addEdge(routerA, routerB);
    network.addEdge(routerB, routerC);
    network.addEdge(routerB, routerD);
    network.addEdge(routerC, routerD);
    network.addEdge(routerC, routerE);
    network.addEdge(routerD, routerE);
    
    // System.out.println(network.minSteps(routerA, routerC)); // 2
    System.out.println(network.largestLoop()); // 4
  }
}