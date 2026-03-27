package mx.pekesoft.pro;

import mx.pekesoft.patito.clubdeportivo.Cliente;

public class ClienteAdapter implements ClienteInterface{
    private Cliente cliente;

    public ClienteAdapter() {
    }

    public ClienteAdapter(Cliente cliente) {
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "ClienteAdapter{" +
                "cliente=" + cliente +
                '}';
    }

    @Override
    public float pagar(int meses, float cuota, float bono, float penalizacion) {
        return cliente.pagarMensualidad(cuota,meses);
    }
}
