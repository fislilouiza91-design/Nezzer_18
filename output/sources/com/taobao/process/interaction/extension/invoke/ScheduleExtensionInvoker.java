package com.taobao.process.interaction.extension.invoke;

import android.os.Handler;
import android.os.Looper;
import com.taobao.process.interaction.annotation.ThreadType;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import com.taobao.process.interaction.utils.executor.RVExecutorService;
import com.taobao.process.interaction.utils.log.PLogger;
import java.lang.reflect.Method;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ScheduleExtensionInvoker extends ExtensionInvoker {
    private static final String TAG = ":ExtensionInvoker:Schedule";
    private RVExecutorService mExecutorService;

    /* JADX INFO: renamed from: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$process$interaction$utils$executor$ExecutorType;

        static {
            int[] iArr = new int[ExecutorType.values().length];
            $SwitchMap$com$taobao$process$interaction$utils$executor$ExecutorType = iArr;
            try {
                iArr[ExecutorType.SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$process$interaction$utils$executor$ExecutorType[ExecutorType.UI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ScheduleExtensionInvoker(ExtensionInvoker extensionInvoker) {
        super(extensionInvoker);
        this.mExecutorService = (RVExecutorService) PRProxy.get(RVExecutorService.class);
    }

    @Override // com.taobao.process.interaction.extension.invoke.ExtensionInvoker
    public ExtensionInvoker.InvokeResult onInvoke(final Object obj, final Method method, final Object[] objArr) {
        System.currentTimeMillis();
        ThreadType threadType = (ThreadType) method.getAnnotation(ThreadType.class);
        ExecutorType executorTypeValue = threadType != null ? threadType.value() : ExecutorType.SYNC;
        int i12 = AnonymousClass4.$SwitchMap$com$taobao$process$interaction$utils$executor$ExecutorType[executorTypeValue.ordinal()];
        if (i12 == 1) {
            return ExtensionInvoker.InvokeResult.proceed();
        }
        if (i12 == 2) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                return ExtensionInvoker.InvokeResult.proceed();
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.1
                @Override // java.lang.Runnable
                public void run() {
                    ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                    scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                }
            });
            return ExtensionInvoker.InvokeResult.pending();
        }
        try {
            this.mExecutorService.getExecutor(executorTypeValue).execute(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.2
                @Override // java.lang.Runnable
                public void run() {
                    ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                    scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                }
            });
        } catch (RejectedExecutionException unused) {
            PLogger.e(TAG, "Reject execution, add task to worker thread");
            if (executorTypeValue == ExecutorType.NORMAL) {
                this.mExecutorService.getExecutor(ExecutorType.WORKER).execute(new Runnable() { // from class: com.taobao.process.interaction.extension.invoke.ScheduleExtensionInvoker.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ScheduleExtensionInvoker scheduleExtensionInvoker = ScheduleExtensionInvoker.this;
                        scheduleExtensionInvoker.proceedSafe(scheduleExtensionInvoker.targetExtensions, obj, method, objArr);
                    }
                });
            }
        } catch (Exception e12) {
            PLogger.e(TAG, "default execute exception:", e12);
        }
        return ExtensionInvoker.InvokeResult.pending();
    }
}
