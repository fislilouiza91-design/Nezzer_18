package androidx.p004work.multiprocess;

import android.content.Context;
import android.taobao.windvane.extra.uc.m;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.Configuration;
import androidx.p004work.ListenableWorker;
import androidx.p004work.Logger;
import androidx.p004work.WorkerParameters;
import androidx.p004work.impl.WorkManagerImpl;
import androidx.p004work.impl.utils.futures.SettableFuture;
import androidx.p004work.impl.utils.taskexecutor.TaskExecutor;
import androidx.p004work.multiprocess.parcelable.ParcelConverters;
import androidx.p004work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.p004work.multiprocess.parcelable.ParcelableResult;
import androidx.p004work.multiprocess.parcelable.ParcelableWorkerParameters;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ListenableWorkerImpl extends IListenableWorkerImpl.Stub {
    static final String TAG = Logger.tagWithPrefix("ListenableWorkerImpl");
    static byte[] sEMPTY = new byte[0];
    static final Object sLock = new Object();
    final Configuration mConfiguration;
    final Context mContext;
    final Map<String, a<ListenableWorker.Result>> mFutureMap;
    final TaskExecutor mTaskExecutor;
    final WorkManagerImpl mWorkManager;

    public ListenableWorkerImpl(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        WorkManagerImpl workManagerImpl = WorkManagerImpl.getInstance(applicationContext);
        this.mWorkManager = workManagerImpl;
        this.mConfiguration = workManagerImpl.getConfiguration();
        this.mTaskExecutor = workManagerImpl.getWorkTaskExecutor();
        this.mFutureMap = new HashMap();
    }

    @NonNull
    private a<ListenableWorker.Result> executeWorkRequest(@NonNull String str, @NonNull String str2, @NonNull WorkerParameters workerParameters) {
        SettableFuture settableFutureCreate = SettableFuture.create();
        Logger logger = Logger.get();
        String str3 = TAG;
        logger.debug(str3, m.a("Tracking execution of ", str, " (", str2, ")"), new Throwable[0]);
        synchronized (sLock) {
            this.mFutureMap.put(str, settableFutureCreate);
        }
        ListenableWorker listenableWorkerCreateWorkerWithDefaultFallback = this.mConfiguration.getWorkerFactory().createWorkerWithDefaultFallback(this.mContext, str2, workerParameters);
        if (listenableWorkerCreateWorkerWithDefaultFallback == null) {
            String strC = android.taobao.windvane.embed.a.c("Unable to create an instance of ", str2);
            Logger.get().error(str3, strC, new Throwable[0]);
            settableFutureCreate.setException(new IllegalStateException(strC));
            return settableFutureCreate;
        }
        if (!(listenableWorkerCreateWorkerWithDefaultFallback instanceof RemoteListenableWorker)) {
            String strA = com.aliexpress.framework.base.a.a(str2, " does not extend ", RemoteListenableWorker.class.getName());
            Logger.get().error(str3, strA, new Throwable[0]);
            settableFutureCreate.setException(new IllegalStateException(strA));
            return settableFutureCreate;
        }
        try {
            settableFutureCreate.setFuture(((RemoteListenableWorker) listenableWorkerCreateWorkerWithDefaultFallback).startRemoteWork());
            return settableFutureCreate;
        } catch (Throwable th2) {
            settableFutureCreate.setException(th2);
            return settableFutureCreate;
        }
    }

    @Override // androidx.p004work.multiprocess.IListenableWorkerImpl
    public void interrupt(@NonNull byte[] bArr, @NonNull final IWorkManagerImplCallback iWorkManagerImplCallback) {
        final a<ListenableWorker.Result> aVarRemove;
        try {
            String string = ((ParcelableWorkerParameters) ParcelConverters.unmarshall(bArr, ParcelableWorkerParameters.CREATOR)).getId().toString();
            Logger.get().debug(TAG, "Interrupting work with id (" + string + ")", new Throwable[0]);
            synchronized (sLock) {
                aVarRemove = this.mFutureMap.remove(string);
            }
            if (aVarRemove != null) {
                this.mWorkManager.getWorkTaskExecutor().getBackgroundExecutor().execute(new Runnable() { // from class: androidx.work.multiprocess.ListenableWorkerImpl.2
                    @Override // java.lang.Runnable
                    public void run() {
                        aVarRemove.cancel(true);
                        ListenableCallback.ListenableCallbackRunnable.reportSuccess(iWorkManagerImplCallback, ListenableWorkerImpl.sEMPTY);
                    }
                });
            } else {
                ListenableCallback.ListenableCallbackRunnable.reportSuccess(iWorkManagerImplCallback, sEMPTY);
            }
        } catch (Throwable th2) {
            ListenableCallback.ListenableCallbackRunnable.reportFailure(iWorkManagerImplCallback, th2);
        }
    }

    @Override // androidx.p004work.multiprocess.IListenableWorkerImpl
    public void startWork(@NonNull byte[] bArr, @NonNull final IWorkManagerImplCallback iWorkManagerImplCallback) {
        try {
            ParcelableRemoteWorkRequest parcelableRemoteWorkRequest = (ParcelableRemoteWorkRequest) ParcelConverters.unmarshall(bArr, ParcelableRemoteWorkRequest.CREATOR);
            WorkerParameters workerParameters = parcelableRemoteWorkRequest.getParcelableWorkerParameters().toWorkerParameters(this.mWorkManager);
            final String string = workerParameters.getId().toString();
            String workerClassName = parcelableRemoteWorkRequest.getWorkerClassName();
            Logger.get().debug(TAG, "Executing work request (" + string + ", " + workerClassName + ")", new Throwable[0]);
            final a<ListenableWorker.Result> aVarExecuteWorkRequest = executeWorkRequest(string, workerClassName, workerParameters);
            aVarExecuteWorkRequest.addListener(new Runnable() { // from class: androidx.work.multiprocess.ListenableWorkerImpl.1
                /* JADX WARN: Code duplicated, block: B:50:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            ListenableCallback.ListenableCallbackRunnable.reportSuccess(iWorkManagerImplCallback, ParcelConverters.marshall(new ParcelableResult((ListenableWorker.Result) aVarExecuteWorkRequest.get())));
                            synchronized (ListenableWorkerImpl.sLock) {
                                ListenableWorkerImpl.this.mFutureMap.remove(string);
                            }
                        } catch (InterruptedException e10) {
                            e = e10;
                            ListenableCallback.ListenableCallbackRunnable.reportFailure(iWorkManagerImplCallback, e);
                            synchronized (ListenableWorkerImpl.sLock) {
                                ListenableWorkerImpl.this.mFutureMap.remove(string);
                            }
                        } catch (CancellationException e11) {
                            Logger.get().debug(ListenableWorkerImpl.TAG, "Worker (" + string + ") was cancelled", new Throwable[0]);
                            ListenableCallback.ListenableCallbackRunnable.reportFailure(iWorkManagerImplCallback, e11);
                            synchronized (ListenableWorkerImpl.sLock) {
                                ListenableWorkerImpl.this.mFutureMap.remove(string);
                            }
                        } catch (ExecutionException e12) {
                            e = e12;
                            ListenableCallback.ListenableCallbackRunnable.reportFailure(iWorkManagerImplCallback, e);
                            synchronized (ListenableWorkerImpl.sLock) {
                                ListenableWorkerImpl.this.mFutureMap.remove(string);
                            }
                        }
                    } catch (Throwable th2) {
                        synchronized (ListenableWorkerImpl.sLock) {
                            ListenableWorkerImpl.this.mFutureMap.remove(string);
                            throw th2;
                        }
                    }
                }
            }, this.mTaskExecutor.getBackgroundExecutor());
        } catch (Throwable th2) {
            ListenableCallback.ListenableCallbackRunnable.reportFailure(iWorkManagerImplCallback, th2);
        }
    }
}
