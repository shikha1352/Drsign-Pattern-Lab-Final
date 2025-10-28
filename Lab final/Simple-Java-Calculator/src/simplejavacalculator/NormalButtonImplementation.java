package simplejavacalculator;

public class NormalButtonImplementation implements ButtonImplementationStrategy{
    Calculator calculator=new Calculator();
    @Override
    public Double calculateBiImpl() {
        return calculator.getNum2();
    }
}
