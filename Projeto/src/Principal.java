import Alunos.AlunosController;
import AvaliacaoFisica.AvaliacaoFisicaController;
import Equipamentos.EquipamentosController;
import Exercicios.ExerciciosController;
import Fichas.FichasController;
import Instrutores.InstrutoresController;
import Matricula.MatriculaController;
import Planos.PlanosController;
import Relatorios.RelatoriosController;
import com.mongodb.client.MongoDatabase;
import java.util.Scanner;

public class Principal {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Conexao c = new Conexao();
        MongoDatabase db = c.getDatabase();
        int opPrincipal = 0;

        do {
            limpar_terminal();
            System.out.println("========================================================");
            System.out.println("                    SISTEMA DA ACADEMIA                 ");
            System.out.println("========================================================");
            System.out.println(" 1 - Cadastros");
            System.out.println(" 2 - Processos de Negócio");
            System.out.println(" 3 - Relatórios Analíticos");
            System.out.println(" 0 - Sair do Sistema");
            System.out.println("========================================================");
            System.out.print("Escolha o módulo: ");
            opPrincipal = lerInteiro();

            switch (opPrincipal) {
                case 1: submenuCadastros(db); break;
                case 2: submenuNegocio(db); break;
                case 3: submenuRelatorios(db); break;
                case 0:  break;
                default: System.out.println("\nOpção inválida!"); pausar(); break;
            }

        } while (opPrincipal != 0);

