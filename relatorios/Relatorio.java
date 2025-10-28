package relatorios;

import src.Sistema;

public interface Relatorio {
    int getCodigo();

    void imprimir(Sistema sistema);
}
