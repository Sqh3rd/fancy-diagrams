package com.sqherd.fancydiagrams.toolwindow

import com.intellij.openapi.diagnostic.thisLogger
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.psi.PsiFile
import com.intellij.psi.PsiManager
import com.intellij.ui.content.ContentFactory
import java.awt.BorderLayout
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JPanel

class FancyDiagramWindowFactory : ToolWindowFactory {
    override fun createToolWindowContent(
        project: Project,
        toolWindow: ToolWindow
    ) {
        val psiManager = PsiManager.getInstance(project);
        val fancyDiagramWindowContent = FancyDiagramWindowContent(project, toolWindow);
        val content =
            ContentFactory.getInstance().createContent(fancyDiagramWindowContent.contentPanel, "", false);
        toolWindow.contentManager.addContent(content);
    }

    private class FancyDiagramWindowContent {
        val contentPanel = JPanel();

        constructor(project: Project, toolWindow: ToolWindow) {
            contentPanel.layout = BorderLayout(0, 20);
            contentPanel.border = BorderFactory.createEmptyBorder(40, 0, 0, 0);
            contentPanel.add(createContentPanel(project));
        }

        fun createContentPanel(project: Project): JPanel {
            val mainPanel = JPanel();
            return mainPanel
        }
    }
}