import org.graphstream.graph.*;
import org.graphstream.graph.implementations.*;
import org.graphstream.ui.view.Viewer;

public class GraphTest {
    public static void main(String[] args) {
        System.setProperty("org.graphstream.ui", "swing");

        Graph graph = new SingleGraph("Test");

        graph.setAttribute("ui.stylesheet",
            "graph { fill-color: black; }" +
            "node { size: 50px; fill-color: red; text-color: white; text-size: 20; }" +
            "edge { fill-color: white; text-color: white; text-size: 16; }"
        );

        graph.setAttribute("ui.quality");
        graph.setAttribute("ui.antialias");

        Viewer viewer = graph.display();
        viewer.disableAutoLayout();

        graph.addNode("A");
        graph.addNode("B");
        graph.addEdge("AB", "A", "B", true);

        graph.getNode("A").setAttribute("ui.label", "A");
        graph.getNode("B").setAttribute("ui.label", "B");
        graph.getNode("A").setAttribute("xyz", 0, 0, 0);
        graph.getNode("B").setAttribute("xyz", 2, 0, 0);
        graph.getEdge("AB").setAttribute("ui.label", "edge");
    }
}