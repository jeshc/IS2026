package mx.pekesoft.patito.clubdeportivo;

public class ClienteMoroso {
    private int id;
    private String nombre;

    public ClienteMoroso() {
    }

    public ClienteMoroso(int id, String nombre) {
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
        return "ClienteMoroso{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    // comisiones un porcentaje de 1 a 100
    public double pagarMensualidad(float cuota, int meses, float comision){
        return (double)((cuota* (float)meses) * (1.0 + comision/100));

    }
}
