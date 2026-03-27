package mx.pekesoft.pro;

import mx.pekesoft.patito.clubdeportivo.ClientePremium;

public class ClientePremiumAdapter implements ClienteInterface {
    private ClientePremium cliente;

    public ClientePremiumAdapter() {
    }

    public ClientePremiumAdapter(ClientePremium cliente) {
        this.cliente = cliente;
    }

    public ClientePremium getCliente() {
        return cliente;
    }

    public void setCliente(ClientePremium cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "ClientePremiumAdapter{" +
                "cliente=" + cliente +
                '}';
    }

    @Override
    public float pagar(int meses, float cuota, float bono, float penalizacion) {
        return (float)cliente.pagarMensualidad(cuota,meses,bono);
    }
}
