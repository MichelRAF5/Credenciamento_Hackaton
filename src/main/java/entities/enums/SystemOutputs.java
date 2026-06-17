package entities.enums;

public enum SystemOutputs {
    ERRO_LEITURA("Erro ao ler o arquivo."),
    ERRO_APROVADOS("Erro ao criar o arquivo de aprovados"),
    ERRO_PENDENCIAS("Erro ao criar o arquivo de pendencias");

    private String retorno;

    SystemOutputs(String retorno) {
        this.retorno= retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}
