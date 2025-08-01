package frontend;

public class Menu {

    private String inter = """
                
                *** Bienvenidos al conversor de monedas ***
                
                *** Seleccione la opción de cambio de divisa que desea consultar ***
                
                1 - USD  ===>  MXN
                2 - MXN  ===>  USD
                3 - USD  ===>  EUR
                4 - EUR  ===>  USD
                5 - EUR  ===>  MXN
                6 - MXN  ===>  EUR
                7 - Salir.
                
                **************************************************
                """;

    public String getInter() {
        return inter;
    }

    @Override
    public String toString() {
        return inter;
    }
}
