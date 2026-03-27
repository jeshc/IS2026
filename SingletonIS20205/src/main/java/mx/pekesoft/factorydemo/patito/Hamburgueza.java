package mx.pekesoft.factorydemo.patito;

import mx.pekesoft.factorydemo.pro.Snack;

public class Hamburgueza implements Snack {
    private String nombre;
    private boolean panBrioche;
    private boolean panNormal;
    private boolean carneRes;
    private boolean tocino;
    private boolean queso;
    private boolean lechuga;
    private boolean jitomate;
    private boolean cebolla;
    private boolean aderezo;
    private boolean pinia;
    private boolean carnePolllo;

    public Hamburgueza() {
    }

    public Hamburgueza(String nombre, boolean panBrioche, boolean panNormal, boolean carneRes, boolean tocino, boolean queso, boolean lechuga, boolean jitomate, boolean cebolla, boolean aderezo, boolean pinia, boolean carnePolllo) {
        this.nombre = nombre;
        this.panBrioche = panBrioche;
        this.panNormal = panNormal;
        this.carneRes = carneRes;
        this.tocino = tocino;
        this.queso = queso;
        this.lechuga = lechuga;
        this.jitomate = jitomate;
        this.cebolla = cebolla;
        this.aderezo = aderezo;
        this.pinia = pinia;
        this.carnePolllo = carnePolllo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isPanBrioche() {
        return panBrioche;
    }

    public void setPanBrioche(boolean panBrioche) {
        this.panBrioche = panBrioche;
    }

    public boolean isPanNormal() {
        return panNormal;
    }

    public void setPanNormal(boolean panNormal) {
        this.panNormal = panNormal;
    }

    public boolean isCarneRes() {
        return carneRes;
    }

    public void setCarneRes(boolean carneRes) {
        this.carneRes = carneRes;
    }

    public boolean isTocino() {
        return tocino;
    }

    public void setTocino(boolean tocino) {
        this.tocino = tocino;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public boolean isLechuga() {
        return lechuga;
    }

    public void setLechuga(boolean lechuga) {
        this.lechuga = lechuga;
    }

    public boolean isJitomate() {
        return jitomate;
    }

    public void setJitomate(boolean jitomate) {
        this.jitomate = jitomate;
    }

    public boolean isCebolla() {
        return cebolla;
    }

    public void setCebolla(boolean cebolla) {
        this.cebolla = cebolla;
    }

    public boolean isAderezo() {
        return aderezo;
    }

    public void setAderezo(boolean aderezo) {
        this.aderezo = aderezo;
    }

    public boolean isPinia() {
        return pinia;
    }

    public void setPinia(boolean pinia) {
        this.pinia = pinia;
    }

    public boolean isCarnePolllo() {
        return carnePolllo;
    }

    public void setCarnePolllo(boolean carnePolllo) {
        this.carnePolllo = carnePolllo;
    }

    @Override
    public String toString() {
        return "Hamburgueza{" +
                "nombre='" + nombre + '\'' +
                ", panBrioche=" + panBrioche +
                ", panNormal=" + panNormal +
                ", carneRes=" + carneRes +
                ", tocino=" + tocino +
                ", queso=" + queso +
                ", lechuga=" + lechuga +
                ", jitomate=" + jitomate +
                ", cebolla=" + cebolla +
                ", aderezo=" + aderezo +
                ", pinia=" + pinia +
                ", carnePolllo=" + carnePolllo +
                '}';
    }
}
