package androidx.p004work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.ForegroundInfo;
import androidx.p004work.ForegroundUpdater;
import androidx.p004work.Logger;
import androidx.p004work.WorkInfo;
import androidx.p004work.impl.WorkDatabase;
import androidx.p004work.impl.foreground.ForegroundProcessor;
import androidx.p004work.impl.foreground.SystemForegroundDispatcher;
import androidx.p004work.impl.model.WorkSpecDao;
import androidx.p004work.impl.utils.futures.SettableFuture;
import androidx.p004work.impl.utils.taskexecutor.TaskExecutor;
import java.util.UUID;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WorkForegroundUpdater implements ForegroundUpdater {
    private static final String TAG = Logger.tagWithPrefix("WMFgUpdater");
    final ForegroundProcessor mForegroundProcessor;
    private final TaskExecutor mTaskExecutor;
    final WorkSpecDao mWorkSpecDao;

    public WorkForegroundUpdater(@NonNull WorkDatabase workDatabase, @NonNull ForegroundProcessor foregroundProcessor, @NonNull TaskExecutor taskExecutor) {
        this.mForegroundProcessor = foregroundProcessor;
        this.mTaskExecutor = taskExecutor;
        this.mWorkSpecDao = workDatabase.workSpecDao();
    }

    @Override // androidx.p004work.ForegroundUpdater
    @NonNull
    public a<Void> setForegroundAsync(@NonNull final Context context, @NonNull final UUID uuid, @NonNull final ForegroundInfo foregroundInfo) {
        final SettableFuture settableFutureCreate = SettableFuture.create();
        this.mTaskExecutor.executeOnBackgroundThread(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!settableFutureCreate.isCancelled()) {
                        String string = uuid.toString();
                        WorkInfo.State state = WorkForegroundUpdater.this.mWorkSpecDao.getState(string);
                        if (state == null || state.isFinished()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        WorkForegroundUpdater.this.mForegroundProcessor.startForeground(string, foregroundInfo);
                        context.startService(SystemForegroundDispatcher.createNotifyIntent(context, string, foregroundInfo));
                    }
                    settableFutureCreate.set(null);
                } catch (Throwable th2) {
                    settableFutureCreate.setException(th2);
                }
            }
        });
        return settableFutureCreate;
    }
}
