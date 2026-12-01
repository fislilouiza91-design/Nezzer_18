package com.taobao.android.launcher.schedulers;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.taobao.android.job.core.DAGSchedulerConfig;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.job.core.helper.ThreadPoolHelpers;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.DAGExecutor;
import com.taobao.android.launcher.DAGExecutorParam;
import com.taobao.android.launcher.DAGExecutors;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.StageRunnable;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.report.ExecutionReporter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WindmillScheduler extends LaunchScheduler implements OnDemandReceiver, DAGExecutor.Interceptor {
    public WindmillScheduler(Configuration configuration, ILaunchRuntime iLaunchRuntime) {
        super(configuration, iLaunchRuntime);
    }

    @Override // com.taobao.android.launcher.DAGExecutor.Interceptor
    public boolean adjustParam(@NonNull DAGExecutorParam dAGExecutorParam) {
        return false;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public OnDemandReceiver asReceiver() {
        return this;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createActivityConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createConfig() {
        int iPoolSize = ThreadPoolHelpers.poolSize(0.0d);
        return new DAGSchedulerConfig<>(DAGExecutors.create("launcher", iPoolSize, iPoolSize, 5, this));
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createDemandConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onActivityCreated(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onAppCreated(Context context) {
        DAGStage<String, Void> dAGStageCreateStage = createStage("w-a-c");
        this.generator.genWindmillCreate(DAGTaskChain.from(dAGStageCreateStage));
        schedule(dAGStageCreateStage, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.WindmillScheduler.2
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(WindmillScheduler.this.getContext(), dAGStage, executionSummary);
            }
        });
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onAppCreatedBegin(Context context) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onBackground(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onBootFinished() {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onColdLogin() {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onFirstActivityCreated(Activity activity) {
        DAGStage<String, Void> dAGStageCreateStage = createStage("w-f-a");
        this.generator.genWindmillFirstActivity(DAGTaskChain.from(dAGStageCreateStage));
        schedule(dAGStageCreateStage, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.WindmillScheduler.3
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(WindmillScheduler.this.getContext(), dAGStage, executionSummary);
            }
        });
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onFirstActivityDestroyed(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onFirstActivityStarted(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onFirstActivityStopped(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onForeground(Activity activity) {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onIdle() {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onLogin() {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onLogout() {
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public void onSchemaWaked(Activity activity) {
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public void schedule() {
        DAGStage<String, Void> dAGStageCreateStage = createStage("w-a");
        this.generator.genWindmillAttach(DAGTaskChain.from(dAGStageCreateStage));
        schedule(dAGStageCreateStage, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.WindmillScheduler.1
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(WindmillScheduler.this.getContext(), dAGStage, executionSummary);
            }
        });
    }
}
