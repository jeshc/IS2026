package mx.pekesoft.pro;

import mx.pekesoft.patito.clubdeportivo.ClienteMoroso;

public class ClienteMorosoAdapter implements ClienteInterface{
    private ClienteMoroso cliente;

    public ClienteMorosoAdapter() {
    }

    public ClienteMorosoAdapter(ClienteMoroso cliente) {
        this.cliente = cliente;
    }

    public ClienteMoroso getCliente() {
        return cliente;
    }

    public void setCliente(ClienteMoroso cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "ClienteMorosoAdapter{" +
                "cliente=" + cliente +
                '}';
    }

    @Override
    public float pagar(int meses, float cuota, float bono, float penalizacion) {
        return (float)cliente.pagarMensualidad(cuota,meses,penalizacion);
    }
}
