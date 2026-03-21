package Aula02_Escola;

public class Matricula {
    public Aluno aluno;
    public Curso curso;
    public double nota;


    public Matricula() {
        this.aluno = null;
        this.curso = null;
        this.nota = -1; // em Double, reconhece como null
    }

    public Matricula(Aluno aluno, Curso curso) {
        this.aluno = aluno;
        this.curso = curso;
        this.nota = -1;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10){
            this.nota = nota;
        }else {
            System.out.println("Nota Invalida. Nao foi setado");
        }
    }

    public void exibirMatricula(){
        if (aluno != null){
            aluno.exibirInfo();
        }else {
            System.out.println("Aluno nao definido");
        }
        if (curso != null){
            System.out.println("Curso: " + curso.getNome() +
                    " | Código: " + curso.getCodigo());
        }else {
            System.out.println("Curso nao definido");
        }

        if (nota < 0){
            System.out.println("Nota nao atribuida");
        }else {
            System.out.println("Nota: " + nota);
        }
    }

}
