package org.itrace;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.progress.ProgressIndicator;
import com.intellij.openapi.progress.Task;
import org.jetbrains.annotations.NotNull;

public class ConnectionTaskP2 extends Task.Backgroundable {
    private Project project;

    public ConnectionTaskP2(@NotNull Project project) {
        super(project, "Connecting to iTrace Core (P2)", false); // "true" means the task can be canceled
        this.project = project;
    }

    @Override
    public void run(@NotNull ProgressIndicator indicator) {
        ConnectionSingletonP2 connection = ConnectionSingletonP2.getInstance();
        System.out.println("Established!");
        indicator.setText("Connection Established! Waiting for session start...");
        connection.ProcessCoreData(this.project, indicator);
    }
}
