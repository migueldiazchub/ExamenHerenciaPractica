public class NaveExploracion extends NaveEspacial implements MotorHiperespacial{

    /*
    * En el constructor se observa la herencia, ya que esta subclase está heredando los atributos
    * de NaveEspacial.
    */
    public NaveExploracion(String matricula, int tripulantes, double combustible) {
        super(matricula, tripulantes, combustible);
    }

    /*
     * En esta función se observa el polimorfismo por sobreescritura, ya que cada subclase tiene una con
     * este mismo nombre, pero cada una lo implementa de forma distinta.
     */
    @Override
    public void realizarMision(){
        System.out.println("Escaneando planetas desconocidos...");
    }

    /*
     * Esta es la función implementada de la interfaz. Cada clase que la implemente tiene su propia versión.
     */
    @Override
    public void iniciarSaltoLuz() {
        System.out.println("Activando hipervisor. Saltando a coordenadas seguras.");
    }
}
