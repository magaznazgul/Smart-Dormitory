package com.smartdormitory.ui;

import com.smartdormitory.domain.*;
import com.smartdormitory.service.*;
import com.smartdormitory.infra.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.IntConsumer;

public class SwingUI {

    private final RequestService requestService;
    private final VisitorCollection visitorCollection;
    private final NotificationService notificationService;
    private final AnnouncementRepository announcementRepository;

    private JFrame frame;
    private JTextArea outputArea;

    public SwingUI() {

        String repositoryMode =
                System.getProperty("repository", "memory");

        RequestRepository repository;

        if (repositoryMode.equalsIgnoreCase("sqlite")) {

            SqliteRequestRepository sqliteRepository =
                    new SqliteRequestRepository();

            repository = sqliteRepository;

            requestService = new RequestService(repository);
            requestService.addObserver(sqliteRepository);

        } else {

            repository = new InMemoryRequestRepository();
            requestService = new RequestService(repository);
        }

        requestService.registerFactory(
                "cleaning",
                new CleaningRequestFactory()
        );

        requestService.addObserver(
                new ResidentNotificationObserver()
        );

        // КЕЛУШІЛЕР ЖӘНЕ ХАБАРЛАНДЫРУЛАР

        if (repositoryMode.equalsIgnoreCase("sqlite")) {

            visitorCollection = new VisitorCollection(
                    new SqliteVisitorRepository()
            );

            announcementRepository =
                    new SqliteAnnouncementRepository();

        } else {

            visitorCollection = new VisitorCollection();

            announcementRepository =
                    new InMemoryAnnouncementRepository();
        }

        notificationService = new SmsNotificationAdapter(
                new LegacySmsService()
        );
    }

