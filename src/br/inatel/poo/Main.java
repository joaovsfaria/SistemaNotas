package br.inatel.poo;

import br.inatel.poo.turmas.Aluno;
import br.inatel.poo.turmas.Turma;

public class Main {
    public static void main(String[] args) {
        Turma turma = new Turma(10); // Capacidade arbitrária para o array

        Aluno a1 = new Aluno("Carlos", "111", new double[]{8.5, 9.0, 7.5});
        Aluno a2 = new Aluno("Ana", "222", new double[]{9.5, 9.8, 10.0});
        Aluno a3 = new Aluno("Bruno", "333", new double[]{6.0, 7.0, 6.5});

        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);
        turma.adicionarAluno(a3);

        System.out.println("--- Lista de Todos os Alunos ---");
        turma.listarAlunos();

        System.out.println("\n--- Melhor Aluno da Turma ---");
        Aluno melhor = turma.buscarMelhorAluno();
        if (melhor != null) {
            System.out.println("Nome: " + melhor.getNome() + " | Média: " + melhor.calculaMedia());
        }
    }
}