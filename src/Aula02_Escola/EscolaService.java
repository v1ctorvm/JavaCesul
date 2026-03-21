package Aula02_Escola;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EscolaService {
    public ArrayList<Aluno> alunos;
    public ArrayList<Curso> cursos;
    public ArrayList<Matricula> matriculas;

    public EscolaService() {
        alunos = new ArrayList<>();
        cursos = new ArrayList<>();
        matriculas = new ArrayList<>();
    }

    public void cadastrarAluno(Aluno aluno) {

        for (Aluno a : alunos) {
            if (a.matricula.equals(aluno.matricula)) {
                System.out.println("Matricula já existente no banco de dados");
                return;
            }
        }
        alunos.add(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void cadastrarCurso(Curso curso) {
        for (Curso c : cursos) {
            if (c.codigo.equals(curso.codigo)) {
                System.out.println("Codigo curso já existente no banco de dados");
                return;
            }
        }
        cursos.add(curso);
        System.out.println("Curso adicionado com sucesso!");
    }

    public void cadastrarMatricula(Matricula matricula) {

        for (Matricula m : matriculas) {
            if (m.aluno.matricula.equals(matricula.aluno.matricula) && m.curso.codigo.equals(matricula.curso.codigo)) {
                System.out.println("Já existe essa matricula");
                return;
            }
        }
        matriculas.add(matricula);
        System.out.println("Matricula realizada com sucesso!");

    }

    public void removerAluno(String matricula, String codigoCurso) {
        boolean isRemovido = false;
        for (int i = 0; i > matriculas.size(); i++) {
            Matricula m = matriculas.get(i);
            if (m.aluno.matricula.equals(matricula) && m.curso.codigo.equals(codigoCurso)) {
                matriculas.remove(i);
                System.out.println("Matricula removida comsucesso!");
                isRemovido = true;
                break;
            }
        }

        if (!isRemovido) {
            System.out.println("Item não encontrado");
        }
    }

    public void listarAlunosPorCurso(String codigoCurso) {
        if (matriculas == null) {
            System.out.println("Nenhum aluno econtrado na lista");
            return;
        }

        boolean temOCurso = false;

        for (Matricula m : matriculas) {
            if (m.curso.codigo.equals(codigoCurso)) {
                System.out.println("Aluno: " + m.aluno.name);
                temOCurso = true;
            }
        }

        if (!temOCurso) {
            System.out.println("Nenhum aluno ou curso encontrado pelo código enviado");
        }
    }

    public void calcularMediaDeNotasPorCurso(String codigoCurso) {

        double soma = 0;
        int quantidade = 0;

        for (Matricula m : matriculas) {
            if (m.curso.codigo.equals(codigoCurso) && m.nota > 0) {
                soma = m.nota;
                quantidade++;
            }
        }

        if (quantidade == 0) {
            System.out.println("Nenhuma nota para calcular");
        } else {
            double media = soma / quantidade;
            System.out.println("Media é: " + media);
        }

    }

    // Atribuir nota a uma matricula especifica
    // Regra: Nota deve ser entre 0 e 10
    public void atribuirNota(String codigoMatricula, double nota, String codigoCurso) {

        boolean encontrado = false;

        for (Matricula m : matriculas) {
            if (m.curso.getCodigo().equalsIgnoreCase(codigoCurso) && m.aluno.matricula.equalsIgnoreCase(codigoMatricula)) {
                m.setNota(nota);
                System.out.println("Nota atribuída");
                encontrado = true;
                break;
            }

        }

        if (!encontrado) {
            System.out.println("Matricula nao encontrada");
        }

    }

    // Buscar alunos por nome, case insensitive
    public void buscarAlunoPorNome(String nomeBusca) {

        if (nomeBusca == null && nomeBusca.isBlank()) {
            System.out.println("Nome em branco");
            return;
        }

        boolean encontrou = false;

        System.out.println("Resultados da busca por: " + nomeBusca);
        for (Aluno a : alunos) {
            if (a.name.toLowerCase().contains(nomeBusca.toLowerCase())) {
                a.exibirInfo();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum aluno encontrado");
        }

    }

    public void rankingAlunos() {
        ArrayList<AlunoMedia> ranking = new ArrayList<>();

        for (Aluno a : alunos) {

            int cont = 0;
            double soma = 0;

            for (Matricula m : matriculas) {
                if (m.aluno.matricula.equals(a.matricula) && m.nota >= 0) {
                    soma += m.nota;
                    cont++;
                }
            }

            if (cont > 0) {
                double media = soma / cont;
                ranking.add(new AlunoMedia(a, media));
            }
        }

        Collections.sort(ranking, new Comparator<AlunoMedia>() {
            @Override
            public int compare(AlunoMedia o1, AlunoMedia o2) {

                if (o1.nota < o2.nota) return 1;
                if (o1.nota > o2.nota) return -1;
                return 0;
            }
        });

        System.out.println("Rank de Alunos por media");
        for (AlunoMedia am : ranking){
            am.aluno.exibirInfo();
            System.out.println("Nota: " + am.nota);
        }

    }

    public void relatorioGeral(){
        System.out.println("Relatorio geral do sistema");
        System.out.println("Total de alunos: " + alunos.size());
        System.out.println("Total de cursos: " + cursos.size());
        System.out.println("Total de matriculas: " + matriculas.size());

        double soma = 0;
        int cont = 0;
        for (Matricula m : matriculas){
            if (m.nota >= 0){
                soma += m.nota;
                cont++;
            }
        }
        if (cont > 0){
            System.out.println("Media" + soma / cont);
        } else {
            System.out.println("Nenhuma nota atribuuida");
        }

    }

    public void listarCursoComMediaAcima(Double media){
        // Listar todos os cursos
        // Verificar se media entra na media passadaa

        List<CursoMedia> cursosComMediaAcima = new ArrayList<>();

        for (Curso c : cursos){

            int count = 0;
            double notasCurso = 0;

            for (Matricula m : matriculas){
                if (m.curso.getCodigo().equals(c.getCodigo()) && m.nota >= 0){
                    count ++;
                    notasCurso += m.nota;
                }
            }

            if (count > 0){
                double mediaCurso = notasCurso / count;
                cursosComMediaAcima.add(new CursoMedia(c,mediaCurso));
            }else {
                System.out.println("Nenhuma nota");
            }

            for (CursoMedia cm : cursosComMediaAcima){
                if (cm.media >= media){
                    c.exibirInformacoes();
                    System.out.println("Media: " + cm.media);
                }
            }

        }



    }

    class AlunoMedia {
        public Aluno aluno;
        public double nota;

        public AlunoMedia(Aluno aluno, double media) {
            this.aluno = aluno;
            this.nota = media;
        }
    }

    class CursoMedia{
        public Curso curso;
        public double media;

        public CursoMedia(Curso curso, double media) {
            this.curso = curso;
            this.media = media;
        }
    }

}
