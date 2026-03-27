package mx.pekesoft.dispositivos;

import mx.pekesoft.dispositivos.factory.Dispositivo;

public class SmartPhone implements Dispositivo {
    private String marca;
    private String modelo;
    private int horasBateria;
    private int almacenamientoGb;
    private int ram;
    private String marcaProcesador;
    private float frecuenciaProc;
    private String carrier; // Telcel, Movistar, ATT..

    public SmartPhone() {
    }

    public SmartPhone(String marca, String modelo, int horasBateria, int almacenamientoGb, int ram, String marcaProcesador, float frecuenciaProc, String carrier) {
        this.marca = marca;
        this.modelo = modelo;
        this.horasBateria = horasBateria;
        this.almacenamientoGb = almacenamientoGb;
        this.ram = ram;
        this.marcaProcesador = marcaProcesador;
        this.frecuenciaProc = frecuenciaProc;
        this.carrier = carrier;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getHorasBateria() {
        return horasBateria;
    }

    public void setHorasBateria(int horasBateria) {
        this.horasBateria = horasBateria;
    }

    public int getAlmacenamientoGb() {
        return almacenamientoGb;
    }

    public void setAlmacenamientoGb(int almacenamientoGb) {
        this.almacenamientoGb = almacenamientoGb;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getMarcaProcesador() {
        return marcaProcesador;
    }

    public void setMarcaProcesador(String marcaProcesador) {
        this.marcaProcesador = marcaProcesador;
    }

    public float getFrecuenciaProc() {
        return frecuenciaProc;
    }

    public void setFrecuenciaProc(float frecuenciaProc) {
        this.frecuenciaProc = frecuenciaProc;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    @Override
    public String toString() {
        return "SmartPhone{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", horasBateria=" + horasBateria +
                ", almacenamientoGb=" + almacenamientoGb +
                ", ram=" + ram +
                ", marcaProcesador='" + marcaProcesador + '\'' +
                ", frecuenciaProc=" + frecuenciaProc +
                ", carrier='" + carrier + '\'' +
                '}';
    }
}
