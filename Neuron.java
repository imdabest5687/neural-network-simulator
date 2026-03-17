public class Neuron {

	private String name;
	private double threshold;
	private double input;

	public Neuron(String name, double threshold) {
		this.name = name;
		this.threshold = threshold;
		this.input = 0;
	}

	public void receiveSignal(double signal) {
		input += signal;
	}

	public boolean activate() {
		return input >= threshold;
	}
   
   public double getValue() {
      return input;
   }
   
   public double getThreshold() {
      return threshold;
   }
   
   public void resetValue() {
      input = 0;
      threshold = 0;
   }

}
