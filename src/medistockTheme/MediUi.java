package medistockTheme;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;


public final class MediUi {

    private MediUi() {
    }

    public static class RoundedPanel extends JPanel {

        private final int radius;
        private final Color fill;
        private final Color border;

        public RoundedPanel(int radius, Color fill, Color border, LayoutManager layout) {
            super(layout);
            this.radius = radius;
            this.fill = fill;
            this.border = border;
            setOpaque(false);
        }

        public RoundedPanel(int radius, Color fill, LayoutManager layout) {
            this(radius, fill, null, layout);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            if (border != null) {
                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

   
    public static RoundedPanel card(LayoutManager layout) {
        return new RoundedPanel(MediColor.RADIUS, MediColor.SURFACE,
                MediColor.LINE, layout);
    }

   
    public static JPanel gradientSidebar() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
             
                g2.setPaint(new GradientPaint(
                        0, 0, MediColor.NAVY,
                        0, getHeight(), MediColor.NAVY_DARK));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(24, 15, 24, 15));
        panel.setPreferredSize(new Dimension(MediColor.SIDEBAR_WIDTH, 0));
        return panel;
    }

  
    public static class NavButton extends JButton {

        private boolean active;
        private boolean hover;

        public NavButton(String icon, String text) {
            super(icon + "   " + text);
            setFont(MediColor.FONT_NAV);
            setForeground(MediColor.NAV_TEXT);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(new EmptyBorder(11, 12, 11, 12));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        /** Call this when the page changes so exactly one item is highlighted. */
        public void setActive(boolean active) {
            this.active = active;
            setForeground(active ? Color.WHITE : MediColor.NAV_TEXT);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            if (active || hover) {
                g2.setColor(new Color(255, 255, 255, active ? 46 : 33));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
            if (active) {
                g2.setColor(MediColor.NAV_ACCENT);
                g2.fillRoundRect(0, 8, 3, getHeight() - 16, 3, 3);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static class RoundedButton extends JButton {

        private final Color fill;
        private final Color hoverFill;
        private final Color outline;
        private boolean hover;

        public RoundedButton(String text, Color fill, Color hoverFill,
                Color foreground, Color outline) {
            super(text);
            this.fill = fill;
            this.hoverFill = hoverFill;
            this.outline = outline;
            setFont(MediColor.FONT_BUTTON);
            setForeground(foreground);
            setBorder(new EmptyBorder(9, 13, 9, 13));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hover ? hoverFill : fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 9, 9);
            if (outline != null) {
                g2.setColor(outline);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 9, 9);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

  
    public static RoundedButton primaryButton(String text) {
        return new RoundedButton(text, MediColor.BLUE, MediColor.BLUE_HOVER,
                Color.WHITE, null);
    }

   
    public static RoundedButton ghostButton(String text) {
        return new RoundedButton(text, MediColor.SURFACE,
                new Color(248, 251, 255), MediColor.TEXT, MediColor.LINE);
    }

   
    public static RoundedButton softButton(String text) {
        return new RoundedButton(text, MediColor.SOFT_BLUE,
                new Color(216, 232, 252), new Color(29, 94, 168), null);
    }

  
    public static RoundedButton dangerButton(String text) {
        return new RoundedButton(text, MediColor.SURFACE, MediColor.DANGER_BG,
                MediColor.DANGER, new Color(240, 212, 215));
    }

  
    public static class PillLabel extends JLabel {

        private final Color background;

        public PillLabel(String text, Color background, Color foreground) {
            super(text);
            this.background = background;
            setForeground(foreground);
            setFont(new Font(MediColor.FONT_FAMILY, Font.BOLD, 7));
            setBorder(new EmptyBorder(4, 8, 4, 8));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(background);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                    getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static PillLabel pillGood(String text) {
        return new PillLabel(text, MediColor.SUCCESS_BG, MediColor.SUCCESS);
    }

    public static PillLabel pillLow(String text) {
        return new PillLabel(text, MediColor.WARNING_BG, MediColor.WARNING);
    }

    public static PillLabel pillBad(String text) {
        return new PillLabel(text, MediColor.DANGER_BG, MediColor.DANGER);
    }

    public static PillLabel pillBlue(String text) {
        return new PillLabel(text, MediColor.SOFT_BLUE, new Color(35, 99, 170));
    }

    public static PillLabel pillGray(String text) {
        return new PillLabel(text, MediColor.GRAY_BG, MediColor.GRAY_TEXT);
    }

  
    public static JTextField field(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(MediColor.FONT_BODY);
        field.setForeground(MediColor.TEXT);
        field.setBackground(MediColor.SURFACE);
        field.setBorder(new EmptyBorder(9, 11, 9, 11));
        field.putClientProperty("JTextField.placeholderText", placeholder);
        return field;
    }

 
    public static JLabel label(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    
    public static Component vgap(int px) {
        return javax.swing.Box.createVerticalStrut(px);
    }

   
    public static Component hgap(int px) {
        return javax.swing.Box.createHorizontalStrut(px);
    }
}
