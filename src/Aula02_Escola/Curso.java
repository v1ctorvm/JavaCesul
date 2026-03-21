package Aula02_Escola;

public class Curso {
    public String nome;
    public String codigo;
    public int cargaHoraria;

    public void exibirInformacoes(){
        System.out.println("----- Informacoes Curso -----");
        System.out.println("Nome: " + nome);
        System.out.println("Codigo: " + codigo);
        System.out.println("Carga Horaria: " + cargaHoraria);
    }

    public Curso() {
        this.nome = "Unknown course name";
        this.codigo = "Unknown code";
        this.cargaHoraria = 0;
    }

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
