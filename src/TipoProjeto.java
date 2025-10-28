package src;
public enum TipoProjeto {

    PROJETO_PUBLICO("Projeto Público"),
    PROJETO_PRIVADO("Projeto Privado");

    private String denominacao;

    private TipoProjeto(String denominacao) {
        this.denominacao = denominacao;
    }

    @Override
    public String toString() {
        return denominacao;
    }
}
