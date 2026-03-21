package Aula02_Escola;

public class Aluno {
    public String name;
    public String matricula;

    public Aluno(){
        this.name = "Unknown name";
        this.matricula = "Unknown matricula";

    }

    public Aluno(String nome,String matricula){
        this.name = nome;
        this.matricula = matricula;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void exibirInfo() {
        System.out.println("Nome:" + name +
                " | Matricula: " + matricula);
    }

}

