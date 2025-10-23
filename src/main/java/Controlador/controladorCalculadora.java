package Controlador;

import Modelo.modeloCalculadora;
import Vista.vistaCalculadora;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class controladorCalculadora {
    private modeloCalculadora model;
    private vistaCalculadora view;
    private boolean isNewInput = true;

    public controladorCalculadora(modeloCalculadora m, vistaCalculadora v) {
        model = m;
        view = v;

        // Listener para números
        for(int i=0;i<=9;i++) {
            int num = i;
            view.addNumberListener(i, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if(isNewInput) view.setDisplayText("");
                    view.setDisplayText(view.getDisplayText() + num);
                    isNewInput = false;
                }
            });
        }

        // Listener operadores
        String[] ops = {"+","-","*","/"};
        for(String op : ops) {
            view.addOperatorListener(op, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        model.setNum1(Double.parseDouble(view.getDisplayText()));
                        model.setOperator(op);
                        isNewInput = true;
                    } catch(NumberFormatException ex) {
                        view.setDisplayText("Error");
                    }
                }
            });
        }

        // Listener resultado
        view.addResultListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    model.setNum2(Double.parseDouble(view.getDisplayText()));
                    double res = model.calculate();
                    view.setDisplayText(String.valueOf(res));
                    isNewInput = true;
                } catch(NumberFormatException ex) { view.setDisplayText("Error"); }
                catch(ArithmeticException ex) { view.setDisplayText("Error"); }
            }
        });

        // Listener AC - all clear
        view.addClearListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                view.setDisplayText("");
            }
        });

        // Listener C - Clear
        view.addACListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = view.getDisplayText();
                if(text.length() > 0) view.setDisplayText(text.substring(0, text.length()-1));
            }
        });
    }
}
