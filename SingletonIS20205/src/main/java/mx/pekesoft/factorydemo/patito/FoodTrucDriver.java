package mx.pekesoft.factorydemo.patito;

import java.util.Scanner;

public class FoodTrucDriver {
    public static void main(String[] args) {
        FoodTruck foodTruck = new FoodTruck();
        foodTruck.menu();
        Scanner teclado = new Scanner(System.in);
        int opcion = teclado.nextInt();

        switch (opcion){
            case 1:
                Pizza margarita = new Pizza(true,true,false,false, false, false,false,true);
                System.out.println(margarita);
                break;
            case 2:
                Pizza hawai = new Pizza(true, true, false, true, true, false, false, false);
                System.out.println(hawai);
                break;
            case 3:
                Hamburgueza sencilla = new Hamburgueza("Sencilla", false, true, true, false, true, true, true, true,true,false,false);
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                Torta deHuevo = new Torta("De huevo", false, true, false, false, false, false,true, true,   false, true, true, true, true );
                System.out.println(deHuevo);
                break;
            case 8:
                Torta cudana = new Torta("Cubana",true,true,true,true,true,true,true,true,true,true,true,true,true);
                System.out.println(cudana);
                break;
            case 9:
                break;
            case 10:
                break;
            default:
                System.out.println("Ese platillo no lo tenemos!!!");

        }
    }
}
