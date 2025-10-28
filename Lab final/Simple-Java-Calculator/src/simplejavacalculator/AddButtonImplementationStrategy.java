package simplejavacalculator;

public class AddButtonImplementationStrategy implements ButtonImplementationStrategy{
    Calculator calculator=new Calculator();
    @Override
    public Double calculateBiImpl() {
        if (calculator.getNum2() != 0) {
            return calculator.getNum1() + calculator.getNum2();
        }
        return calculator.getNum1();
    }
}
