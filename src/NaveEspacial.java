public abstract class NaveEspacial {
    private String matricula;
    private int tripulantes;
    private double combustible;

    public NaveEspacial(String matricula, int tripulantes, double combustible) {
        this.matricula = matricula;
        this.tripulantes = tripulantes;
        this.combustible = combustible;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getTripulantes() {
        return tripulantes;
    }

    public void setTripulantes(int tripulantes) {
        this.tripulantes = tripulantes;
    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    /*
    * Todas las subclases deben implementar su versión de esta función, por lo que hacer que la
    * clase sea abstracta asegura que esto se acabe haciendo. Esto es un ejemplo de polimorfismo,
    * ya que cada subclase usa el mismo nombre para la función, pero cada una sobreescribe en ella
    * su propia versión.
    */
    public abstract void realizarMision();
}
