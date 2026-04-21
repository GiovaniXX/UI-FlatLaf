package org.example;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;

public class DashboardDarkUI {
    static void main(String[] args) {
        // Tema escuro
        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Dashboard - Tema Escuro");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLayout(new MigLayout("fill", "[200][grow]", "[grow]"));

            // Painel lateral com ícones SVG
            JPanel sidePanel = new JPanel(new MigLayout("wrap 1", "[grow,fill]", "[]10[]10[]push[]"));
            sidePanel.add(new JButton("Home", new FlatSVGIcon("icons/home.svg")));
            sidePanel.add(new JButton("Usuários", new FlatSVGIcon("icons/users.svg")));
            sidePanel.add(new JButton("Relatórios", new FlatSVGIcon("icons/report.svg")));
            sidePanel.add(new JButton("Configurações", new FlatSVGIcon("icons/settings.svg")));
            sidePanel.add(new JButton("Sair", new FlatSVGIcon("icons/logout.svg")), "push, bottom");

            // Área principal
            JPanel mainPanel = new JPanel(new MigLayout("wrap 1", "[grow,fill]", "[]10[grow]10[]"));
            mainPanel.add(new JLabel("Bem-vindo ao Dashboard"), "align center");

            // Tabela de exemplo
            String[] colunas = {"ID", "Nome", "Email"};
            Object[][] dados = {
                    {1, "Giovani", "giovani_chaves@hotmail.com"},
                    {2, "João", "joao@email.com"},
                    {3, "Ana", "ana@email.com"}
            };
            JTable table = new JTable(dados, colunas);
            JScrollPane scrollPane = new JScrollPane(table);
            mainPanel.add(scrollPane, "grow");

            // Botões de ação
            JPanel actionPanel = new JPanel(new MigLayout("center", "[]20[]"));
            actionPanel.add(new JButton("Adicionar", new FlatSVGIcon("icons/add.svg")));
            actionPanel.add(new JButton("Remover", new FlatSVGIcon("icons/delete.svg")));
            mainPanel.add(actionPanel);

            // Adiciona ao frame
            frame.add(sidePanel, "growy");
            frame.add(mainPanel, "grow");

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

