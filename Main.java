import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.*;
import org.graphstream.ui.view.Viewer;

public class Main {

   public static void main(String[] args) {
   
      Random random = new Random();
      System.setProperty("org.graphstream.ui", "swing");
      
      Graph graph = new SingleGraph("Neuron Network Sim");
      
      graph.setAttribute("ui.quality");
      graph.setAttribute("ui.antialias");
      graph.setStrict(false);
      graph.setAutoCreate(true);
   
      
      Viewer viewer = null;
      
      int round = 0;
      int rounds = 20;
      
      Neuron a = new Neuron("a", 0.1);
      Neuron b = new Neuron("b", random.nextDouble(2.0));
      Neuron hidden = new Neuron("hidden", random.nextDouble(2.0));
      Neuron relay = new Neuron("relay", random.nextDouble(2.0));
      
      Connection c = new Connection(a, b, random.nextDouble(2.0));
      Connection d = new Connection(b, hidden, random.nextDouble(2.0));
      Connection e = new Connection(a, relay, random.nextDouble(2.0));
      Connection f = new Connection(relay, b, random.nextDouble(2.0));
      
      double learningRate = 0.1;
      boolean target = false;
      
      while (round < rounds) {
             
         /*System.out.println("Start? True or False: ");
         
         start = console.nextBoolean();
         
         if (start == false) {
            break;
         }*/
         
         graph.clear();
         
         a.resetNInput();
         b.resetNInput();
         hidden.resetNInput();
         relay.resetNInput();
      
         a.receiveSignal(0.5);
         
         System.out.println("Value of A: " + a.getValue());
         System.out.println("A is activated: " + a.activate());
         
         System.out.println();
         System.out.println("---Original Weights---");
         System.out.println("c: " + c.getWeight());
         System.out.println("d: " + d.getWeight());
         System.out.println("e: " + e.getWeight());
         System.out.println("f: " + f.getWeight());
         System.out.println();
         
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
         
         double oldC = c.getWeight();
         double oldD = d.getWeight();
         double oldE = e.getWeight();
         double oldF = f.getWeight();
         
         boolean actual = hidden.activate();
      
         int targetValue = target ? 1:0;
         int actualValue = actual ? 1:0;
         int error = targetValue - actualValue;
         
         if (a.activate()) {
             c.setWeight(c.getWeight() + learningRate * error);
             e.setWeight(e.getWeight() + learningRate * error);
         }
         
         if (relay.activate()) {
             f.setWeight(f.getWeight() + learningRate * error);
         }
         
         if (b.activate()) {
             d.setWeight(d.getWeight() + learningRate * error);
         }
         
         System.out.println();
         System.out.printf("A (%.2f)/(%.2f) --%.2f--> B (%.2f)/(%.2f) --%.2f--> Hidden (%.2f)/(%.2f) %n | %n | %n %.2f %n ⌄ %n Relay (%.2f)/(%.2f) --%.2f--> B (%.2f)/(%.2f)", a.getValue(), a.getThreshold(), oldC, b.getValue(), b.getThreshold(), oldD, hidden.getValue(), hidden.getThreshold(), oldE, relay.getValue(), relay.getThreshold(), oldF, b.getValue(), b.getThreshold());
         System.out.println();
         System.out.println();
         

         System.out.println("Value of Hidden: " + hidden.getValue());
         System.out.println("Hidden is activated: " + hidden.activate());
         
         System.out.println("---Updated Weights---");
         System.out.println("c: " + c.getWeight());
         System.out.println("d: " + d.getWeight());
         System.out.println("e: " + e.getWeight());
         System.out.println("f: " + f.getWeight());
         System.out.println();
         System.out.println("Error = " + error);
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
        
        
         graph.getEdge("c").setAttribute("ui.label", String.format("%.2f", oldC));
         graph.getEdge("d").setAttribute("ui.label", String.format("%.2f", oldD));
         graph.getEdge("e").setAttribute("ui.label", String.format("%.2f", oldE));
         graph.getEdge("f").setAttribute("ui.label", String.format("%.2f", oldF));
         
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
         
         round += 1;
         try {
             TimeUnit.MILLISECONDS.sleep(750);
         } catch (InterruptedException ex) {
             ex.printStackTrace();
         }
         
      }
      
      
   
   }
   
   
   
}