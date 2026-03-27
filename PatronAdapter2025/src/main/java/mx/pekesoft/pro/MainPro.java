package mx.pekesoft.pro;

import mx.pekesoft.patito.clubdeportivo.Cliente;
import mx.pekesoft.patito.clubdeportivo.ClienteMoroso;

public class MainPro {
    public static void main(String[] args) {
        float cuota = 500;
        float bono = 50;
        float penalty = 15;
        ClienteInterface[] cartera ={
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteMorosoAdapter(new ClienteMoroso(2,"Juan")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez")),
                new ClienteAdapter(new Cliente(1,"Jose","Perez"))

        };
        for(ClienteInterface cliente : cartera){
            System.out.println("" + cliente.pagar(1,cuota,bono,penalty));
        }
    }
}
