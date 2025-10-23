package Modelo;

public class modeloCalculadora {
    private double num1;
    private double num2;
    private double result;
    private String operator;

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public double calculate() throws ArithmeticException {
        switch(operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/":
                if(num2 == 0) throw new ArithmeticException("División por cero");
                result = num1 / num2;
                break;
        }
        return result;
    }

    public void reset() {
        num1 = num2 = result = 0;
        operator = "";
    }
}
 