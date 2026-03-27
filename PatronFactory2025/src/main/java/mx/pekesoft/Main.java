package mx.pekesoft;

import mx.pekesoft.dispositivos.Laptop;
import mx.pekesoft.dispositivos.SmartPhone;
import mx.pekesoft.dispositivos.Tablet;
import mx.pekesoft.dispositivos.TiendaDispositivos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tienda en línea:\n\n");
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        TiendaDispositivos td= new TiendaDispositivos();
        td.menu();
        opcion = teclado.nextInt();

        switch (opcion){
            case 1:
                Laptop lenovo = new Laptop("Lenovo", "Patito", 2, 256, 8,"AMD",1.0f);
                System.out.println(lenovo);
                break;
            case 2:
                Laptop gamer = new Laptop("acer","GM2000", 24, 2000,128,"Intel i9", 4.3f);
                System.out.println(gamer);
                break;

            case 4:
                Tablet patito = new Tablet("Aoi", "Patito", 2,16,4,"smrtDragon",1.1f);
                System.out.println(patito);
                break;

            case 7:
                SmartPhone iphone = new SmartPhone("Apple","PRO MAX",24, 256, 32, "Apple M1", 3.8f, "Telcel");
                System.out.println(iphone);
                break;
            default:
                System.out.println("Ese dispositivo no lo lo manejo joven");

        }

    }
}