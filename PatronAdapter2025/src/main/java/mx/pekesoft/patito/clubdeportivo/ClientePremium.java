package mx.pekesoft.patito.clubdeportivo;

public class ClientePremium {
    private int id;
    private String nombre;

    public ClientePremium() {
    }

    public ClientePremium(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "ClientePremium{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
    // un monto fijo por buen cliente
    public double pagarMensualidad(float cuota, int meses, float bono){
        return (double)((cuota* (float)meses) - (bono*(float)meses ));

    }
}
