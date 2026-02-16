import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VotingMachineSimulator extends JFrame {
    private int votesA = 0, votesB = 0, votesC = 0;
    private int totalVotes = 0;
    
    private JLabel lblVotesA, lblVotesB, lblVotesC;
    private JLabel lblTotalVotes, lblWinner;
    private JProgressBar progressA, progressB, progressC;
    private JButton btnReset;

    public VotingMachineSimulator() {
        setTitle("🗳️ Электронная урна для голосования");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Заголовок
        JLabel heading = new JLabel("🗳️ СИСТЕМА ЭЛЕКТРОННОГО ГОЛОСОВАНИЯ", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setOpaque(true);
        heading.setBackground(new Color(44, 62, 80));
        heading.setForeground(Color.white);
        heading.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));
        add(heading, BorderLayout.NORTH);

        // Панель с кандидатами
        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 25, 25));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));
        mainPanel.setBackground(new Color(236, 240, 241));

        mainPanel.add(createCandidatePanel("Анна Смирнова", "Candidate A", new Color(52, 152, 219)));
        mainPanel.add(createCandidatePanel("Иван Петров", "Candidate B", new Color(46, 204, 113)));
        mainPanel.add(createCandidatePanel("Елена Соколова", "Candidate C", new Color(231, 76, 60)));

        add(mainPanel, BorderLayout.CENTER);

        // Нижняя панель с результатами
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(new Color(236, 240, 241));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));

        // Прогресс бары
        JPanel progressPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        progressPanel.setBackground(new Color(236, 240, 241));
        progressPanel.setBorder(BorderFactory.createTitledBorder("📊 Прогресс голосования"));
        
        progressA = createProgressBar(0, new Color(52, 152, 219));
        progressB = createProgressBar(0, new Color(46, 204, 113));
        progressC = createProgressBar(0, new Color(231, 76, 60));
        
        progressPanel.add(createProgressItem("Анна Смирнова", progressA));
        progressPanel.add(createProgressItem("Иван Петров", progressB));
        progressPanel.add(createProgressItem("Елена Соколова", progressC));
        
        bottomPanel.add(progressPanel);

        // Панель статистики
        JPanel statsPanel = new JPanel(new GridLayout(1, 5, 15, 0));
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        lblVotesA = createStatLabel("Анна: 0", new Color(52, 152, 219));
        lblVotesB = createStatLabel("Иван: 0", new Color(46, 204, 113));
        lblVotesC = createStatLabel("Елена: 0", new Color(231, 76, 60));
        
        lblTotalVotes = createStatLabel("Всего: 0", new Color(155, 89, 182));
        lblWinner = createStatLabel("🏆 Лидер: —", new Color(241, 196, 15));

        statsPanel.add(lblVotesA);
        statsPanel.add(lblVotesB);
        statsPanel.add(lblVotesC);
        statsPanel.add(lblTotalVotes);
        statsPanel.add(lblWinner);
        
        bottomPanel.add(statsPanel);

        // Кнопка сброса
        btnReset = new JButton("🔄 Сбросить голосование");
        btnReset.setFont(new Font("Arial", Font.BOLD, 16));
        btnReset.setBackground(new Color(52, 73, 94));
        btnReset.setForeground(Color.white);
        btnReset.setFocusPainted(false);
        btnReset.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnReset.setMaximumSize(new Dimension(250, 45));
        btnReset.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        btnReset.addActionListener(e -> resetVotes());
        
        JPanel resetPanel = new JPanel();
        resetPanel.setBackground(new Color(236, 240, 241));
        resetPanel.add(btnReset);
        bottomPanel.add(resetPanel);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createCandidatePanel(String fullName, String actionCommand, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.white);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Фото кандидата (заглушка)
        JLabel photoLabel = new JLabel("👤", JLabel.CENTER);
        photoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 64));
        photoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(photoLabel);

        // Имя
        JLabel nameLabel = new JLabel(fullName, JLabel.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        panel.add(nameLabel);

        // Короткое описание
        JLabel descLabel = new JLabel(getCandidateDescription(actionCommand), JLabel.CENTER);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descLabel.setForeground(Color.GRAY);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(descLabel);

        // Кнопка голосования
        JButton btnVote = new JButton("🗳️ ГОЛОСОВАТЬ");
        btnVote.setFont(new Font("Arial", Font.BOLD, 14));
        btnVote.setBackground(color);
        btnVote.setForeground(Color.white);
        btnVote.setFocusPainted(false);
        btnVote.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnVote.setMaximumSize(new Dimension(180, 45));
        
        btnVote.addActionListener(e -> {
            if (actionCommand.contains("A")) votesA++;
            else if (actionCommand.contains("B")) votesB++;
            else if (actionCommand.contains("C")) votesC++;
            totalVotes++;
            updateResults();
        });

        panel.add(btnVote);

        return panel;
    }

    private String getCandidateDescription(String candidate) {
        switch(candidate) {
            case "Candidate A": return "⭐ Опытный политик | 10 лет в совете";
            case "Candidate B": return "💼 Бизнес-лидер | Новая программа";
            case "Candidate C": return "🌱 Общественный деятель | Молодёжная политика";
            default: return "";
        }
    }

    private JPanel createProgressItem(String name, JProgressBar bar) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(new Color(236, 240, 241));
        
        JLabel nameLabel = new JLabel(name + ":");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        nameLabel.setPreferredSize(new Dimension(120, 20));
        
        panel.add(nameLabel, BorderLayout.WEST);
        panel.add(bar, BorderLayout.CENTER);
        
        return panel;
    }

    private JProgressBar createProgressBar(int value, Color color) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(value);
        bar.setStringPainted(true);
        bar.setForeground(color);
        bar.setBackground(Color.white);
        bar.setFont(new Font("Arial", Font.BOLD, 12));
        bar.setPreferredSize(new Dimension(200, 25));
        return bar;
    }

    private JLabel createStatLabel(String text, Color color) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setOpaque(true);
        label.setBackground(Color.white);
        label.setForeground(color);
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        return label;
    }

    private void updateResults() {
        // Обновление счётчиков
        lblVotesA.setText("Анна: " + votesA);
        lblVotesB.setText("Иван: " + votesB);
        lblVotesC.setText("Елена: " + votesC);
        lblTotalVotes.setText("Всего: " + totalVotes);

        // Обновление прогресс-баров
        if (totalVotes > 0) {
            progressA.setValue((votesA * 100) / totalVotes);
            progressB.setValue((votesB * 100) / totalVotes);
            progressC.setValue((votesC * 100) / totalVotes);
            
            progressA.setString(votesA + " голосов (" + ((votesA * 100) / totalVotes) + "%)");
            progressB.setString(votesB + " голосов (" + ((votesB * 100) / totalVotes) + "%)");
            progressC.setString(votesC + " голосов (" + ((votesC * 100) / totalVotes) + "%)");
        }

        // Определение лидера
        String winner = "—";
        if (votesA > votesB && votesA > votesC) winner = "Анна Смирнова";
        else if (votesB > votesA && votesB > votesC) winner = "Иван Петров";
        else if (votesC > votesA && votesC > votesB) winner = "Елена Соколова";
        else if (totalVotes > 0) winner = "НИЧЬЯ";
        
        lblWinner.setText("🏆 Лидер: " + winner);
    }

    private void resetVotes() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Вы уверены, что хотите сбросить все голоса?", 
            "Подтверждение", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            votesA = 0;
            votesB = 0;
            votesC = 0;
            totalVotes = 0;
            
            progressA.setValue(0);
            progressB.setValue(0);
            progressC.setValue(0);
            progressA.setString("0 голосов (0%)");
            progressB.setString("0 голосов (0%)");
            progressC.setString("0 голосов (0%)");
            
            updateResults();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new VotingMachineSimulator().setVisible(true);
        });
    }
}