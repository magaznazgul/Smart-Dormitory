package com.smartdormitory.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import javax.swing.SwingUtilities;

import static org.junit.jupiter.api.Assertions.*;

class SwingUITest {

    private SwingUI swingUI;

    @BeforeEach
    void setUp() {
        System.setProperty("repository", "memory");
        swingUI = new SwingUI();
    }

    @AfterEach
    void tearDown() {
        System.clearProperty("repository");
    }

    @Test
    void constructorShouldCreateSuccessfully() {
        assertNotNull(swingUI);
    }

    @Test
    void createStyledTableShouldConfigureTable() throws Exception {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Имя", "Бөлме"}, 0
        );

        model.addRow(new Object[]{"Test", "101"});

        Method method = SwingUI.class.getDeclaredMethod(
                "createStyledTable",
                DefaultTableModel.class
        );

        method.setAccessible(true);

        JTable table = (JTable) method.invoke(swingUI, model);

        assertNotNull(table);
        assertEquals(35, table.getRowHeight());
        assertEquals(1, table.getRowCount());
        assertEquals(2, table.getColumnCount());
        assertEquals("Test", table.getValueAt(0, 0));
    }

    @Test
    void createStyledTableShouldUseExpectedFont() throws Exception {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Имя"}, 0
        );

        Method method = SwingUI.class.getDeclaredMethod(
                "createStyledTable",
                DefaultTableModel.class
        );

        method.setAccessible(true);

        JTable table = (JTable) method.invoke(swingUI, model);

        assertEquals("Arial", table.getFont().getName());
        assertEquals(13, table.getFont().getSize());
    }

    @Test
    void createButtonShouldSetTextAndAppearance() throws Exception {
        Method method = SwingUI.class.getDeclaredMethod(
                "createButton",
                String.class
        );

        method.setAccessible(true);

        JButton button = (JButton) method.invoke(
                swingUI,
                "Тест батырмасы"
        );

        assertEquals("Тест батырмасы", button.getText());
        assertEquals(SwingConstants.LEFT, button.getHorizontalAlignment());
        assertEquals(225, button.getPreferredSize().width);
        assertEquals(45, button.getPreferredSize().height);
        assertFalse(button.isFocusPainted());
        assertFalse(button.isBorderPainted());
        assertTrue(button.isOpaque());
    }

    @Test
    void createButtonMouseEnteredShouldChangeAppearance() throws Exception {
        Method method = SwingUI.class.getDeclaredMethod(
                "createButton",
                String.class
        );

        method.setAccessible(true);

        JButton button = (JButton) method.invoke(swingUI, "Тест");

        MouseEvent event = new MouseEvent(
                button,
                MouseEvent.MOUSE_ENTERED,
                System.currentTimeMillis(),
                0,
                10,
                10,
                0,
                false
        );

        for (var listener : button.getMouseListeners()) {
            listener.mouseEntered(event);
        }

        assertEquals(new Color(55, 75, 115), button.getBackground());
        assertEquals(Color.WHITE, button.getForeground());
    }

    @Test
    void createButtonMouseExitedShouldRestoreAppearance() throws Exception {
        Method method = SwingUI.class.getDeclaredMethod(
                "createButton",
                String.class
        );

        method.setAccessible(true);

        JButton button = (JButton) method.invoke(swingUI, "Тест");

        MouseEvent event = new MouseEvent(
                button,
                MouseEvent.MOUSE_EXITED,
                System.currentTimeMillis(),
                0,
                10,
                10,
                0,
                false
        );

        for (var listener : button.getMouseListeners()) {
            listener.mouseExited(event);
        }

        assertEquals(new Color(25, 35, 58), button.getBackground());
        assertEquals(new Color(220, 230, 245), button.getForeground());
    }

    @Test
    void checkGraphicsEnvironment() {
        System.out.println(
                "HEADLESS MODE: " +
                        GraphicsEnvironment.isHeadless()
        );
    }

    @Test
    void startShouldCreateDashboard() throws Exception {
        SwingUtilities.invokeAndWait(() -> swingUI.start());

        Field field = SwingUI.class.getDeclaredField("frame");
        field.setAccessible(true);

        JFrame frame = (JFrame) field.get(swingUI);

        assertNotNull(frame);
        assertEquals("Smart Dormitory | Dashboard", frame.getTitle());
        assertEquals(1200, frame.getWidth());
        assertEquals(750, frame.getHeight());
        assertEquals(JFrame.EXIT_ON_CLOSE, frame.getDefaultCloseOperation());
        assertTrue(frame.isVisible());

        assertEquals(11, countButtons(frame.getContentPane()));
        frame.dispose();
    }

    private int countButtons(Container container) {
        int count = 0;

        for (Component component : container.getComponents()) {
            if (component instanceof JButton) {
                count++;
            }

            if (component instanceof Container) {
                count += countButtons((Container) component);
            }
        }

        return count;
    }
}