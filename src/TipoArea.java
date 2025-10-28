package src;
public enum TipoArea {
    AREA_RURAL("Área Rural"),
    AREA_URBANA("Área Urbana");

    private String denominacao;

    private TipoArea(String denominacao) { // Este contrutor deve ter o exato mesmo nome do enum
        this.denominacao = denominacao;
    }

    @Override
    public String toString() {
        return denominacao;
    }

}
