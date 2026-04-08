/*
* Aquí se emplea una interfaz porque todas las subclases de nave heredan de NaveEspacial
* y no pueden tener más superclases. Además, se necesita que varias clases implementen
* iniciarSaltoLuz(), por lo que conviene reutilizar esta interfaz, que además asegura que
* acabe siendo implementado.
*/

public interface MotorHiperespacial {
    public void iniciarSaltoLuz();
}
