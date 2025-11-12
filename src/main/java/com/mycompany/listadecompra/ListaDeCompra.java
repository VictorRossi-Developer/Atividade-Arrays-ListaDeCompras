/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listadecompras;

/**
 *
 * @author Victor Rossi 1º AMS/DS
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeCompras {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<String>();
        int opcao;
        String item;

        do {
            System.out.println("\n=== LISTA DE COMPRAS ===");
            System.out.println("1 - Adicionar item");
            System.out.println("2 - Remover item");
            System.out.println("3 - Alterar item");
            System.out.println("4 - Mostrar lista");
            System.out.println("5 - Deletar lista inteira");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = input.nextInt();
            input.nextLine(); // limpar o buffer

            switch (opcao) {
                case 1:
                    String respostaAdicionar;
                    do {
                        System.out.print("Digite o item para adicionar: ");
                        item = input.nextLine();
                        lista.add(item);
                        System.out.println("Item \"" + item + "\" adicionado!");
                        System.out.println("Lista atualizada:");
                        if (lista.isEmpty()) {
                            System.out.println("Lista vazia");
                        } else {
                            for (String i : lista) {
                                System.out.println("- " + i);
                            }
                        }
                        System.out.print("Deseja adicionar outro item? (s/n): ");
                        respostaAdicionar = input.nextLine();
                    } while (respostaAdicionar.equalsIgnoreCase("s"));
                    break;

                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia");
                    } else {
                        String respostaRemover;
                        do {
                            System.out.print("Digite o nome do item para remover: ");
                            item = input.nextLine();
                            if (lista.remove(item)) {
                                System.out.println("Item removido!");
                            } else {
                                System.out.println("Item nao encontrado.");
                            }
                            System.out.println("Lista atualizada:");
                            if (lista.isEmpty()) {
                                System.out.println("Lista vazia");
                            } else {
                                for (String i : lista) {
                                    System.out.println("- " + i);
                                }
                            }
                            System.out.print("Deseja remover outro item? (s/n): ");
                            respostaRemover = input.nextLine();
                        } while (respostaRemover.equalsIgnoreCase("s"));
                    }
                    break;

                case 3:
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia");
                    } else {
                        System.out.print("Digite o nome do item que deseja alterar: ");
                        String antigo = input.nextLine();
                        if (lista.contains(antigo)) {
                            System.out.print("Digite o novo nome: ");
                            String novo = input.nextLine();
                            lista.set(lista.indexOf(antigo), novo);
                            System.out.println("Item alterado com sucesso!");
                        } else {
                            System.out.println("Item nao encontrado.");
                        }
                        System.out.println("Lista atualizada:");
                        if (lista.isEmpty()) {
                            System.out.println("Lista vazia");
                        } else {
                            for (String i : lista) {
                                System.out.println("- " + i);
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- Itens da Lista ---");
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia");
                    } else {
                        for (String i : lista) {
                            System.out.println("- " + i);
                        }
                    }
                    break;

                case 5:
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia");
                    } else {
                        System.out.print("Tem certeza que deseja apagar toda a lista? (s/n): ");
                        String confirmar = input.nextLine();
                        if (confirmar.equalsIgnoreCase("s")) {
                            lista.clear();
                            System.out.println("Lista apagada com sucesso!");
                        } else {
                            System.out.println("Operacao cancelada. Lista mantida.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 6);

        input.close();
    }
}

