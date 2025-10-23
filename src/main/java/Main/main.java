package Main;

import Controlador.controladorCalculadora;
import Modelo.modeloCalculadora;
import Vista.vistaCalculadora;

public class main {
    public static void main(String[] args) {
        modeloCalculadora modelo = new modeloCalculadora();
        vistaCalculadora vista = new vistaCalculadora();
        new controladorCalculadora(modelo, vista);
    }
}