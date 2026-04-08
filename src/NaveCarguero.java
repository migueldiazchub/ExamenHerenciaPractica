public class NaveCarguero extends NaveEspacial{
    private double toneladasCarga;

    /*
     * En el constructor se observa la herencia, ya que esta subclase está heredando los atributos
     * de NaveEspacial. En este caso concreto, esta clase tiene un atributo propio que no ha sido
     * heredado por las otras, ya que la superclase no hereda de sus subclases.
     */
    public NaveCarguero(String matricula, int tripulantes, double combustible, double toneladasCarga) {
        super(matricula, tripulantes, combustible);
        this.toneladasCarga = toneladasCarga;
    }

    public double getToneladasCarga() {
        return toneladasCarga;
    }

    public void setToneladasCarga(double toneladasCarga) {
        this.toneladasCarga = toneladasCarga;
    }

    /*
    * En los siguientes dos métodos se observa el polimorfismo por sobrecarga, ya que ambos usan el mismo
    * nombre pero se comportan diferente según el tipo de parámetros que reciben.
    */
    public void cargarSuministros(int numCajas){
        System.out.println("Se han cargado " + numCajas + " de suministros.");
    }

    public void cargarSuministros(double toneladas, String tipoMaterial){
        System.out.println(
                "Se han cargado suministros del siguiente tipo: " + tipoMaterial + "\n"
                + "La cantidad en toneladas es la siguiente: " + toneladas
        );
    }

    /*
    * En esta función se observa el polimorfismo por sobreescritura, ya que cada subclase tiene una con
    * este mismo nombre, pero cada una lo implementa de forma distinta.
    */
    @Override
    public void realizarMision() {
        System.out.println("Transportando suministros a la colonia...");
    }
}
