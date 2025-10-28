package simplejavacalculator;

public class MinusButtonImplementationStrategy implements ButtonImplementationStrategy{
    Calculator calculator=new Calculator();
    @Override
    public Double calculateBiImpl() {
        return calculator.getNum1() - calculator.getNum2();
    }
}
