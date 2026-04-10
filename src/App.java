import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un grafo de ejemplo con al menos 6 nodos
        Graph graph = new Graph();

        // Agregar aristas para crear un grafo dirigido con múltiples caminos
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);
        graph.addEdge(4, 5);
        graph.addEdge(1, 2); // Agregar más conexiones para múltiples caminos
        graph.addEdge(3, 4);

        // Encontrar todos los caminos posibles de 0 a 5
        List<List<Integer>> allPaths = graph.findAllPaths(0, 5);

        // Mostrar los caminos encontrados numerados
        System.out.println("Caminos posibles de 0 a 5:");
        for (int i = 0; i < allPaths.size(); i++) {
            System.out.println((i + 1) + ": " + allPaths.get(i));
        }
    }
}

// Clase que representa el grafo usando lista de adyacencia
class Graph {
    private Map<Integer, List<Integer>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // Método para agregar una arista dirigida del nodo 'from' al nodo 'to'
    public void addEdge(int from, int to) {
        adjacencyList.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
    }

    // Método principal para encontrar todos los caminos posibles entre start y end usando DFS
    public List<List<Integer>> findAllPaths(int start, int end) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        // Iniciar DFS desde el nodo start
        dfs(start, end, path, visited, allPaths);

        return allPaths;
    }

    // Método DFS recursivo para explorar todos los caminos
    // current: nodo actual en la exploración
    // end: nodo destino
    // path: lista que mantiene el camino actual desde start hasta current
    // visited: conjunto de nodos visitados en el camino actual (para evitar ciclos)
    // allPaths: lista donde se almacenan todos los caminos encontrados
    private void dfs(int current, int end, List<Integer> path, Set<Integer> visited, List<List<Integer>> allPaths) {
        // Agregar el nodo actual al camino y marcarlo como visitado
        path.add(current);
        visited.add(current);

        // Si hemos llegado al nodo destino, agregar una copia del camino a la lista de resultados
        if (current == end) {
            allPaths.add(new ArrayList<>(path));
        } else {
            // Explorar todos los vecinos no visitados
            List<Integer> neighbors = adjacencyList.getOrDefault(current, new ArrayList<>());
            for (int neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    // Llamada recursiva para el vecino
                    dfs(neighbor, end, path, visited, allPaths);
                }
            }
        }

        // Backtracking: remover el nodo actual del camino y del conjunto visitado
        // para permitir otros caminos que puedan pasar por este nodo
        path.remove(path.size() - 1);
        visited.remove(current);
    }
}
