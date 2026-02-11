package com.github.nadiatarashkevich.ijpl233985;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import com.intellij.ui.jcef.JCEFHtmlPanel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

public class TestDialog extends DialogWrapper {

    private final Project project;
    private final String htmlText;

    public TestDialog(@NotNull Project project, String htmlText, boolean canBeParent) {
        super(project, canBeParent);

        this.project = project;
        this.htmlText = htmlText;

        setTitle("TestDialog");

        init();
    }

    @Override
    @Nullable
    protected JComponent createCenterPanel() {
        final JPanel panel = new JPanel(new BorderLayout());

        JCEFHtmlPanel jcefHtmlPanel = new JCEFHtmlPanel("about:blank");

        jcefHtmlPanel.setOpenLinksInExternalBrowser(true);

        jcefHtmlPanel.setHtml(buildApplyHtml(htmlText));

        panel.add(jcefHtmlPanel.getComponent());

        return panel;
    }


    static String buildApplyHtml(String htmlText) {
        if (htmlText == null) {
            return "";
        }

        if (htmlText.contains("<html") || htmlText.contains("</html>")) {
            return htmlText;
        }

        String template = "<html><style type=\"text/css\">a {\n" +
                "    cursor: pointer !important;\n" +
                "    text-decoration: none !important;\n" +

                "}\n" +
                "\n" +
                "a:hover {\n" +
                "    cursor: pointer !important;\n" +
                "    text-decoration: underline !important;\n" +
                "}</style><body>%s</body></html>";

        return String.format(template, htmlText);
    }


    @Override
    @SuppressWarnings("all")
    protected Action[] createActions() {
        return new Action[]{this.getOKAction()};
    }

    @Override
    protected void doOKAction() {
        super.doOKAction();
    }
}
