//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.ArrayList;

public class Main {
    private static ArrayList<Aluno> listaAlunos = new ArrayList();
    private static ArrayList<Turma> listaTurmas = new ArrayList();

    public static void main(String[] args) {
        menuPrincipal();
    }

    public static void menuPrincipal() {
        System.out.println("\n==== Secretaria ====");
        System.out.println("1 - Alunos");
        System.out.println("2 - Turmas");
        System.out.println("3 - Sair");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                menuAlunos();
                break;
            case "2":
                menuTurmas();
                break;
            case "3":
                System.out.println("Até breve...");
                System.exit(0);
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuPrincipal();
        }

    }




    private static void menuTurmas() {
        System.out.println("\n==== Turmas ====");
        System.out.println("1 - Listar Turmas");
        System.out.println("2 - Cadastrar Turma");
        System.out.println("3 - Atualizar Turma");
        System.out.println("4 - Excluir Turma");
        System.out.println("5 - Voltar ao menu principal");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                listarTurmas();
                menuTurmas();
                break;
            case "2":
                cadastrarTurma();
                menuTurmas();
                break;
            case "3":
                atualizarTurma();
                menuTurmas();
                break;
            case "4":
                excluirTurma();
                menuTurmas();
                break;
            case "5":
                menuPrincipal();
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuTurmas();
        }

    }

    private static void menuAlunos() {
        System.out.println("\n==== Alunos ====");
        System.out.println("1 - Listar Alunos");
        System.out.println("2 - Cadastrar Aluno");
        System.out.println("3 - Atualizar Aluno");
        System.out.println("4 - Excluir Aluno");
        System.out.println("5 - Voltar ao menu principal");
        switch (Leitura.dados("Digite a opção desejada: ")) {
            case "1":
                listarAlunos();
                menuAlunos();
                break;
            case "2":
                cadastrarAluno();
                break;
            case "3":
                atualizarAluno();
                break;
            case "4":
                excluirAluno();
                break;
            case "5":
                menuPrincipal();
                break;
            default:
                System.out.println("Opção inválida! Tente novamente");
                menuAlunos();
        }

    }

    private static void excluirAluno() {

        if(listaAlunos.isEmpty()){
            System.out.println("Não há alunos cadastrados!");
            menuAlunos();
        }
        else{
            listarAlunos();
            int idexcluir =Integer.parseInt(Leitura.dados("Digite o número do aluno"));
            idexcluir= idexcluir -1;
            listaAlunos.remove(idexcluir);
            System.out.println("Aluno excluido com sucesso!");
            menuAlunos();
        }
    }

    private static void excluirTurma() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas");
        } else {
            listarTurmasIndiceSigla();
            int idExcluir = validaIdTurma();
            if (confirmaExclusao()) {
                ((Turma) listaTurmas.get(idExcluir)).setAtivo(false);
                System.out.println("Turma excluída com sucesso!");
            }

        }
    }

    private static boolean isVazio( ArrayList<Turma> listaTurmas) {
        if (listaTurmas.isEmpty()) {
            return true;
        } else {
            for (Turma turma : listaTurmas) {
                if (turma.isAtivo()) {
                    return false;
                }
            }

            return true;
        }
    }

    private static boolean confirmaExclusao() {
        while (true) {
            switch (Leitura.dados("Você tem certeza? (S/N): ").toUpperCase()) {
                case "S":
                    return true;
                case "N":
                    return false;
                default:
                    System.out.println("Opção inválida, digite S para sim ou N para não!");
            }
        }
    }

    private static int validarItemLista(String opcao) {
        if (opcao.isBlank()) {
            return -1;
        } else {
            int opcaoNumero = -1;

            try {
                opcaoNumero = Integer.parseInt(opcao);
            } catch (NumberFormatException var3) {
                return -1;
            }

            int indiceLista = opcaoNumero - 1;
            return indiceLista >= 0 && listaTurmas.size() > indiceLista ? indiceLista : -1;
        }
    }

    private static void listarTurmasIndiceSigla() {
        System.out.println("\nLista das Turmas:");

        for (int i = 0; i < listaTurmas.size(); ++i) {
            if (((Turma) listaTurmas.get(i)).isAtivo()) {
                System.out.printf("\n%d - %s", i + 1, ((Turma) listaTurmas.get(i)).getSigla());
            }
        }

    }

    private static void atualizarTurma() {
        if (isVazio(listaTurmas)) {
            System.out.println("Não há turmas cadastradas");
        } else {
            listarTurmasIndiceSigla();
            int idAtualizar = validaIdTurma();
            System.out.printf("O período atual é: %s", ((Turma) listaTurmas.get(idAtualizar)).getPeriodo());
            atualizarParcial("período", idAtualizar);
            System.out.printf("O curso atual é: %s", ((Turma) listaTurmas.get(idAtualizar)).getCurso());
            atualizarParcial("curso", idAtualizar);
            System.out.printf("A sigla atual é: %s", ((Turma) listaTurmas.get(idAtualizar)).getSigla());
            atualizarParcial("sigla", idAtualizar);
        }
    }

    private static void atualizarParcial(String atributo, int idAtualizar) {
        boolean rodarNovamente = true;

        while (rodarNovamente) {
            switch (Leitura.dados("\nDeseja modificar " + atributo + " ? (S/N): ").toUpperCase()) {
                case "S":
                    switch (atributo) {
                        case "período":
                            Periodo periodo = validarPeriodo();
                            ((Turma) listaTurmas.get(idAtualizar)).setPeriodo(periodo);
                            break;
                        case "curso":
                            String curso = validarCurso();
                            ((Turma) listaTurmas.get(idAtualizar)).setCurso(curso);
                            break;
                        case "sigla":
                            String sigla = validarSigla();
                            ((Turma) listaTurmas.get(idAtualizar)).setSigla(sigla);
                    }

                    System.out.println(atributo + " atualizado com sucesso!");
                    rodarNovamente = false;
                    break;
                case "N":
                    rodarNovamente = false;
                    break;
                default:
                    System.out.println("Opção inválida! Escolha S para SIM ou N para NÃO");
            }
        }
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║ Opção inválida! Escolha S para SIM ou N para NÃO     ║");
        System.out.println("║                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    private static String validarSigla() {
        String sigla;
        for (sigla = Leitura.dados("Digite a sigla: "); !validarSigla(sigla); sigla = Leitura.dados("Digite a sigla: ")) {
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║             SIGLA INVÁLIDA                           ║");
            System.out.println("║  Precisa conter texto e não pode ser repetida.       ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
        }


        return sigla;
    }

    private static String validarCurso() {
        String curso;
        for (curso = Leitura.dados("Digite o curso: "); !isCharacter(curso); curso = Leitura.dados("Digite o curso: ")) {
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║    NOME DE CURSO INVÁLIDO                            ║");
            System.out.println("║    Não use números ou caracteres especiais.          ║");
            System.out.println("║    Por favor, digite apenas letras.                  ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
        }

        return curso;
    }

    private static void atualizarPeriodo(int idAtualizar) {
        boolean rodarNovamente = true;

        while (rodarNovamente) {
            switch (Leitura.dados("\nDeseja modificar o período? (S/N): ").toUpperCase()) {
                case "S":
                    Periodo periodo = validarPeriodo();
                    ((Turma) listaTurmas.get(idAtualizar)).setPeriodo(periodo);
                    System.out.println("Período atualizado com sucesso para " + String.valueOf(periodo));
                    rodarNovamente = false;
                    break;
                case "N":
                    rodarNovamente = false;
                    break;
                default:
                    System.out.println("╔══════════════════════════════════════╗");
                    System.out.println("║         OPÇÃO INVÁLIDA               ║");
                    System.out.println("║  Escolha S para SIM ou N para NÃO    ║");
                    System.out.println("╚══════════════════════════════════════╝");
            }
        }

    }

    private static int validaIdTurma() {
        String opcao = Leitura.dados("\nDigite o número da turma desejada: ");
        int opcaoValida = -1;
        int opcaoUsuario = -1;

        while (opcaoValida == -1) {
            opcaoUsuario = validarItemLista(opcao);
            if (opcaoUsuario == -1) {
                System.out.println("╔══════════════════════════════╗");
                System.out.println("║     Opção inválida!          ║");
                System.out.println("║   Digite novamente.          ║");
                System.out.println("╚══════════════════════════════╝");
                opcao = Leitura.dados("Digite o número da turma desejada: ");
            } else {
                opcaoValida = opcaoUsuario;
            }
        }

        return opcaoValida;
    }

    private static void cadastrarTurma() {
        Periodo periodo = validarPeriodo();
        String curso = validarCurso();
        String sigla = validarSigla();
        Turma turma = new Turma(curso, sigla, periodo);
        listaTurmas.add(turma);
    }

    private static boolean validarSigla(String sigla) {
        if (sigla.isBlank()) {
            return false;
        } else {
            for (Turma turma : listaTurmas) {
                if (turma.getSigla().equals(sigla)) {
                    return false;
                }
            }

            return true;
        }
    }

    private static boolean isCharacter(String texto) {
        String textoSemNumeros = texto.replaceAll("\\d", "");
        return !texto.isBlank() && texto.equals(textoSemNumeros);
    }

    private static Periodo validarPeriodo() {
        switch (Leitura.dados("Digite o número do período escolhido:\n1 - Matutino\n2 - Vespertino\n3 - Noturno\n4 - Integral")) {
            case "1":
                return Periodo.MATUTINO;
            case "2":
                return Periodo.VESPERTINO;
            case "3":
                return Periodo.NOTURNO;
            case "4":
                return Periodo.INTEGRAL;
            default:
                System.out.println("╔══════════════════════════════╗");
                System.out.println("║     Opção inválida!         ║");
                System.out.println("║   Digite novamente.         ║");
                System.out.println("╚══════════════════════════════╝");
                return validarPeriodo();
        }
    }

    private static void listarTurmas() {
        if (isVazio(listaTurmas)) {
            System.out.println("╔═════════════════════════════╗");
            System.out.println("║ Não há turmas cadastradas!  ║");
            System.out.println("║                             ║");
            System.out.println("╚═════════════════════════════╝");
        } else {
            for (Turma t : listaTurmas) {
                if (t.isAtivo()) {
                    System.out.println(t);
                }
            }

        }
    }



    private static void atualizarAluno() {
        if(listaAlunos.isEmpty()){
            System.out.println("╔═════════════════════════════╗");
            System.out.println("║ Não há alunos cadastrados!! ║");
            System.out.println("║                             ║");
            System.out.println("╚═════════════════════════════╝");
            menuAlunos();
        }
        else{
            listarAlunos();
            int idUpdate = Integer.parseInt(Leitura.dados("Digite o número do aluno que deseja Atualizar "));
            idUpdate=idUpdate -1;
            Aluno aluno =listaAlunos.get(idUpdate);
            String newname =Leitura.dados("Nome atualizado:");
            int newage= Integer.parseInt(Leitura.dados("Idade atualizado:"));
            aluno.setNome(newname);
            aluno.setIdade(newage);
            System.out.println("╔═════════════════════════════╗");
            System.out.println("║   Campos atualizados com    ║");
            System.out.println("║   sucesso!!                 ║");
            System.out.println("╚═════════════════════════════╝");
            menuAlunos();

        }
    }


    private static void cadastrarAluno() {

        String nome = Leitura.dados("Digite o nome do aluno que deseja adicionar:");
        int idade = Integer.parseInt(Leitura.dados("Digite a idade do aluno"));
        listarTurmasIndiceSigla();
        int id = validaIdTurma();
        Turma turmaEscolhida = listaTurmas.get(id);
        if (idade <= 13) {
            System.out.println("╔═════════════════════════════╗");
            System.out.println("║ O aluno deve ter            ║");
            System.out.println("║ 14 anos ou mais !!          ║");
            System.out.println("╚═════════════════════════════╝");



            return;
        }

        Aluno aluno = new Aluno(nome, idade, turmaEscolhida);
        listaAlunos.add(aluno);
        System.out.println("╔═════════════════════════════╗");
        System.out.println("║ aluno cadastrado            ║");
        System.out.println("║   com sucesso!!             ║");
        System.out.println("╚═════════════════════════════╝");

        menuAlunos();

    }

    private static void listarAlunos() {
        if (listaAlunos.isEmpty()) {
            System.out.println("╔════════════════════════════╗");
            System.out.println("║        LISTA VAZIA!        ║");
            System.out.println("╚════════════════════════════╝");

        }
            else {

                System.out.println("╔══════════════════════════════════════════════════════╗");
                System.out.println("║                     ALUNOS                           ║");
                System.out.println("╠══════════════════════════════════════════════════════╣");

                for (int i = 0; i < listaAlunos.size(); i++) {
                    System.out.printf("║ [%d] %-48s ║\n", i + 1, listaAlunos.get(i));
                }

                System.out.println("╚══════════════════════════════════════════════════════╝");
            }
        }
    }


