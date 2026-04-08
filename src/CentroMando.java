import java.util.ArrayList;

public class CentroMando {
    public static void main(String[] args){
        ArrayList<NaveEspacial> flota = new ArrayList<>();

        /*
        * La lista es para la clase NaveEspacial, pero pueden introducirse elementos con otra clase siempre
        * que esta herede de NaveEspacial
        */
        flota.add(new NaveExploracion("12345", 3, 50.0));
        flota.add(new NaveExploracion("20001", 4, 93.5));
        flota.add(new NaveCombate("3S4F1", 10, 78.0));
        flota.add(new NaveCombate("42424", 12, 33.3));
        flota.add(new NaveCarguero("5TRT4", 60, 95.5, 206.5));
        flota.add(new NaveCarguero("66666", 60, 80.0, 300));

        for(NaveEspacial nave: flota){
            /*
            * Gracias al polimorfismo, se puede escribir en una sola línea que el objeto nave use realizarMision()
            * y cada objeto hará lo que le corresponde a su subclase específica.
            */
            nave.realizarMision();
        }

        //línea vacía para ver mejor los resultados
        System.out.println("");

        //Esta segunda lista es para elementos que implementan la interfaz MotorHiperespacial
        ArrayList<MotorHiperespacial> flotaHiperespacial = new ArrayList<>();
        flotaHiperespacial.add(new NaveExploracion("12345", 3, 50.0));
        flotaHiperespacial.add(new NaveExploracion("20001", 4, 93.5));
        flotaHiperespacial.add(new NaveCombate("3S4F1", 10, 78.0));
        flotaHiperespacial.add(new NaveCombate("42424", 12, 33.3));

        for(MotorHiperespacial nave: flotaHiperespacial){
            //Igual al bucle anterior, la misma función actúa según la subclase que la implementa
            nave.iniciarSaltoLuz();
        }
    }
}
