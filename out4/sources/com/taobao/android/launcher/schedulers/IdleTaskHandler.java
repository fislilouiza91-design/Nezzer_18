package com.taobao.android.launcher.schedulers;

import android.content.Context;
import androidx.annotation.NonNull;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.Constants;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.StageRunnable;
import com.taobao.android.launcher.common.api.switches.ILauncherSwitch;
import com.taobao.android.launcher.report.ExecutionReporter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class IdleTaskHandler implements Runnable {
    private final ILauncherSwitch LauncherSwitches;
    private final LaunchScheduler scheduler;

    public IdleTaskHandler(@NonNull LaunchScheduler launchScheduler, ILauncherSwitch iLauncherSwitch) {
        this.scheduler = launchScheduler;
        this.LauncherSwitches = iLauncherSwitch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        return this.scheduler.launchRuntime.getContext();
    }

    private void scheduleIdle() {
        if (this.LauncherSwitches.isStageSwitchOn(Constants.STAGE_MAIN_IDLE)) {
            Log.e(Constants.TAG_LIFE_CYCLE, "onIdled, but ignore because of switch m-idle", new Object[0]);
            return;
        }
        Log.e(Constants.TAG_LIFE_CYCLE, "onIdled", new Object[0]);
        long idleDelay = this.LauncherSwitches.getIdleDelay();
        if (idleDelay == 0) {
            idleDelay = 200;
        }
        DAGStage<String, Void> dAGStageCreateStage = this.scheduler.createStage(Constants.STAGE_MAIN_IDLE);
        this.scheduler.generator.genMainIdle(DAGTaskChain.from(dAGStageCreateStage));
        this.scheduler.schedule(dAGStageCreateStage, idleDelay, TimeUnit.MILLISECONDS, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.IdleTaskHandler.1
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(IdleTaskHandler.this.getContext(), dAGStage, executionSummary);
                IdleTaskHandler.this.scheduleIdle5s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleIdle10s() {
        Log.e(Constants.TAG_LIFE_CYCLE, "onIdled10s", new Object[0]);
        DAGStage<String, Void> dAGStageCreateStage = this.scheduler.createStage(Constants.STAGE_MAIN_IDLE_10s);
        this.scheduler.generator.genMainIdle10s(DAGTaskChain.from(dAGStageCreateStage));
        this.scheduler.schedule(dAGStageCreateStage, 5L, TimeUnit.SECONDS, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.IdleTaskHandler.3
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(IdleTaskHandler.this.getContext(), dAGStage, executionSummary);
                IdleTaskHandler.this.scheduleIdle15s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleIdle15s() {
        Log.e(Constants.TAG_LIFE_CYCLE, "onIdled15s", new Object[0]);
        DAGStage<String, Void> dAGStageCreateStage = this.scheduler.createStage(Constants.STAGE_MAIN_IDLE_15s);
        this.scheduler.generator.genMainIdle15s(DAGTaskChain.from(dAGStageCreateStage));
        this.scheduler.schedule(dAGStageCreateStage, 5L, TimeUnit.SECONDS, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.IdleTaskHandler.4
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(IdleTaskHandler.this.getContext(), dAGStage, executionSummary);
                IdleTaskHandler.this.scheduleIdle30s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleIdle30s() {
        Log.e(Constants.TAG_LIFE_CYCLE, "onIdled30s", new Object[0]);
        DAGStage<String, Void> dAGStageCreateStage = this.scheduler.createStage(Constants.STAGE_MAIN_IDLE_30s);
        this.scheduler.generator.genMainIdle30s(DAGTaskChain.from(dAGStageCreateStage));
        this.scheduler.schedule(dAGStageCreateStage, 15L, TimeUnit.SECONDS, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.IdleTaskHandler.5
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(IdleTaskHandler.this.getContext(), dAGStage, executionSummary);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleIdle5s() {
        Log.e(Constants.TAG_LIFE_CYCLE, "onIdled5s", new Object[0]);
        DAGStage<String, Void> dAGStageCreateStage = this.scheduler.createStage(Constants.STAGE_MAIN_IDLE_5s);
        this.scheduler.generator.genMainIdle5s(DAGTaskChain.from(dAGStageCreateStage));
        this.scheduler.schedule(dAGStageCreateStage, 5L, TimeUnit.SECONDS, new StageRunnable<String, Void>() { // from class: com.taobao.android.launcher.schedulers.IdleTaskHandler.2
            @Override // com.taobao.android.launcher.StageRunnable
            public void onComplete(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
                ExecutionReporter.reportDAGStage(IdleTaskHandler.this.getContext(), dAGStage, executionSummary);
                IdleTaskHandler.this.scheduleIdle10s();
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        scheduleIdle();
    }
}
