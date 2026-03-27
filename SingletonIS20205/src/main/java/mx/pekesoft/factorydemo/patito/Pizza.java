package mx.pekesoft.factorydemo.patito;

import mx.pekesoft.factorydemo.pro.Snack;

public class Pizza implements Snack {
    private String nombre;
    private boolean queso;
    private boolean salsaTomate;
    private boolean paperoni;
    private boolean pinia;
    private boolean jamon;
    private boolean champis;
    private boolean rajas;
    private boolean albahaca;

    public Pizza() {
    }

    public Pizza(boolean queso, boolean salsaTomate, boolean paperoni, boolean pinia, boolean jamon, boolean champis, boolean rajas, boolean albahaca) {
        this.queso = queso;
        this.salsaTomate = salsaTomate;
        this.paperoni = paperoni;
        this.pinia = pinia;
        this.jamon = jamon;
        this.champis = champis;
        this.rajas = rajas;
        this.albahaca = albahaca;
    }

    public Pizza(String nombre, boolean queso, boolean salsaTomate, boolean paperoni, boolean pinia, boolean jamon, boolean champis, boolean rajas, boolean albahaca) {
        this.nombre = nombre;
        this.queso = queso;
        this.salsaTomate = salsaTomate;
        this.paperoni = paperoni;
        this.pinia = pinia;
        this.jamon = jamon;
        this.champis = champis;
        this.rajas = rajas;
        this.albahaca = albahaca;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public boolean isSalsaTomate() {
        return salsaTomate;
    }

    public void setSalsaTomate(boolean salsaTomate) {
        this.salsaTomate = salsaTomate;
    }

    public boolean isPaperoni() {
        return paperoni;
    }

    public void setPaperoni(boolean paperoni) {
        this.paperoni = paperoni;
    }

    public boolean isPinia() {
        return pinia;
    }

    public void setPinia(boolean pinia) {
        this.pinia = pinia;
    }

    public boolean isJamon() {
        return jamon;
    }

    public void setJamon(boolean jamon) {
        this.jamon = jamon;
    }

    public boolean isChampis() {
        return champis;
    }

    public void setChampis(boolean champis) {
        this.champis = champis;
    }

    public boolean isRajas() {
        return rajas;
    }

    public void setRajas(boolean rajas) {
        this.rajas = rajas;
    }

    public boolean isAlbahaca() {
        return albahaca;
    }

    public void setAlbahaca(boolean albahaca) {
        this.albahaca = albahaca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "queso=" + queso +
                ", salsaTomate=" + salsaTomate +
                ", paperoni=" + paperoni +
                ", pinia=" + pinia +
                ", jamon=" + jamon +
                ", champis=" + champis +
                ", rajas=" + rajas +
                ", albahaca=" + albahaca +
                '}';
    }
}