        c.closeConnection();
    }

    private static void submenuCadastros(MongoDatabase db) {
        int op = 0;
        do {
            limpar_terminal();
            System.out.println("=== GESTÃO DE CADASTROS ===");
            System.out.println(" 1 - Alunos");
            System.out.println(" 2 - Instrutores");
            System.out.println(" 3 - Planos");
            System.out.println(" 4 - Equipamentos");
            System.out.println(" 5 - Exercícios");
            System.out.println(" 0 - Voltar ao Menu Principal");
            System.out.println("=====================================");
            System.out.print("Opção: ");
            op = lerInteiro();

            try {
                switch (op) {
                    case 1: menuCrudGenerico("Alunos", db); break;
                    case 2: menuCrudGenerico("Instrutores", db); break;
                    case 3: menuCrudGenerico("Planos", db); break;
                    case 4: menuCrudGenerico("Equipamentos", db); break;
                    case 5: menuCrudGenerico("Exercicios", db); break;
                    case 0: break;
                    default: System.out.println("Opção inválida!"); pausar(); break;
                }
            } catch (Exception erro) {
                System.out.println(erro.getMessage());
                pausar();
            }
        } while (op != 0);
    }

    private static void menuCrudGenerico(String entidade, MongoDatabase db) {
        int acao = 0;
        do {
            limpar_terminal();
            System.out.println("=== " + entidade.toUpperCase() + " ===");
            System.out.println(" 1 - Cadastrar " + entidade);
            System.out.println(" 2 - Listar " + entidade);
            System.out.println(" 3 - Alterar " + entidade);
            System.out.println(" 4 - Remover " + entidade);
            System.out.println(" 0 - Voltar");
            System.out.println("=========================================");
            System.out.print("Opção: ");
            acao = lerInteiro();

            if (acao == 0) break;

            try {
                switch (entidade) {
                    case "Alunos":
                        AlunosController ac = new AlunosController();
                        if (acao == 1) ac.createAluno(db);
                        else if (acao == 2) ac.listarAlunos(db);
                        else if (acao == 3) ac.alterarAluno(db);
                        else if (acao == 4) ac.removerAluno(db);
                        break;
                    case "Instrutores":
                        InstrutoresController ic = new InstrutoresController();
                        if (acao == 1) ic.createInstrutor(db);
                        else if (acao == 2) ic.listarInstrutores(db);
                        else if (acao == 3) ic.alterarInstrutor(db);
                        else if (acao == 4) ic.removerInstrutor(db);
                        break;
                    case "Planos":
                        PlanosController pc = new PlanosController();
                        if (acao == 1) pc.createPlano(db);
                        else if (acao == 2) pc.listarPlanos(db);
                        else if (acao == 3) pc.alterarPlano(db);
                        else if (acao == 4) pc.removerPlano(db);
                        break;
                    case "Equipamentos":
                        EquipamentosController ec = new EquipamentosController();
                        if (acao == 1) ec.createEquipamento(db);
                        else if (acao == 2) ec.listarEquipamentos(db);
                        else if (acao == 3) ec.alterarEquipamento(db);
                        else if (acao == 4) ec.removerEquipamento(db);
                        break;
                    case "Exercicios":
                        ExerciciosController exc = new ExerciciosController();
                        if (acao == 1) exc.createExercicio(db);
                        else if (acao == 2) exc.listarExercicios(db);
                        else if (acao == 3) exc.alterarExercicio(db);
                        else if (acao == 4) exc.removerExercicio(db);
                        break;
                }
            } catch (Exception erro) {
                System.out.println(erro.getMessage());
            }
            pausar();
        } while (acao != 0);
    }

    private static void submenuNegocio(MongoDatabase db) {
        int op = 0;
        do {
            limpar_terminal();
            System.out.println("=== PROCESSOS DE NEGÓCIO ===");
            System.out.println(" 1 - Realizar Matrícula em Plano");
            System.out.println(" 2 - Listar Matrículas");
            System.out.println(" 3 - Cancelar Matrícula");
            System.out.println(" 4 - Registrar Avaliação Física");
            System.out.println(" 5 - Listar Avaliações Físicas");
            System.out.println(" 6 - Criar Ficha de Treino");
            System.out.println(" 7 - Listar Fichas de Treino");
            System.out.println(" 0 - Voltar ao Menu Principal");
            System.out.println("=======================================");
            System.out.print("Opção: ");
            op = lerInteiro();

            try {
                switch (op) {
                    case 1: new MatriculaController().matricularAluno(db); pausar(); break;
                    case 2: new MatriculaController().listarMatriculas(db); pausar(); break;
                    case 3: new MatriculaController().cancelarMatricula(db); pausar(); break;
                    case 4: new AvaliacaoFisicaController().registrarAvaliacao(db); pausar(); break;
                    case 5: new AvaliacaoFisicaController().listarAvaliacoes(db); pausar(); break;
                    case 6: new FichasController().prescreverFicha(db); pausar(); break;
                    case 7: new FichasController().listarFichas(db); pausar(); break;
                    case 0: break;
                    default: System.out.println("Opção inválida!"); pausar(); break;
                }
            } catch (Exception erro) {
                System.out.println(erro.getMessage());
                pausar();
            }
        } while (op != 0);
    }

    private static void submenuRelatorios(MongoDatabase db) {
        int op = 0;
        do {
            limpar_terminal();
            System.out.println("=== RELATÓRIOS ANALÍTICOS ===");
            System.out.println(" 1 - Ficha de Treino do Aluno");
            System.out.println(" 2 - Faturamento por Plano");
            System.out.println(" 3 - Evolução Física e IMC");
            System.out.println(" 0 - Voltar ao Menu Principal");
            System.out.println("===================================");
            System.out.print("Opção: ");
            op = lerInteiro();

            try {
                RelatoriosController rc = new RelatoriosController();
                switch (op) {
                    case 1: rc.executarRelatorioFicha(db); pausar(); break;
                    case 2: rc.executarRelatorioFaturamento(db); pausar(); break;
                    case 3: rc.executarRelatorioEvolucao(db); pausar(); break;
                    case 0: break;
                    default: System.out.println("Opção inválida!"); pausar(); break;
                }
            } catch (Exception erro) {
                System.out.println(erro.getMessage());
                pausar();
            }
        } while (op != 0);
    }

    private static void pausar() {
        System.out.print("\nEnter para continuar...");
        input.nextLine();
    }

    private static int lerInteiro() {
        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void limpar_terminal() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 40; i++) {
                System.out.println();
            }
        }
    }
}