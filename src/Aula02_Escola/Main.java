package Aula02_Escola;


// - Cadastrar aluno (Aluno Classe) ✅
// - Cadastrar curso (Curso classe)✅
// - Matricular aluno no curso (Matricula Classe)✅
// - Remover matricula de aluno (Escola classe)✅
// - Listar alunos por curso✅
// - Atribuir nota à matricula✅
// - Calcular media de notas por curso✅
// - Buscar aluno por nome✅
// - Listar cursos com média acima de tal valor✅
// - Exibir ranking de alunos✅
// - Relatorio geral✅

import java.util.Scanner;

public class Main {
    static void main() {

        Scanner sc = new Scanner(System.in);
        EscolaService sistemaEscola = new EscolaService();

        int opcao;

        do {
            System.out.println("""
                    \nSistema de Gerenciamento Escolar
                    1 - Cadastrar Aluno
                    2 - Cadastrar Curso
                    3 - Matricular aluno em curso
                    4 - Remover Matricula do aluno
                    5 - Listar alunos por curso
                    6 - Atribuir nota à matricula
                    7 - Calcular media de notas por curso
                    8 - Buscar aluno por nome
                    9 - Listar cursos com media acima de X valor
                    10 - Exibir ranking de alunos
                    11 - Relatorio geral
                    0 - Sair""");

            System.out.print("Digite sua escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: {
                    System.out.print("Digite o nome do Aluno: ");
                    String nomeAluno = sc.nextLine();
                    System.out.print("Digite a matricula do Aluno:");
                    String matriculaAluno = sc.nextLine();
                    sistemaEscola.cadastrarAluno(new Aluno(nomeAluno, matriculaAluno));
                    break;
                }
                case 2: {
                    System.out.print("Digite o nome do Curso: ");
                    String nomeCurso = sc.nextLine();
                    System.out.print("Digite o código do Curso:");
                    String codigoCurso = sc.nextLine();
                    System.out.print("Digite a carga horária do Curso:");
                    int cargaHoraria = sc.nextInt();
                    sistemaEscola.cadastrarCurso(new Curso(nomeCurso, codigoCurso, cargaHoraria));
                    break;
                }
                case 3: {
                    //Matricular aluno em curso
                    if (sistemaEscola.alunos.isEmpty() || sistemaEscola.cursos.isEmpty()) {
                        System.out.println("Necessario ter alunos e cursos cadastrados");
                    } else {
                        System.out.println("Alunos disponiveis: ");
                        for (int i = 0; i < sistemaEscola.alunos.size(); i++) {
                            System.out.println(i + " - " + sistemaEscola.alunos.get(i).getName());
                        }
                        System.out.println("Escolha o aluno por indice: ");
                        int indiceAluno = sc.nextInt();
                        sc.nextLine();

                        System.out.println("-=-=-=-=-=-=-=-==-=-=-=-=-=-==-=-=--=");
                        System.out.println("Cursos disponiveis: ");
                        for (int i = 0; i < sistemaEscola.cursos.size(); i++) {
                            System.out.println(i + " - " + sistemaEscola.cursos.get(i).getNome());
                        }
                        System.out.println("Escolha o curso por indice: ");
                        int indiceCurso = sc.nextInt();
                        sc.nextLine();

                        Matricula matricula = new Matricula(sistemaEscola.alunos.get(indiceAluno), sistemaEscola.cursos.get(indiceCurso));
                        sistemaEscola.cadastrarMatricula(matricula);
                    }
                    break;
                }
                case 4: {
                    // 4 - Remover Matricula do aluno
                    System.out.println("Digite o código da Matricula: ");
                    String matricula = sc.nextLine();
                    System.out.println("Digite o código do Curso: ");
                    String curso = sc.nextLine();
                    sistemaEscola.removerAluno(matricula, curso);
                    break;
                }
                case 5: {
                    //5 - Listar alunos por curso
                    System.out.println("Digite o codigo do curso: ");
                    String codigoCurso = sc.nextLine();
                    sistemaEscola.listarAlunosPorCurso(codigoCurso);
                    break;
                }
                case 6: {
                    //  6 - Atribuir nota à matricula
                    System.out.println("Digite o codigo da matricula: ");
                    String codigoMatricula = sc.nextLine();
                    System.out.println("Digite o codigo do curso: ");
                    String codigoCurso = sc.nextLine();
                    System.out.println("Digite a nota do aluno: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();
                    sistemaEscola.atribuirNota(codigoMatricula,nota,codigoCurso);
                    break;
                }
                case 7: {
                    System.out.println("Digite o codigo do curso: ");
                    String codigoCurso = sc.nextLine();
                    sistemaEscola.calcularMediaDeNotasPorCurso(codigoCurso);
                    break;
                }
                case 8: {
                    // 8 - Buscar aluno por nome
                    System.out.println("Digite o nome do aluno: ");
                    String nome = sc.nextLine();
                    sistemaEscola.buscarAlunoPorNome(nome);
                    break;
                }
                case 9: {
                    // 9 - Listar cursos com media acima de X valor
                    System.out.println("Digite a media do curso: ");
                    double media = sc.nextDouble();
                    sc.nextLine();
                    sistemaEscola.listarCursoComMediaAcima(media);
                    break;
                }
                case 10: {
                    // 10 - Exibir ranking de alunos
                    sistemaEscola.rankingAlunos();
                    break;
                }
                case 11 : {
                    sistemaEscola.relatorioGeral();
                    break;
                }
            }
        } while (opcao != 0);

    }
}
