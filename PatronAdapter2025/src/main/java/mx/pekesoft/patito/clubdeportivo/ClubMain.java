package mx.pekesoft.patito.clubdeportivo;

public class ClubMain {
    public static void main(String[] args) {
        Cliente cl1 = new Cliente(1,"Jose","Perez");
        float cuota = 500;
        float bono = 50;
        float penalty = 15;

        System.out.println(cl1.pagarMensualidad(cuota,2));
        ClienteMoroso CM1 = new ClienteMoroso(2,"Juan");
        System.out.println(CM1.pagarMensualidad(2,500, 15));
        Object[] cartera = new Object[6];
        cartera[0] = new Cliente(1,"Jose","Perez");
        cartera[1] = new ClienteMoroso(2,"Juan");
        cartera[2] = new ClientePremium(1,"Jesús");
        cartera[3] = new Cliente(1,"maria","h");
        cartera[4] = new Cliente(1,"diana","g");
        cartera[5] = new ClienteMoroso(2,"Diego");
        for (Object cliente : cartera){
            System.out.println(cliente.getClass().getSimpleName());
            if(cliente.getClass().getSimpleName().equals("Cliente")){
                System.out.println(" en normal");
                System.out.println(((Cliente)cliente).pagarMensualidad( cuota,1));
            }
            if(cliente.getClass().getSimpleName().equals("ClienteMoroso")){
                System.out.println(" en moroso");
                System.out.println(((ClienteMoroso)cliente).pagarMensualidad( cuota,1, penalty));
            }
            if(cliente.getClass().getSimpleName().equals("ClientePremium")){
                System.out.println(" en prem");
                System.out.println(((ClientePremium)cliente).pagarMensualidad( cuota,1,bono));
            }

        }

    }
}
