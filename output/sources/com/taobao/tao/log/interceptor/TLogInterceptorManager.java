package com.taobao.tao.log.interceptor;

import aa0.z0;
import android.content.Context;
import android.os.Process;
import android.preference.PreferenceManager;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogConstant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogInterceptorManager {
    private static final String TAG = "TLogInterceptorManager";
    private static final long pid = Process.myPid();
    private static List<ITLogWriteCallback> writeCallbacks = null;
    private static List<ISpanLogCallback> spanLogCallbacks = null;
    private static ThreadPoolExecutor interceptorExecutor = null;

    public static synchronized void addSpanCallback(Context context, ISpanLogCallback iSpanLogCallback) {
        try {
            if (isInterceptorEnable(context)) {
                if (iSpanLogCallback != null) {
                    if (spanLogCallbacks == null) {
                        spanLogCallbacks = new CopyOnWriteArrayList();
                        initExecutor();
                    }
                    spanLogCallbacks.add(iSpanLogCallback);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void addWriteCallback(Context context, ITLogWriteCallback iTLogWriteCallback) {
        try {
            if (isInterceptorEnable(context)) {
                if (iTLogWriteCallback != null) {
                    if (writeCallbacks == null) {
                        writeCallbacks = new CopyOnWriteArrayList();
                        initExecutor();
                    }
                    writeCallbacks.add(iTLogWriteCallback);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void destroyExecutor() {
        try {
            ThreadPoolExecutor threadPoolExecutor = interceptorExecutor;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                return;
            }
            interceptorExecutor.shutdown();
        } catch (Exception unused) {
        }
    }

    private static void initExecutor() {
        try {
            ThreadPoolExecutor threadPoolExecutor = interceptorExecutor;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new e());
                interceptorExecutor = threadPoolExecutor2;
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
            }
        } catch (Exception unused) {
        }
    }

    private static boolean isInterceptorEnable(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(TLogConstant.TLOG_INTERCEPT_ENABLE, TLogConfig.isInterceptEnable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$2(Runnable runnable) {
        Thread thread = new Thread(runnable, "tlog-interceptor");
        thread.setPriority(1);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onWriteRawLog$0(ITLogWriteCallback iTLogWriteCallback, long j12, long j13, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3) {
        try {
            iTLogWriteCallback.onLogWrite(j12, pid, j13, logLevel, logCategory, str, str2, str3);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onWriteSpanFinish$1(ISpanLogCallback iSpanLogCallback, Span span) {
        try {
            iSpanLogCallback.onSpanFinish(span);
        } catch (Exception unused) {
        }
    }

    public static void onWriteRawLog(LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3) {
        onWriteRawLog(-1L, -1L, logLevel, logCategory, str, str2, str3);
    }

    public static void onWriteSpanFinish(Span span) {
        List<ISpanLogCallback> list = spanLogCallbacks;
        if (list == null) {
            return;
        }
        for (ISpanLogCallback iSpanLogCallback : list) {
            if (iSpanLogCallback != null) {
                interceptorExecutor.execute(new com.alibaba.aliexpress.android.search.activate.nav.view.a(iSpanLogCallback, span, 3));
            }
        }
    }

    public static void onWriteTraceLog(LogLevel logLevel, String str, String str2, String str3, String str4, String str5, long j12, String str6, String str7, String str8, int i12, String str9, String str10) {
        if (writeCallbacks == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str6);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(i12);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(str10);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(str7);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(str8);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(j12);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(str9);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        sb2.append(str3);
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        onWriteRawLog(-1L, -1L, logLevel, LogCategory.TraceEventLog, str2, str, z0.b(sb2, str4, TLogConstant.CONTENT_FIELD_SEPARATOR));
    }

    public static synchronized void removeTraceCallback(ISpanLogCallback iSpanLogCallback) {
        if (iSpanLogCallback != null) {
            List<ISpanLogCallback> list = spanLogCallbacks;
            if (list != null) {
                list.remove(iSpanLogCallback);
                if (spanLogCallbacks.isEmpty()) {
                    spanLogCallbacks = null;
                    destroyExecutor();
                }
            }
        }
    }

    public static synchronized void removeWriteCallback(ITLogWriteCallback iTLogWriteCallback) {
        if (iTLogWriteCallback != null) {
            List<ITLogWriteCallback> list = writeCallbacks;
            if (list != null) {
                list.remove(iTLogWriteCallback);
                if (writeCallbacks.isEmpty()) {
                    writeCallbacks = null;
                    destroyExecutor();
                }
            }
        }
    }

    public static void onWriteRawLog(long j12, long j13, final LogLevel logLevel, final LogCategory logCategory, final String str, final String str2, final String str3) {
        final long jMyTid;
        try {
            List<ITLogWriteCallback> list = writeCallbacks;
            if (list == null) {
                return;
            }
            for (final ITLogWriteCallback iTLogWriteCallback : list) {
                if (iTLogWriteCallback != null) {
                    if (j12 == -1) {
                        try {
                            jMyTid = Process.myTid();
                        } catch (Exception unused) {
                        }
                    } else {
                        jMyTid = j12;
                    }
                    final long jCurrentTimeMillis = j13 == -1 ? System.currentTimeMillis() : j13;
                    interceptorExecutor.execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLogInterceptorManager.lambda$onWriteRawLog$0(iTLogWriteCallback, jCurrentTimeMillis, jMyTid, logLevel, logCategory, str, str2, str3);
                        }
                    });
                }
            }
        } catch (Exception unused2) {
        }
    }
}
