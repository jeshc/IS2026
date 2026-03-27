package mx.pekesoft.dispositivos.factory;

public class DriverFactory {
    public static void main(String[] args) {
        System.out.println(DispositivoFactory.getDispositivo(Dispositivo.IPHONE16_PRO_MAX));
        System.out.println(DispositivoFactory.getDispositivo(Dispositivo.TABLET_PATITO));

    }
}
