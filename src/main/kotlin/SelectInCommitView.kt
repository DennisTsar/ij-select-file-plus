package io.github.opletter

import com.intellij.ide.FileSelectInContext
import com.intellij.ide.SelectInManager
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.project.DumbAwareAction
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.openapi.wm.ToolWindowId

class SelectInCommitView : DumbAwareAction() {
    override fun actionPerformed(event: AnActionEvent) {
        val project = event.project ?: return
        val file = project.getOpenedFile() ?: return
        val context = FileSelectInContext(project, file)
        val selectInManager = SelectInManager.getInstance(project)
        val target = selectInManager.targetList.first { it.toolWindowId == ToolWindowId.COMMIT }
        target.selectIn(context, true)
    }
}

private fun Project.getOpenedFile(): VirtualFile? {
    val fileEditorManager = FileEditorManager.getInstance(this)
    return fileEditorManager.selectedTextEditor?.virtualFile
}