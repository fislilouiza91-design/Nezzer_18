package com.taobao.message.sync.sdk.worker.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Login;
import com.taobao.message.sync.RebaseStatusHelper;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.pushandpullv2.AccsQueueHandler;
import com.taobao.message.sync.sdk.worker.SessionIdCatchup;
import com.taobao.message.sync.util.SyncContext;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SessionIdCatchupTask extends SyncCommandTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final SessionIdCatchup.Completion completion;
    private boolean deferred;
    private final AtomicBoolean finished;
    private boolean requested;

    public SessionIdCatchupTask(int i, int i2, String str, CommandSyncModel commandSyncModel, SyncContext syncContext, AccsQueueHandler accsQueueHandler, SessionIdCatchup.Completion completion) {
        super(i, i2, str, commandSyncModel, syncContext, accsQueueHandler);
        this.finished = new AtomicBoolean();
        this.completion = completion;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask, com.taobao.message.sync.sdk.worker.task.BaseSyncTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432352849")) {
            iSurgeon.surgeon$dispatch("1432352849", new Object[]{this, taskContext});
            return;
        }
        this.requested = false;
        try {
            String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
            if (this.completion.isActive() && Login.isLogin(identifier) && this.namespace == ConfigManager.getInstance().getEnvParamsProvider().getNamespace(identifier) && this.accountType == ConfigManager.getInstance().getLoginAdapter().getAccountType(identifier) && this.accountId.equals(ConfigManager.getInstance().getLoginAdapter().getUserId(identifier))) {
                boolean zIsRebasing = RebaseStatusHelper.isRebasing();
                this.deferred = zIsRebasing;
                if (zIsRebasing) {
                    taskContext.onComplete();
                    return;
                } else {
                    super.execute(taskContext);
                    return;
                }
            }
            finish(false);
            taskContext.onComplete();
        } catch (Exception e) {
            SessionIdDiagnostics.exception("catchup_execute", e, false);
            taskContext.onError();
            try {
                handleAccsQueue();
            } catch (Exception e2) {
                SessionIdDiagnostics.exception("catchup_resume_accs", e2, false);
            }
        }
    }

    public void finish(boolean z) {
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482137267")) {
            iSurgeon.surgeon$dispatch("1482137267", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.finished.compareAndSet(false, true)) {
            try {
                SessionIdCatchup.Completion completion = this.completion;
                if (!z || !this.requested || this.deferred) {
                    z2 = false;
                }
                completion.finish(z2);
                if (!this.deferred || RebaseStatusHelper.isRebasing()) {
                    return;
                }
                SyncSdkFacade.getInstance().resumeSessionIdCatchup(this.namespace, this.accountType, this.accountId);
            } catch (Exception e) {
                SessionIdDiagnostics.exception("catchup_callback", e, false);
            }
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask, com.taobao.message.sync.sdk.worker.task.BaseSyncTask, com.taobao.message.sync.sdk.worker.task.IMergeTaskV2
    public boolean isTaskSupportMerge() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184986848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-184986848", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask
    public void onNetworkRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214842700")) {
            iSurgeon.surgeon$dispatch("-214842700", new Object[]{this});
        } else {
            this.requested = true;
            SessionIdDiagnostics.record("catchup_network", "START");
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask
    public void onRebaseSkipped() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190019465")) {
            iSurgeon.surgeon$dispatch("1190019465", new Object[]{this});
        } else {
            this.deferred = true;
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.SyncCommandTask
    public Long requestSyncId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1113143930") ? (Long) iSurgeon.surgeon$dispatch("1113143930", new Object[]{this, str}) : SyncDataSource.getInstance().getLocalSyncId(this.namespace, this.accountType, this.accountId, str);
    }
}
