package model.entities;

public class Multifuncional implements Impressora{

    @Override
    public String imprimir() {
        return "Imprimindo...";
    }

    @Override
    public String digitalizar() {
        return "Digitalizando...";
    }
}
