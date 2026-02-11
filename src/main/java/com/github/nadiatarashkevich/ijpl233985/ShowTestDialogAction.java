package com.github.nadiatarashkevich.ijpl233985;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import org.jetbrains.annotations.NotNull;

public class ShowTestDialogAction extends AnAction {

    public ShowTestDialogAction() {
        super("Show test");
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        // Ensure the toolbar shows text and no icon
        e.getPresentation().setText("Show test");
        e.getPresentation().setIcon(null);
    }

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        if (e.getProject() != null) {
            new TestDialog(e.getProject(), "<h1>Hello JCEF</h1><p>This is a test dialog with <b>HTML</b> content.</p><a href='https://www.jetbrains.com'>Open JetBrains</a>", true).show();
        }
    }
}
