package mx.pekesoft.dispositivos.factory;

import mx.pekesoft.dispositivos.Laptop;
import mx.pekesoft.dispositivos.SmartPhone;
import mx.pekesoft.dispositivos.Tablet;

public class DispositivoFactory {
    public static Dispositivo getDispositivo(int idDispositivo){
        switch (idDispositivo){
            case Dispositivo.LAP_LENOVO_BASICA:
                return new Laptop("Lenovo", "Patito", 2, 256, 8,"AMD",1.0f);

            case Dispositivo.LAP_GAMER_ACER:
               return new Laptop("acer","GM2000", 24, 2000,128,"Intel i9", 4.3f);

            case Dispositivo.TABLET_PATITO:
                return new Tablet("Aoi", "Patito", 2,16,4,"smrtDragon",1.1f);

            case Dispositivo.IPHONE16_PRO_MAX:
                return  new SmartPhone("Apple","PRO MAX",24, 256, 32, "Apple M1", 3.8f, "Telcel");

            default:
                System.out.println("Ese dispositivo no lo lo manejo joven");

        }
        return null;
    }
}
