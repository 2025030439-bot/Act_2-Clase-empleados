public class EmpleadoRepartidor extends Empleado{ //"extends" se usa para heredar

    private int zonasRepartidas;

    public EmpleadoRepartidor(String nombre, double salarioBase, int zonasRepartidas){
        super(nombre, salarioBase);
        this.zonasRepartidas = zonasRepartidas;
    }

    @Override //"Override" se usa para el poliformismo
    public double calcularSalario(){
        return salarioBase + (zonasRepartidas * 50);
    }
}
