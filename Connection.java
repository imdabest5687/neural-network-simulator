import java.util.Random;

public class Connection {

   Random random = new Random();

   private Neuron from;
   private Neuron to;
   private double weight;
   
   public Connection(Neuron from, Neuron to, double weight) {
      this.from = from;
      this.to = to;
      this.weight = weight;
   }
   
   public void transmit() {
      double signal = from.getValue();
      signal *= weight;
      to.receiveSignal(signal);
   }
   
   public double getWeight() {
      return weight;
   }
   
   public void resetCValue() {
      weight = 0;
   }
   
   public void setWeight(double newWeight) {
      weight = newWeight;
   }
   
}