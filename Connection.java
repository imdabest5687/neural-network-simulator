public class Connection {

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
   
   public void setWeight(double newWeight) {
      weight = newWeight;
   }
   
}