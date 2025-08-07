package com.sqherd.fancydiagrams.treestructure

import com.intellij.ide.projectView.TreeStructureProvider
import com.intellij.ide.projectView.ViewSettings
import com.intellij.ide.projectView.impl.nodes.PsiDirectoryNode
import com.intellij.ide.projectView.impl.nodes.PsiFileNode
import com.intellij.ide.util.treeView.AbstractTreeNode
import com.intellij.lang.html.HTMLLanguage
import com.intellij.lang.xml.XMLLanguage
import com.intellij.model.psi.impl.allDeclarations
import com.intellij.openapi.diagnostic.logger
import com.intellij.psi.PsiDirectory
import com.intellij.psi.PsiFile
import org.jetbrains.annotations.Unmodifiable

class FancyDiagrammTreeStructureProvider: TreeStructureProvider {
    fun printDeclarationsRecursively(dir: PsiDirectory) {
        for (file in dir.files) {
            this.printDeclarations(file);
        }
        for (subDir in dir.subdirectories) {
            this.printDeclarationsRecursively(subDir);
        }
    }

    fun printDeclarations(file: PsiFile) {
        for (dec in file.children) {
            if (dec !is PsiElement)
            logger<FancyDiagrammTreeStructureProvider>().info("File: ${file.name}, Children class: ${dec.javaClass}");
        }
    }

    override fun modify(
        p0: AbstractTreeNode<*>,
        children: Collection<AbstractTreeNode<*>>,
        p2: ViewSettings?
    ): @Unmodifiable Collection<AbstractTreeNode<*>?> {
        val nodes = ArrayList<AbstractTreeNode<*>>();
        for (child in children) {
            if (child !is PsiFileNode) {
                if (child is PsiDirectoryNode) {
                    this.printDeclarationsRecursively(child.value);
                }
                nodes.add(child);
                continue;
            }
            this.printDeclarations(child.value);
            nodes.add(child);
        }
        return nodes;
    }
}