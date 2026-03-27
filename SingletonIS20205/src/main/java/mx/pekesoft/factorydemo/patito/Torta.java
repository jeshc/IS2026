package mx.pekesoft.factorydemo.patito;

import mx.pekesoft.factorydemo.pro.Snack;

public class Torta implements Snack {
    private String nombre;
    private boolean panBaggete;
    private boolean bolillo;
    private boolean rajas;
    private boolean queso;
    private boolean milanesa;
    private boolean salchicha;
    private boolean aguacate;
    private boolean jitomate;
    private boolean chorizo;
    private boolean huevo;
    private boolean cebolla;
    private boolean lechuga;
    private boolean friloitos;

    public Torta() {
    }

    public Torta(String nombre, boolean panBaggete, boolean bolillo, boolean rajas, boolean queso, boolean milanesa, boolean salchicha, boolean aguacate, boolean jitomate, boolean chorizo, boolean huevo, boolean cebolla, boolean lechuga, boolean friloitos) {
        this.nombre = nombre;
        this.panBaggete = panBaggete;
        this.bolillo = bolillo;
        this.rajas = rajas;
        this.queso = queso;
        this.milanesa = milanesa;
        this.salchicha = salchicha;
        this.aguacate = aguacate;
        this.jitomate = jitomate;
        this.chorizo = chorizo;
        this.huevo = huevo;
        this.cebolla = cebolla;
        this.lechuga = lechuga;
        this.friloitos = friloitos;
    }

    @Override
    public String toString() {
        return "Torta{" +
                "nombre='" + nombre + '\'' +
                ", panBaggete=" + panBaggete +
                ", bolillo=" + bolillo +
                ", rajas=" + rajas +
                ", queso=" + queso +
                ", milanesa=" + milanesa +
                ", salchicha=" + salchicha +
                ", aguacate=" + aguacate +
                ", jitomate=" + jitomate +
                ", chorizo=" + chorizo +
                ", huevo=" + huevo +
                ", cebolla=" + cebolla +
                ", lechuga=" + lechuga +
                ", friloitos=" + friloitos +
                '}';
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isPanBaggete() {
        return panBaggete;
    }

    public void setPanBaggete(boolean panBaggete) {
        this.panBaggete = panBaggete;
    }

    public boolean isBolillo() {
        return bolillo;
    }

    public void setBolillo(boolean bolillo) {
        this.bolillo = bolillo;
    }

    public boolean isRajas() {
        return rajas;
    }

    public void setRajas(boolean rajas) {
        this.rajas = rajas;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public boolean isMilanesa() {
        return milanesa;
    }

    public void setMilanesa(boolean milanesa) {
        this.milanesa = milanesa;
    }

    public boolean isSalchicha() {
        return salchicha;
    }

    public void setSalchicha(boolean salchicha) {
        this.salchicha = salchicha;
    }

    public boolean isAguacate() {
        return aguacate;
    }

    public void setAguacate(boolean aguacate) {
        this.aguacate = aguacate;
    }

    public boolean isJitomate() {
        return jitomate;
    }

    public void setJitomate(boolean jitomate) {
        this.jitomate = jitomate;
    }

    public boolean isChorizo() {
        return chorizo;
    }

    public void setChorizo(boolean chorizo) {
        this.chorizo = chorizo;
    }

    public boolean isHuevo() {
        return huevo;
    }

    public void setHuevo(boolean huevo) {
        this.huevo = huevo;
    }

    public boolean isCebolla() {
        return cebolla;
    }

    public void setCebolla(boolean cebolla) {
        this.cebolla = cebolla;
    }

    public boolean isLechuga() {
        return lechuga;
    }

    public void setLechuga(boolean lechuga) {
        this.lechuga = lechuga;
    }

    public boolean isFriloitos() {
        return friloitos;
    }

    public void setFriloitos(boolean friloitos) {
        this.friloitos = friloitos;
    }
}
