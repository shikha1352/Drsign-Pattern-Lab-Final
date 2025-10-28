package simplejavacalculator;

public class DivideButtonImplementationStrategy implements ButtonImplementationStrategy{
    Calculator calculator=new Calculator();
    @Override
    public Double calculateBiImpl() {
        return calculator.getNum1() / calculator.getNum2();
    }
}
