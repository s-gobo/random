import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class Graph<T> {
  private class Vertex {
    T object;
    Set<Edge> edges;
    
    public Vertex(T o) {
      object = o;
      edges = new HashSet<>();
    }
    
    public T getObject() {
      return object;
    }
    public Set<Edge> getEdges() {
      return edges;
    }
    public boolean addEdge(Edge e) {
      return edges.add(e);
    }
    public boolean removeEdge(Edge e) {
      return edges.remove(e);
      }
    public boolean hasEdgeTo(Vertex v) {
      for (Edge e : edges) {
        if (e.getOtherVertex(this) == v) {
          return true;
        }
      }
      return false;
    }
    
    @Override
    public String toString() {
      return object.toString();
    }
  }
  private class Edge {
    Vertex v1;
    Vertex v2;
    
    public Edge(Vertex a, Vertex b) {
      v1 = a;
      v2 = b;
    }
    
    @Override
    public String toString() {
      return v1 + " - " + v2;
    }
    
    /** returns the vertex that is not the parameter */
    public Vertex getOtherVertex(Vertex v) {
      return v == v1 ? v2 : v1;
    }
  }
  
  private Map<T, Vertex> vertices;
  private Set<Edge> edges;
  
  public Graph() {
    vertices = new HashMap<>();
    edges = new HashSet<>();
  }
  
  public boolean addVertex(T object) {
    if (vertices.containsKey(object)) {
      return false;
    }
    vertices.put(object, new Vertex(object));
    return true;
  }
  
  public boolean addEdge(T obj1, T obj2) {
    Vertex v1 = vertices.get(obj1);
    Vertex v2 = vertices.get(obj2);
    if (v1 == null || v2 == null || v1.hasEdgeTo(v2)) {
      return false;
    }
    Edge edge = new Edge(v1, v2);
    v1.addEdge(edge);
    v2.addEdge(edge);
    edges.add(edge);
    return true;
  }
  
  public int minSteps(T obj1, T obj2) {
    if (obj1 == obj2) {
      return 0;
    }
    Set<Vertex> seen = new HashSet<>();
    List<Vertex> trace = new ArrayList<>();
    trace.add(vertices.get(obj1));
    seen.add(trace.get(0));
    
    int i = 0;
    while (trace.size() > 0) {
      i++;
      int size = trace.size();
      for (int j = 0; j < size; j++) {
        Vertex v = trace.remove(0);
        for (Edge e : v.getEdges()) {
          Vertex v2 = e.getOtherVertex(v);
          if (!seen.contains(v2)) {
            if (v2.getObject() == obj2) {
              return i;
            }
            trace.add(v2);
            seen.add(v2);  
          }
        }
      }
    }
    return -1;
  }
  
  public int largestLoop() {
    int max = 0;
    for (Vertex v : vertices.values()) {
      for (Edge e : v.getEdges()) {
        Set<Vertex> path = new HashSet<>();
        Vertex v2 = e.getOtherVertex(v);
        path.add(v2);
        int test = loopFrom(v, path, v2);
        if (test > max) {
          max = test;
        }
      }
    }
    return max;
  }
  private int loopFrom(Vertex target, Set<Vertex> path, Vertex from) {
    int max = 0;
    for (Edge e : from.getEdges()) {
      Vertex v2 = e.getOtherVertex(from);
      int test = 0;
      if (v2 == target) {
        test = path.size() + 1;
      } else if (!path.contains(v2)) {
        Set<Vertex> path2 = new HashSet<>(path);
        path2.add(v2);
        test = loopFrom(target, path2, v2);
      }  
      if (test > max) {
        max = test;
      }
    }
    return max;
  }
}
