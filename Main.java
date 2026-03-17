import java.util.Random;
import java.util.Scanner;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.*;
import org.graphstream.ui.view.Viewer;

public class Main {

   public static void main(String[] args) {
   
      Random random = new Random();
      Scanner console = new Scanner(System.in);
      System.setProperty("org.graphstream.ui", "swing");
      
      Graph graph = new SingleGraph("Neuron Network Sim");
      
      graph.setAttribute("ui.quality");
      graph.setAttribute("ui.antialias");
      graph.setStrict(false);
      graph.setAutoCreate(true);

      
      Viewer viewer = null;
      
      
      
      boolean start = true;
      
      while (start) {
      
         
         graph.setAttribute("ui.stylesheet",
            "graph { fill-color: black; }" +
            "node { size: 50px; fill-color: red; text-color: white; text-size: 20; }" +
            "edge { fill-color: white; text-color: white; text-size: 16; }" +
            "node.active { fill-color: green; }"
         );
      
         System.out.println("Start? True or False: ");
         
         start = console.nextBoolean();
         
         if (start == false) {
            break;
         }
         
         graph.clear();
         
         
         
         Neuron a = new Neuron("a", random.nextDouble(2.0));
         Neuron b = new Neuron("b", random.nextDouble(2.0));
         Neuron hidden = new Neuron("hidden", random.nextDouble(2.0));
         Neuron relay = new Neuron("relay", random.nextDouble(2.0));
      
         Connection c = new Connection(a, b, random.nextDouble(2.0));
         Connection d = new Connection(b, hidden, random.nextDouble(2.0));
         Connection e = new Connection(a, relay, random.nextDouble(2.0));
         Connection f = new Connection(relay, b, random.nextDouble(2.0));
         
      
         a.receiveSignal(1.5);
         
         System.out.println("Value of A: " + a.getValue());
         System.out.println("A is activated: " + a.activate());
         
         if (a.activate()) {
            c.transmit();
            e.transmit();
         }
         
         System.out.println("Value of Relay: " + relay.getValue());
         System.out.println("Relay is activated: " + relay.activate());
         
         if (relay.activate()) {
            f.transmit();
         }
         
         System.out.println("Value of B: " + b.getValue());
         System.out.println("B is activated: " + b.activate());
          
         if (b.activate()) {
            d.transmit();
         }
         
         System.out.println("Value of Hidden: " + hidden.getValue());
         System.out.println("Hidden is activated: " + hidden.activate());
         
         System.out.println();
         System.out.printf("A (%.2f)/(%.2f) --%.2f--> B (%.2f)/(%.2f) --%.2f--> Hidden (%.2f)/(%.2f) %n | %n | %n %.2f %n ⌄ %n Relay (%.2f)/(%.2f) --%.2f--> B (%.2f)/(%.2f)", a.getValue(), a.getThreshold(), c.getWeight(), b.getValue(), b.getThreshold(), d.getWeight(), hidden.getValue(), hidden.getThreshold(), e.getWeight(), relay.getValue(), relay.getThreshold(), f.getWeight(), b.getValue(), b.getThreshold());
         System.out.println();
         System.out.println();
         
         
         
         
         graph.addNode("a");
         graph.addNode("b");
         graph.addNode("hidden");
         graph.addNode("relay");
         graph.addEdge("c", "a", "b", true);
         graph.addEdge("d", "b", "hidden", true);
         graph.addEdge("e", "a", "relay", true);
         graph.addEdge("f", "relay", "b", true);
         
         graph.getNode("a").setAttribute("ui.label", String.format("A (%.2f/%.2f)", a.getValue(), a.getThreshold()));
         graph.getNode("b").setAttribute("ui.label", String.format("B (%.2f/%.2f)", b.getValue(), b.getThreshold()));
         graph.getNode("hidden").setAttribute("ui.label", String.format("Hidden (%.2f/%.2f)", hidden.getValue(), hidden.getThreshold()));
         graph.getNode("relay").setAttribute("ui.label", String.format("Relay (%.2f/%.2f)", relay.getValue(), relay.getThreshold()));
        
         /*graph.getNode("a").setAttribute("xyz", 0, 1, 0);
         graph.getNode("b").setAttribute("xyz", 2, 1, 0);
         graph.getNode("hidden").setAttribute("xyz", 4, 1, 0);
         graph.getNode("relay").setAttribute("xyz", 1, 0, 0);*/
        
         graph.getEdge("c").setAttribute("ui.label", String.format("%.2f", c.getWeight()));
         graph.getEdge("d").setAttribute("ui.label", String.format("%.2f", d.getWeight()));
         graph.getEdge("e").setAttribute("ui.label", String.format("%.2f", e.getWeight()));
         graph.getEdge("f").setAttribute("ui.label", String.format("%.2f", f.getWeight()));
         
         graph.setAttribute("ui.stylesheet",
            "graph { fill-color: #101014; }" +
            "node { " +
            "   size: 45px; " +
            "   fill-color: #666666; " +
            "   stroke-mode: plain; " +
            "   stroke-color: white; " +
            "   text-color: white; " +
            "   text-size: 16; " +
            "}" +
            "edge { " +
            "   fill-color: white; " +
            "   text-color: white; " +
            "   text-size: 14; " +
            "}" +
            "node.active { fill-color: green; }"
         );
         
         
         
         if (a.activate()) {
            graph.getNode("a").setAttribute("ui.class", "active");
         }
         if (b.activate()) {
             graph.getNode("b").setAttribute("ui.class", "active");
         }
         if (hidden.activate()) {
             graph.getNode("hidden").setAttribute("ui.class", "active");
         }
         if (relay.activate()) {
             graph.getNode("relay").setAttribute("ui.class", "active");
         }
         
         if (viewer == null) {
            viewer = graph.display();
         }
         
         
         
      }
      
      
   
   }



}