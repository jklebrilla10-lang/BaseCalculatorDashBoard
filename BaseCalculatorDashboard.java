package Prompt;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class BaseCalculatorDashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    
   
    public static class UiTheme {
        public static Color APP_BG          = new Color(11, 15, 23);    
        public static Color PANEL_BG        = new Color(20, 26, 38);     
        public static Color SURFACE_BG      = new Color(30, 41, 59);    
        public static Color ACCENT_GREEN    = new Color(16, 185, 129);  
        public static Color TEXT_MAIN       = new Color(248, 250, 252);  
        public static Color TEXT_MUTED      = new Color(148, 163, 184); 
        public static Color BORDER_COLOR    = new Color(51, 65, 85);  
        
        public static Font FONT_HEADER      = new Font("Segoe UI", Font.BOLD, 24);
        public static Font FONT_SECTION     = new Font("Segoe UI", Font.BOLD, 13);
        public static Font FONT_INTERFACE   = new Font("Segoe UI", Font.PLAIN, 12);
        public static Font FONT_MONOSPACE   = new Font("Consolas", Font.BOLD, 14);
        public static Font FONT_HERO_OUT    = new Font("Consolas", Font.BOLD, 22);
        
        public static int GRID_GAP          = 16;  
        public static int INTER_PADDING     = 8;   
    }
    
    private final BaseConverter logicEngine = new BaseConverter();

    private JTextField txtArithInput1;
    private JTextField txtArithInput2;
    private JComboBox<Integer> cbArithBase1;
    private JComboBox<Integer> cbArithBase2;
    private JComboBox<String> cbArithOp;
    
    private JLabel lblPreviewOut;
    private JTextField txtArithDecOut;
    private JTextField txtArithBinOut;
    private JTextField txtArithOctOut;
    private JTextField txtArithHexOut;
    
    private JTextField txtConvInput;
    private JComboBox<Integer> cbConvFrom;
    private JComboBox<Integer> cbConvTo;
    private JTextField txtConvPrimaryOut;
    
    private JTextField txtConvBinBreakdown;
    private JTextField txtConvOctBreakdown;
    private JTextField txtConvDecBreakdown;
    private JTextField txtConvHexBreakdown;
    
    private JTable tableHistory;
    private DefaultTableModel historyModel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                BaseCalculatorDashboard frame = new BaseCalculatorDashboard();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public BaseCalculatorDashboard() {
        setTitle("BASE MATRIX ENGINE — ENTERPRISE UTILITY TOOL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1240, 840);
        setMinimumSize(new Dimension(1150, 780));
        setLocationRelativeTo(null);
        
        JPanel contentPane = new JPanel();
        contentPane.setBackground(UiTheme.APP_BG);
        contentPane.setBorder(new EmptyBorder(18, 18, 18, 18));
        contentPane.setLayout(new BorderLayout(UiTheme.GRID_GAP, UiTheme.GRID_GAP));
        setContentPane(contentPane);

        JPanel panelHeader = createStyledPanel();
        panelHeader.setLayout(new BorderLayout(12, 6));
        ((GlowPanel) panelHeader).setPadding(16, 24, 16, 24);
        
        JPanel panelTitleText = new JPanel(new GridLayout(2, 1, 0, 4));
        panelTitleText.setOpaque(false);
        JLabel lblTitle = new JLabel("BASE CALCULATOR DASHBOARD");
        lblTitle.setFont(UiTheme.FONT_HEADER);
        lblTitle.setForeground(UiTheme.TEXT_MAIN);
        JLabel lblSubtitle = new JLabel("Arithmetic & Number Base Conversion System // Engineering Core v4.0.2");
        lblSubtitle.setFont(UiTheme.FONT_INTERFACE);
        lblSubtitle.setForeground(UiTheme.TEXT_MUTED);
        panelTitleText.add(lblTitle);
        panelTitleText.add(lblSubtitle);
        panelHeader.add(panelTitleText, BorderLayout.WEST);

        JPanel panelQuickRules = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panelQuickRules.setOpaque(false);
        panelQuickRules.add(createBadgeLabel("BIN", "0–1"));
        panelQuickRules.add(createBadgeLabel("OCT", "0–7"));
        panelQuickRules.add(createBadgeLabel("DEC", "0–9"));
        panelQuickRules.add(createBadgeLabel("HEX", "0–9, A–F"));
        panelHeader.add(panelQuickRules, BorderLayout.EAST);
        
        contentPane.add(panelHeader, BorderLayout.NORTH);

        JPanel panelCenterGrid = new JPanel(new GridLayout(1, 2, UiTheme.GRID_GAP, UiTheme.GRID_GAP));
        panelCenterGrid.setOpaque(false);
        contentPane.add(panelCenterGrid, BorderLayout.CENTER);

        Integer[] baseOptions = {2, 8, 10, 16};

        JPanel panelLeftEngine = createSectionPanel("01. MIXED-RADIX ARITHMETIC MULTIPLEXER");
        panelLeftEngine.setLayout(new BoxLayout(panelLeftEngine, BoxLayout.Y_AXIS));
        
        JPanel panelArithInputs = new JPanel(new GridBagLayout());
        panelArithInputs.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panelArithInputs.add(createFormLabel("INPUT VALUE 01"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.5;
        txtArithInput1 = createStyledTextField();
        panelArithInputs.add(txtArithInput1, gbc);
        gbc.gridx = 2; gbc.weightx = 0.3;
        cbArithBase1 = createStyledComboBox(baseOptions);
        cbArithBase1.setSelectedItem(10);
        panelArithInputs.add(cbArithBase1, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        panelArithInputs.add(createFormLabel("OPERATOR EXEC"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.5;
        cbArithOp = createStyledComboBox(new String[]{"+ (Addition)", "− (Subtraction)", "× (Multiplication)", "÷ (Division)"});
        panelArithInputs.add(cbArithOp, gbc);
        gbc.gridx = 2; gbc.weightx = 0.3;
        panelArithInputs.add(new JLabel(""), gbc); 

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        panelArithInputs.add(createFormLabel("INPUT VALUE 02"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.5;
        txtArithInput2 = createStyledTextField();
        panelArithInputs.add(txtArithInput2, gbc);
        gbc.gridx = 2; gbc.weightx = 0.3;
        cbArithBase2 = createStyledComboBox(baseOptions);
        cbArithBase2.setSelectedItem(10);
        panelArithInputs.add(cbArithBase2, gbc);

        panelLeftEngine.add(panelArithInputs);
        panelLeftEngine.add(Box.createVerticalStrut(12));

        JPanel panelArithButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, UiTheme.INTER_PADDING, 0));
        panelArithButtons.setOpaque(false);
        JButton btnArithCalc = createStyledButton("EXECUTE COMPUTE", UiTheme.ACCENT_GREEN, UiTheme.APP_BG);
        JButton btnArithClear = createStyledButton("RESET BUS", UiTheme.SURFACE_BG, UiTheme.TEXT_MAIN);
        JButton btnArithCopy = createStyledButton("COPY DEC OUT", UiTheme.SURFACE_BG, UiTheme.TEXT_MAIN);
        panelArithButtons.add(btnArithCalc);
        panelArithButtons.add(btnArithClear);
        panelArithButtons.add(btnArithCopy);
        panelLeftEngine.add(panelArithButtons);
        panelLeftEngine.add(Box.createVerticalStrut(16));

        JPanel panelArithOutputs = createCardSubPanel("SYNCHRONIZED OUTPUT MATRIX MONITOR");
        panelArithOutputs.setLayout(new GridBagLayout());
        GridBagConstraints gbcOut = new GridBagConstraints();
        gbcOut.fill = GridBagConstraints.HORIZONTAL;
        gbcOut.insets = new Insets(6, 8, 6, 8);

        gbcOut.gridx = 0; gbcOut.gridy = 0; gbcOut.gridwidth = 3;
        lblPreviewOut = new JLabel("Expression Preview: System idle. Awaiting instruction stack...");
        lblPreviewOut.setFont(UiTheme.FONT_INTERFACE);
        lblPreviewOut.setForeground(UiTheme.TEXT_MUTED);
        panelArithOutputs.add(lblPreviewOut, gbcOut);

        gbcOut.gridwidth = 1;
        String[] labels = {"DECIMAL (B10)", "BINARY (B02)", "OCTAL (B08)", "HEXADECIMAL (B16)"};
        JTextField[] fields = {
            txtArithDecOut = createOutputTextField(),
            txtArithBinOut = createOutputTextField(),
            txtArithOctOut = createOutputTextField(),
            txtArithHexOut = createOutputTextField()
        };

        for (int i = 0; i < labels.length; i++) {
            gbcOut.gridx = 0; gbcOut.gridy = i + 1; gbcOut.weightx = 0.25;
            panelArithOutputs.add(createFormLabel(labels[i]), gbcOut);
            gbcOut.gridx = 1; gbcOut.gridy = i + 1; gbcOut.weightx = 0.75;
            panelArithOutputs.add(fields[i], gbcOut);
        }
        panelLeftEngine.add(panelArithOutputs);
        panelCenterGrid.add(panelLeftEngine);

        JPanel panelRightEngine = createSectionPanel("02. MATRIX RADIX TRANSLATION MATRIX");
        panelRightEngine.setLayout(new BoxLayout(panelRightEngine, BoxLayout.Y_AXIS));

        JPanel panelConvInputs = new JPanel(new GridBagLayout());
        panelConvInputs.setOpaque(false);
        GridBagConstraints gbcC = new GridBagConstraints();
        gbcC.fill = GridBagConstraints.HORIZONTAL;
        gbcC.insets = new Insets(7, 5, 7, 5);

        gbcC.gridx = 0; gbcC.gridy = 0; gbcC.weightx = 0.25;
        panelConvInputs.add(createFormLabel("SOURCE BUFFER"), gbcC);
        gbcC.gridx = 1; gbcC.weightx = 0.75;
        txtConvInput = createStyledTextField();
        panelConvInputs.add(txtConvInput, gbcC);

        gbcC.gridx = 0; gbcC.gridy = 1;
        panelConvInputs.add(createFormLabel("INPUT RADIX"), gbcC);
        gbcC.gridx = 1;
        cbConvFrom = createStyledComboBox(baseOptions);
        cbConvFrom.setSelectedItem(10);
        panelConvInputs.add(cbConvFrom, gbcC);

        gbcC.gridx = 0; gbcC.gridy = 2;
        panelConvInputs.add(createFormLabel("TARGET RADIX"), gbcC);
        gbcC.gridx = 1;
        cbConvTo = createStyledComboBox(baseOptions);
        cbConvTo.setSelectedItem(16);
        panelConvInputs.add(cbConvTo, gbcC);

        panelRightEngine.add(panelConvInputs);
        panelRightEngine.add(Box.createVerticalStrut(12));

        JPanel panelConvButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, UiTheme.INTER_PADDING, 0));
        panelConvButtons.setOpaque(false);
        JButton btnConvRun = createStyledButton("TRANSLATE STRUCTURE", UiTheme.ACCENT_GREEN, UiTheme.APP_BG);
        JButton btnConvClear = createStyledButton("FLUSH MATRIX", UiTheme.SURFACE_BG, UiTheme.TEXT_MAIN);
        JButton btnConvCopy = createStyledButton("COPY PIPELINE", UiTheme.SURFACE_BG, UiTheme.TEXT_MAIN);
        panelConvButtons.add(btnConvRun);
        panelConvButtons.add(btnConvClear);
        panelConvButtons.add(btnConvCopy);
        panelRightEngine.add(panelConvButtons);
        panelRightEngine.add(Box.createVerticalStrut(16));

        JPanel panelConvOutputs = createCardSubPanel("HIGH-SPEED MATRIX TRANSLATION VISUALIZER");
        panelConvOutputs.setLayout(new GridBagLayout());
        GridBagConstraints gbcCOut = new GridBagConstraints();
        gbcCOut.fill = GridBagConstraints.HORIZONTAL;
        gbcCOut.insets = new Insets(5, 8, 5, 8);

        gbcCOut.gridx = 0; gbcCOut.gridy = 0; gbcCOut.weightx = 0.3;
        panelConvOutputs.add(createFormLabel("TARGET EVALUATION"), gbcCOut);
        gbcCOut.gridx = 1; gbcCOut.weightx = 0.7;
        txtConvPrimaryOut = createOutputTextField();
        txtConvPrimaryOut.setFont(UiTheme.FONT_HERO_OUT);
        txtConvPrimaryOut.setForeground(UiTheme.ACCENT_GREEN);
        panelConvOutputs.add(txtConvPrimaryOut, gbcCOut);

        gbcCOut.gridx = 0; gbcCOut.gridy = 1; gbcCOut.gridwidth = 2;
        JSeparator sep = new JSeparator();
        sep.setBackground(UiTheme.BORDER_COLOR);
        panelConvOutputs.add(sep, gbcCOut);
        gbcCOut.gridwidth = 1;

        String[] breakLabels = {"RADIX 02 MATRIX", "RADIX 08 MATRIX", "RADIX 10 MATRIX", "RADIX 16 MATRIX"};
        JTextField[] breakFields = {
            txtConvBinBreakdown = createOutputTextField(),
            txtConvOctBreakdown = createOutputTextField(),
            txtConvDecBreakdown = createOutputTextField(),
            txtConvHexBreakdown = createOutputTextField()
        };

        for (int i = 0; i < breakLabels.length; i++) {
            gbcCOut.gridx = 0; gbcCOut.gridy = i + 2; gbcCOut.weightx = 0.3;
            panelConvOutputs.add(createFormLabel(breakLabels[i]), gbcCOut);
            gbcCOut.gridx = 1; gbcCOut.gridy = i + 2; gbcCOut.weightx = 0.7;
            panelConvOutputs.add(breakFields[i], gbcCOut);
        }
        panelRightEngine.add(panelConvOutputs);
        panelCenterGrid.add(panelRightEngine);

        JPanel panelLowerGrid = new JPanel(new GridLayout(1, 2, UiTheme.GRID_GAP, UiTheme.GRID_GAP));
        panelLowerGrid.setOpaque(false);
        panelLowerGrid.setPreferredSize(new Dimension(1100, 200));
        contentPane.add(panelLowerGrid, BorderLayout.SOUTH);

        JPanel panelTips = createSectionPanel("03. CRITICAL VALIDATION & RADIX BOUNDARIES");
        panelTips.setLayout(new BorderLayout());
        JTextArea txtTips = new JTextArea();
        txtTips.setEditable(false);
        txtTips.setBackground(UiTheme.PANEL_BG);
        txtTips.setForeground(UiTheme.TEXT_MUTED);
        txtTips.setFont(UiTheme.FONT_INTERFACE);
        txtTips.setMargin(new Insets(8, 8, 8, 8));
        txtTips.setText(
            ">> RADIX CONSTRAINT BOUNDARY MONITOR:\n" +
            "   [B2]  BINARY SYSTEM       :: Characters checked strictly within range [0 - 1]\n" +
            "   [B8]  OCTAL SYSTEM        :: Characters checked strictly within range [0 - 7]\n" +
            "   [B10] DECIMAL SYSTEM      :: Characters checked strictly within range [0 - 9]\n" +
            "   [B16] HEXADECIMAL SYSTEM  :: Alphanumeric characters evaluated within [0-9, A-F]\n\n" +
            ">> EXCEPTION CONTROLS: Arithmetic calculations intercept division by zero inputs.\n" +
            ">> DATA PIPELINES: Use clipboard buffers to copy calculation streams to external terminals."
        );
        panelTips.add(txtTips, BorderLayout.CENTER);
        panelLowerGrid.add(panelTips);

        JPanel panelHistory = createSectionPanel("04. AUDIT LOG & PIPELINE TRANSACTION HISTORY");
        panelHistory.setLayout(new BorderLayout(6, 6));

        String[] columns = {"TIMESTAMP LOG", "TRANSACTION ROUTE SUMMARY", "PAYLOAD VALUE"};
        historyModel = new DefaultTableModel(columns, 0);
        tableHistory = new JTable(historyModel);
        tableHistory.setBackground(UiTheme.APP_BG);
        tableHistory.setForeground(UiTheme.TEXT_MAIN);
        tableHistory.setFont(UiTheme.FONT_MONOSPACE);
        tableHistory.setRowHeight(22);
        tableHistory.setSelectionBackground(UiTheme.SURFACE_BG);
        tableHistory.setSelectionForeground(UiTheme.ACCENT_GREEN);
        
        JTableHeader tableHeader = tableHistory.getTableHeader();
        tableHeader.setBackground(UiTheme.SURFACE_BG);
        tableHeader.setForeground(UiTheme.TEXT_MAIN);
        tableHeader.setFont(UiTheme.FONT_SECTION);
        tableHistory.setFillsViewportHeight(true);
        
        JScrollPane scrollHistory = new JScrollPane(tableHistory);
        scrollHistory.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER_COLOR));
        panelHistory.add(scrollHistory, BorderLayout.CENTER);

        JPanel panelHistActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, UiTheme.INTER_PADDING, 0));
        panelHistActions.setOpaque(false);
        JButton btnDeleteRecord = createStyledButton("PURGE INDEX", UiTheme.SURFACE_BG, UiTheme.TEXT_MAIN);
        JButton btnClearAllHist = createStyledButton("FLUSH ALL TRANSACTION LOGS", UiTheme.SURFACE_BG, UiTheme.ACCENT_GREEN);
        panelHistActions.add(btnDeleteRecord);
        panelHistActions.add(btnClearAllHist);
        panelHistory.add(panelHistActions, BorderLayout.SOUTH);

        panelLowerGrid.add(panelHistory);


        btnArithCalc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String val1 = txtArithInput1.getText().trim();
                String val2 = txtArithInput2.getText().trim();
                int base1 = (int) cbArithBase1.getSelectedItem();
                int base2 = (int) cbArithBase2.getSelectedItem();
                String fullOp = (String) cbArithOp.getSelectedItem();
                String opSymbol = fullOp.substring(0, 1);

                if (val1.isEmpty() || val2.isEmpty()) {
                    showSystemError("Input fields cannot register null values inside the instruction stream.");
                    return;
                }
                if (!logicEngine.validateInput(val1, base1)) {
                    showSystemError("Syntax error: INPUT 01 characters break compliance for Radix (" + base1 + ").");
                    return;
                }
                if (!logicEngine.validateInput(val2, base2)) {
                    showSystemError("Syntax error: INPUT 02 characters break compliance for Radix (" + base2 + ").");
                    return;
                }

                try {
                    String resultDecStr = logicEngine.performArithmetic(val1, val2, base1, base2, opSymbol);
                    long resDecimal = Long.parseLong(resultDecStr);

                    txtArithDecOut.setText(resultDecStr);
                    txtArithBinOut.setText(Long.toBinaryString(resDecimal));
                    txtArithOctOut.setText(Long.toOctalString(resDecimal));
                    txtArithHexOut.setText(Long.toHexString(resDecimal).toUpperCase(Locale.ROOT));

                    String visualExpr = String.format("%s (B%d) %s %s (B%d)", val1, base1, opSymbol, val2, base2);
                    lblPreviewOut.setText("Expression Preview: " + visualExpr);

                    addHistory(visualExpr, resultDecStr + " [DEC]");
                } catch (ArithmeticException ex) {
                    showSystemError("ALU Mathematical Operation Intercept: " + ex.getMessage());
                } catch (Exception ex) {
                    showSystemError("Instruction Stream Processing Failure: " + ex.getMessage());
                }
            }
        });

        btnConvRun.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputVal = txtConvInput.getText().trim();
                int fromBase = (int) cbConvFrom.getSelectedItem();
                int toBase = (int) cbConvTo.getSelectedItem();

                if (inputVal.isEmpty()) {
                    showSystemError("Radix transformation input buffer cannot register a null value.");
                    return;
                }
                if (!logicEngine.validateInput(inputVal, fromBase)) {
                    showSystemError("Syntax Error: Matrix input characters break structural validation rules for Radix " + fromBase);
                    return;
                }

                try {
                    long decimalVal = logicEngine.convertToDecimal(inputVal, fromBase);
                    
                    String primaryConverted = Long.toString(decimalVal, toBase).toUpperCase(Locale.ROOT);
                    txtConvPrimaryOut.setText(primaryConverted);

                    txtConvBinBreakdown.setText(Long.toBinaryString(decimalVal));
                    txtConvOctBreakdown.setText(Long.toOctalString(decimalVal));
                    txtConvDecBreakdown.setText(Long.toString(decimalVal));
                    txtConvHexBreakdown.setText(Long.toHexString(decimalVal).toUpperCase(Locale.ROOT));

                    String historySummary = String.format("RADIX TRANSLATE: %s (B%d) → B%d", inputVal, fromBase, toBase);
                    addHistory(historySummary, primaryConverted);
                } catch (Exception ex) {
                    showSystemError("Radix Translation Matrix Failure: " + ex.getMessage());
                }
            }
        });

        btnArithClear.addActionListener(e -> {
            txtArithInput1.setText("");
            txtArithInput2.setText("");
            txtArithDecOut.setText("");
            txtArithBinOut.setText("");
            txtArithOctOut.setText("");
            txtArithHexOut.setText("");
            lblPreviewOut.setText("Expression Preview: System idle. Awaiting instruction stack...");
        });

        btnConvClear.addActionListener(e -> {
            txtConvInput.setText("");
            txtConvPrimaryOut.setText("");
            txtConvBinBreakdown.setText("");
            txtConvOctBreakdown.setText("");
            txtConvDecBreakdown.setText("");
            txtConvHexBreakdown.setText("");
        });

        btnArithCopy.addActionListener(e -> copyToClipboard(txtArithDecOut.getText(), "Arithmetic data stream"));
        btnConvCopy.addActionListener(e -> copyToClipboard(txtConvPrimaryOut.getText(), "Radix transaction payload"));

        btnDeleteRecord.addActionListener(e -> {
            int selectedRow = tableHistory.getSelectedRow();
            if (selectedRow != -1) {
                historyModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Action Aborted: Select a transaction row matrix index to drop.", "Compliance Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnClearAllHist.addActionListener(e -> historyModel.setRowCount(0));
    }

  
    public void addHistory(String operation, String result) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss.S"));
        historyModel.insertRow(0, new Object[]{timestamp, operation, result});
    }

    private void showSystemError(String errorMessage) {
        JOptionPane.showMessageDialog(this, "ERROR ENGINE ENCOUNTER: " + errorMessage, "Execution Framework Error", JOptionPane.ERROR_MESSAGE);
    }

    private void copyToClipboard(String payload, String identifier) {
        if (payload == null || payload.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pipeline Error: Absolute null data cannot pass out to clipboard.", "System Clipboard Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(payload), null);
        JOptionPane.showMessageDialog(this, identifier + " successfully piped out to system clipboard registry.", "Pipeline Broadcast", JOptionPane.INFORMATION_MESSAGE);
    }

    private JPanel createStyledPanel() {
        GlowPanel p = new GlowPanel();
        p.setBackground(UiTheme.PANEL_BG);
        return p;
    }

    private JPanel createSectionPanel(String headerTitle) {
        JPanel panel = createStyledPanel();
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UiTheme.BORDER_COLOR, 1), 
            " " + headerTitle + " ", 
            TitledBorder.LEFT, 
            TitledBorder.TOP, 
            UiTheme.FONT_SECTION, 
            UiTheme.TEXT_MAIN
        ));
        return panel;
    }

    private JPanel createCardSubPanel(String title) {
        JPanel p = new JPanel();
        p.setBackground(UiTheme.APP_BG);
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UiTheme.BORDER_COLOR, 1), 
            " " + title + " ", 
            TitledBorder.LEFT, 
            TitledBorder.TOP, 
            UiTheme.FONT_SECTION, 
            UiTheme.TEXT_MUTED
        ));
        return p;
    }

    private JLabel createFormLabel(String content) {
        JLabel lbl = new JLabel(content);
        lbl.setFont(UiTheme.FONT_SECTION);
        lbl.setForeground(UiTheme.TEXT_MUTED);
        return lbl;
    }

    private JLabel createBadgeLabel(String labelKey, String rangeLimit) {
        JLabel label = new JLabel("<html><body style='padding: 4px 8px; background-color: " + 
                String.format("#%02x%02x%02x", UiTheme.SURFACE_BG.getRed(), UiTheme.SURFACE_BG.getGreen(), UiTheme.SURFACE_BG.getBlue()) + 
                "; border: 1px solid " + String.format("#%02x%02x%02x", UiTheme.BORDER_COLOR.getRed(), UiTheme.BORDER_COLOR.getGreen(), UiTheme.BORDER_COLOR.getBlue()) + ";'>" +
                "<span style='color: #94A3B8; font-family: monospace;'>" + labelKey + ":</span> " +
                "<b style='color: #F8FAFC; font-family: monospace;'>" + rangeLimit + "</b></body></html>");
        label.setFont(UiTheme.FONT_INTERFACE);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(UiTheme.SURFACE_BG);
        tf.setForeground(UiTheme.TEXT_MAIN);
        tf.setCaretColor(UiTheme.TEXT_MAIN);
        tf.setFont(UiTheme.FONT_MONOSPACE);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UiTheme.BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        return tf;
    }

    private JTextField createOutputTextField() {
        JTextField tf = createStyledTextField();
        tf.setEditable(false);
        tf.setBackground(UiTheme.PANEL_BG);
        tf.setForeground(UiTheme.TEXT_MAIN);
        return tf;
    }

    private <T> JComboBox<T> createStyledComboBox(T[] options) {
        JComboBox<T> cb = new JComboBox<>(options);
        cb.setBackground(UiTheme.SURFACE_BG);
        cb.setForeground(UiTheme.TEXT_MAIN);
        cb.setFont(UiTheme.FONT_MONOSPACE);
        cb.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER_COLOR, 1));
        return cb;
    }

    private JButton createStyledButton(String text, Color backgroundGlow, Color textForeground) {
        JButton btn = new JButton(text);
        btn.setFont(UiTheme.FONT_SECTION);
        btn.setBackground(backgroundGlow);
        btn.setForeground(textForeground);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(backgroundGlow.darker(), 1),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        return btn;
    }

    private static class GlowPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        public void setPadding(int top, int left, int bottom, int right) {
            this.setBorder(BorderFactory.createEmptyBorder(top, left, bottom, right));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            super.paintComponent(g2d);
            g2d.dispose();
        }
    }

    public static class BaseConverter {

        public boolean validateInput(String value, int base) {
            if (value == null || value.isEmpty()) return false;
            String cleanStr = value.toUpperCase(Locale.ROOT);
            for (int i = 0; i < cleanStr.length(); i++) {
                int digitVal = Character.digit(cleanStr.charAt(i), base);
                if (digitVal == -1) return false;
            }
            return true;
        }

        public long convertToDecimal(String value, int base) {
            return Long.parseLong(value, base);
        }

        public String convertFromDecimal(long value, int targetBase) {
            return Long.toString(value, targetBase).toUpperCase(Locale.ROOT);
        }

        public String performArithmetic(String n1, String n2, int b1, int b2, String op) throws ArithmeticException {
            long term1 = convertToDecimal(n1, b1);
            long term2 = convertToDecimal(n2, b2);
            long outputPayload = 0;

            switch (op) {
                case "+": outputPayload = term1 + term2; break;
                case "−":
                case "-": outputPayload = term1 - term2; break;
                case "×":
                case "*": outputPayload = term1 * term2; break;
                case "÷":
                case "/":
                    if (term2 == 0) throw new ArithmeticException("Division by absolute zero is undefined across system fields.");
                    outputPayload = term1 / term2;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator parsing mismatch: " + op);
            }
            return Long.toString(outputPayload);
        }
    }
}