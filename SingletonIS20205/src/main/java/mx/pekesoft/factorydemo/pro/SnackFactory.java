package mx.pekesoft.factorydemo.pro;

import mx.pekesoft.factorydemo.patito.Hamburgueza;
import mx.pekesoft.factorydemo.patito.Pizza;
import mx.pekesoft.factorydemo.patito.Torta;

public class SnackFactory implements Snack{

    public static Snack makeSnack(int snackId){
        switch (snackId){
            case Snack.PIZZA_MARGARITA:
                return new Pizza(true,true,false,false, false, false,false,true);
            case Snack.PIZZA_HAWAIANA:
                return new Pizza(true, true, false, true, true, false, false, false);
            case Snack.HAMBURGUESA_SENCILLA:
                return new Hamburgueza("Sencilla", false, true, true, false, true, true, true, true,true,false,false);

            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case Snack.TORTA_HUEVO:
                return new Torta("De huevo", false, true, false, false, false, false,true, true,   false, true, true, true, true );

            case Snack.TORTA_CUBANA:
                return new Torta("Cubana",true,true,true,true,true,true,true,true,true,true,true,true,true);

            case 9:
                break;
            case 10:
                break;
            default:
                System.out.println("Ese platillo no lo tenemos!!!");

        }
        return null;
    }

}
