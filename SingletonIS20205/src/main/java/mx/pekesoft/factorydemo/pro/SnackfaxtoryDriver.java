package mx.pekesoft.factorydemo.pro;

public class SnackfaxtoryDriver {
    public static void main(String[] args) {
        System.out.println(SnackFactory.makeSnack(Snack.PIZZA_MARGARITA));
        System.out.printf("--.-.-.-.-.--.-.-.-");
        System.out.println(SnackFactory.makeSnack(Snack.TORTA_CUBANA));
        System.out.println(SnackFactory.makeSnack(Snack.TORTA_HUEVO));
    }
}