    // ГЛАВНОЕ ОКНО
    public void start() {

        frame = new JFrame("Smart Dormitory | Dashboard");
        frame.setSize(1200, 750);
        frame.setMinimumSize(new Dimension(1000, 650));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        Color dark = new Color(25, 35, 58);
        Color background = new Color(245, 247, 251);

        // БОКОВОЕ МЕНЮ
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 750));
        sidebar.setBackground(dark);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(30, 18, 25, 18)
        );

        JLabel logo = new JLabel("SMART");
        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logo2 = new JLabel("DORMITORY");
        logo2.setFont(new Font("Arial", Font.BOLD, 16));
        logo2.setForeground(new Color(120, 165, 255));
        logo2.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(logo2);
        sidebar.add(Box.createVerticalStrut(45));

        JLabel menuTitle = new JLabel("НЕГІЗГІ МӘЗІР");
        menuTitle.setForeground(new Color(150, 165, 190));
        menuTitle.setFont(new Font("Arial", Font.BOLD, 11));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(15));

        JButton addRequest = createButton("＋  Өтінім қосу");
        JButton showRequests = createButton("▤  Өтінімдер");
        JButton updateStatus = createButton("↻  Өтінім күйі");
        JButton addVisitor = createButton("＋  Келушіні тіркеу");
        JButton showVisitors = createButton("▣  Келушілер журналы");
        JButton addAnnouncement = createButton("✎  Хабарландыру қосу");
        JButton showAnnouncements = createButton("▤  Хабарландырулар");

        JButton[] buttons = {
                addRequest,
                showRequests,
                updateStatus,
                addVisitor,
                showVisitors,
                addAnnouncement,
                showAnnouncements
        };

        for (JButton button : buttons) {
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(9));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("SMART DORMITORY © 2026");
        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setForeground(new Color(130, 145, 170));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(footer);

        // НЕГІЗГІ ЖҰМЫС АЙМАҒЫ
        JPanel mainPanel = new JPanel(new BorderLayout(0, 25));
        mainPanel.setBackground(background);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // ЖОҒАРҒЫ БӨЛІК
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);

        JLabel pageTitle = new JLabel("Басқару панелі");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 28));
        pageTitle.setForeground(dark);

        JLabel subtitle = new JLabel(
                "Жатақхана қызметтерін басқару жүйесі"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(125, 135, 155));

        heading.add(pageTitle);
        heading.add(Box.createVerticalStrut(7));
        heading.add(subtitle);

        JLabel status = new JLabel("●  Жүйе белсенді");
        status.setFont(new Font("Arial", Font.BOLD, 13));
        status.setForeground(new Color(35, 160, 105));

        header.add(heading, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        // ҚОШ КЕЛДІҢІЗ КАРТОЧКАСЫ
        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(new Color(65, 105, 225));
        welcome.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel welcomeTitle = new JLabel("Қош келдіңіз!");
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeTitle.setForeground(Color.WHITE);

        JLabel welcomeText = new JLabel(
                "Smart Dormitory жүйесінде қажетті бөлімді таңдаңыз."
        );
        welcomeText.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomeText.setForeground(new Color(225, 235, 255));

        JPanel welcomeTextPanel = new JPanel();
        welcomeTextPanel.setLayout(
                new BoxLayout(welcomeTextPanel, BoxLayout.Y_AXIS)
        );
        welcomeTextPanel.setOpaque(false);

        welcomeTextPanel.add(welcomeTitle);
        welcomeTextPanel.add(Box.createVerticalStrut(10));
        welcomeTextPanel.add(welcomeText);

        welcome.add(welcomeTextPanel, BorderLayout.CENTER);

        // АҚПАРАТ КАРТОЧКАСЫ
        JPanel contentCard = new JPanel(new BorderLayout());
        contentCard.setBackground(Color.WHITE);
        contentCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(230, 233, 240)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 22, 20, 22
                        )
                )
        );

        JLabel contentTitle = new JLabel("Жүйе ақпараты");
        contentTitle.setFont(new Font("Arial", Font.BOLD, 18));
        contentTitle.setForeground(dark);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 15));
        outputArea.setForeground(new Color(55, 65, 85));
        outputArea.setBackground(Color.WHITE);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setMargin(new Insets(20, 5, 20, 5));

        outputArea.setText(
                "Smart Dormitory жүйесі іске қосылды.\n\n" +
                        "Бұл жүйе арқылы сіз:\n\n" +
                        "• Тұрғындардың өтінімдерін басқара аласыз.\n" +
                        "• Өтінімдердің мәртебесін өзгерте аласыз.\n" +
                        "• Келушілерді тіркеп, журналын көре аласыз.\n" +
                        "• Жатақхана хабарландыруларын жариялай аласыз.\n\n" +
                        "Жұмысты бастау үшін сол жақ мәзірден бөлімді таңдаңыз."
        );

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        cardHeader.add(contentTitle, BorderLayout.WEST);

        contentCard.add(cardHeader, BorderLayout.NORTH);
        contentCard.add(scrollPane, BorderLayout.CENTER);

        // БАТЫРМАЛАРДЫҢ ӘРЕКЕТТЕРІ
        addRequest.addActionListener(e -> createRequest());
        showRequests.addActionListener(e -> showRequests());
        updateStatus.addActionListener(e -> updateRequestStatus());
        addVisitor.addActionListener(e -> addVisitor());
        showVisitors.addActionListener(e -> showVisitors());
        addAnnouncement.addActionListener(e -> addAnnouncement());
        showAnnouncements.addActionListener(e -> showAnnouncements());

        JPanel center = new JPanel(new BorderLayout(0, 25));
        center.setOpaque(false);
        center.add(welcome, BorderLayout.NORTH);
        center.add(contentCard, BorderLayout.CENTER);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(center, BorderLayout.CENTER);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(mainPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // БАТЫРМА ДИЗАЙНЫ
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(new Color(220, 230, 245));
        button.setBackground(new Color(25, 35, 58));

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(225, 45));
        button.setPreferredSize(new Dimension(225, 45));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);

        button.setBorder(
                BorderFactory.createEmptyBorder(10, 12, 10, 10)
        );

        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e
                    ) {
                        button.setBackground(
                                new Color(55, 75, 115)
                        );
                        button.setForeground(Color.WHITE);
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e
                    ) {
                        button.setBackground(
                                new Color(25, 35, 58)
                        );
                        button.setForeground(
                                new Color(220, 230, 245)
                        );
                    }
                }
        );

        return button;
    }

    // ӨТІНІМ ҚОСУ
    private void createRequest() {

        JTextField name = new JTextField();
        JTextField room = new JTextField();
        JTextField description = new JTextField();

        String[] categories = {
                "repair",
                "cleaning",
                "other"
        };

        JComboBox<String> category = new JComboBox<>(categories);

        Object[] fields = {
                "Тұрғынның аты-жөні:", name,
                "Бөлме нөмірі:", room,
                "Өтінім сипаттамасы:", description,
                "Санаты:", category
        };

        int result = JOptionPane.showConfirmDialog(
                frame,
                fields,
                "Жаңа өтінім",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (name.getText().isBlank()
                    || room.getText().isBlank()
                    || description.getText().isBlank()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Барлық өрістерді толтырыңыз!"
                );
                return;
            }

            int id = requestService.getAllRequests().size() + 1;

            requestService.createRequest(
                    id,
                    name.getText(),
                    room.getText(),
                    description.getText(),
                    category.getSelectedItem().toString()
            );

            String phone = JOptionPane.showInputDialog(
                    frame,
                    "Телефон нөмірін енгізіңіз:"
            );

            if (phone != null && !phone.isBlank()) {

                notificationService.sendNotification(
                        phone,
                        "Сіздің өтініміңіз қабылданды. Нөмірі: " + id
                );
            }

            outputArea.setText(
                    "Өтінім сәтті қосылды!\n\n" +
                            "Өтінім нөмірі: " + id
            );
        }
    }

    // ӨТІНІМДЕРДІ КӨРУ ЖӘНЕ ЖОЮ
    private void showRequests() {

        List<Request> requests = requestService.getAllRequests();

        if (requests.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Өтінімдер жоқ.");
            return;
        }

        String[] columns = {
                "№",
                "Тұрғын",
                "Бөлме",
                "Сипаттама",
                "Санат",
                "Күйі"
        };

        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        for (Request request : requests) {

            model.addRow(new Object[]{
                    request.getId(),
                    request.getResidentName(),
                    request.getRoomNumber(),
                    request.getDescription(),
                    request.getCategory(),
                    request.getStatus()
            });
        }

        JTable table = createStyledTable(model);

        showDeletableTable(
                "ӨТІНІМДЕР ТІЗІМІ",
                table,
                row -> {
                    int id = (int) model.getValueAt(row, 0);
                    requestService.deleteRequest(id);
                }
        );
    }

    // ӨТІНІМ КҮЙІН ӨЗГЕРТУ
    private void updateRequestStatus() {

        String idText = JOptionPane.showInputDialog(
                frame,
                "Өтінім нөмірін енгізіңіз:"
        );

        if (idText == null) return;

        try {

            int id = Integer.parseInt(idText);

            String[] statuses = {
                    "ACCEPTED",
                    "IN_PROGRESS",
                    "COMPLETED",
                    "REJECTED"
            };

            String selected = (String) JOptionPane.showInputDialog(
                    frame,
                    "Жаңа күйді таңдаңыз:",
                    "Өтінім күйі",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statuses,
                    statuses[0]
            );

            if (selected == null) return;

            requestService.updateStatus(
                    id,
                    RequestStatus.valueOf(selected)
            );

            outputArea.setText(
                    "Өтінім күйі сәтті өзгертілді!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Өтінім нөмірін дұрыс енгізіңіз!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    frame,
                    e.getMessage()
            );
        }
    }

    // КЕЛУШІ ТІРКЕУ
    private void addVisitor() {

        JTextField visitorName = new JTextField();
        JTextField residentName = new JTextField();
        JTextField room = new JTextField();

        Object[] fields = {
                "Келушінің аты-жөні:", visitorName,
                "Тұрғынның аты-жөні:", residentName,
                "Бөлме нөмірі:", room
        };

        int result = JOptionPane.showConfirmDialog(
                frame,
                fields,
                "Келушіні тіркеу",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (visitorName.getText().isBlank()
                    || residentName.getText().isBlank()
                    || room.getText().isBlank()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Барлық өрістерді толтырыңыз!"
                );
                return;
            }

            Visitor visitor = new Visitor(
                    visitorName.getText(),
                    residentName.getText(),
                    room.getText()
            );

            visitorCollection.addVisitor(visitor);

            outputArea.setText(
                    "Келуші сәтті тіркелді!"
            );
        }
    }

    // КЕЛУШІЛЕР ЖУРНАЛЫН КӨРУ ЖӘНЕ ЖОЮ
    private void showVisitors() {

        if (visitorCollection.getSize() == 0) {
            JOptionPane.showMessageDialog(frame, "Келушілер жоқ.");
            return;
        }

        String[] columns = {
                "№",
                "Келуші",
                "Тұрғын",
                "Бөлме",
                "Келген уақыты"
        };

        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        int number = 1;

        for (Visitor visitor : visitorCollection) {

            model.addRow(new Object[]{
                    number++,
                    visitor.getVisitorName(),
                    visitor.getResidentName(),
                    visitor.getRoomNumber(),
                    visitor.getVisitTime().toString().replace("T", " ")
            });
        }

        JTable table = createStyledTable(model);

        showDeletableTable(
                "КЕЛУШІЛЕР ТІЗІМІ",
                table,
                row -> visitorCollection.deleteVisitor(row)
        );
    }

    // ХАБАРЛАНДЫРУ ҚОСУ
    private void addAnnouncement() {

        JTextField title = new JTextField();
        JTextArea message = new JTextArea(5, 20);

        Object[] fields = {
                "Хабарландыру тақырыбы:", title,
                "Хабарландыру мәтіні:", new JScrollPane(message)
        };

        int result = JOptionPane.showConfirmDialog(
                frame,
                fields,
                "Жаңа хабарландыру",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (title.getText().isBlank()
                    || message.getText().isBlank()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Барлық өрістерді толтырыңыз!"
                );
                return;
            }

            Announcement announcement = new Announcement(
                    title.getText(),
                    message.getText()
            );

            announcementRepository.save(announcement);

            outputArea.setText(
                    "Хабарландыру жарияланды!"
            );
        }
    }

    // ХАБАРЛАНДЫРУЛАРДЫ КӨРУ ЖӘНЕ ЖОЮ
    private void showAnnouncements() {

        List<Announcement> announcements =
                announcementRepository.findAll();

        if (announcements.isEmpty()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Хабарландырулар жоқ."
            );
            return;
        }

        String[] columns = {
                "№",
                "Тақырып",
                "Хабарландыру",
                "Жарияланған уақыты"
        };

        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        int number = 1;

        for (Announcement announcement : announcements) {

            model.addRow(new Object[]{
                    number++,
                    announcement.getTitle(),
                    announcement.getMessage(),
                    announcement.getCreatedAt().toString().replace("T", " ")
            });
        }

        JTable table = createStyledTable(model);

        showDeletableTable(
                "ХАБАРЛАНДЫРУЛАР",
                table,
                row -> announcementRepository.deleteByIndex(row)
        );
    }

    // ТАҢДАЛҒАН ЖАЗБАНЫ КЕСТЕДЕН ЖОЮ
    private void showDeletableTable(
            String title,
            JTable table,
            IntConsumer deleteAction) {

        JDialog dialog = new JDialog(frame, title, true);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(850, 350));

        JButton deleteButton = createButton("✖  Таңдалғанды жою");
        deleteButton.setBackground(new Color(190, 55, 65));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setMaximumSize(new Dimension(220, 40));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(deleteButton);

        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Алдымен жойылатын жазбаны таңдаңыз!"
                );
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(
                    dialog,
                    "Таңдалған жазбаны шынымен жойғыңыз келе ме?",
                    "Жоюды растау",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmation != JOptionPane.YES_OPTION) {
                return;
            }

            try {
                deleteAction.accept(selectedRow);

                javax.swing.table.DefaultTableModel model =
                        (javax.swing.table.DefaultTableModel)
                                table.getModel();

                model.removeRow(selectedRow);

                outputArea.setText("Жазба сәтті жойылды!");

                JOptionPane.showMessageDialog(
                        dialog,
                        "Жазба сәтті жойылды!"
                );

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        ex.getMessage()
                );
            }
        });

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);
    }

    // КЕСТЕЛЕРДІҢ БІРЫҢҒАЙ ДИЗАЙНЫ
    private JTable createStyledTable(
            javax.swing.table.DefaultTableModel model) {

        JTable table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(
                new Color(65, 105, 225)
        );

        table.getTableHeader().setForeground(Color.WHITE);

        table.setSelectionBackground(
                new Color(220, 230, 255)
        );

        return table;
    }
}