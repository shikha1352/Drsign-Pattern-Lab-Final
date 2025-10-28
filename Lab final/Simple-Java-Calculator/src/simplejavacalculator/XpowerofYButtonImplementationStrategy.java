package simplejavacalculator;

import static java.lang.Math.pow;

public class XpowerofYButtonImplementationStrategy implements ButtonImplementationStrategy{
    Calculator calculator=new Calculator();
    @Override
    public Double calculateBiImpl() {
        return pow(calculator.getNum1() ,calculator.getNum2());
    }
}
