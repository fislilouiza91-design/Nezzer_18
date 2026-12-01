package com.alibaba.motu.crashreporter;

import androidx.core.app.q;
import com.aliexpress.service.utils.x;
import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements UncaughtExceptionIgnore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f14787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f14788b;

    static {
        ArrayList arrayList = new ArrayList();
        f14787a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f14788b = arrayList2;
        arrayList2.add("firebase-iid-executor");
        arrayList.add("Thread-\\d+");
        arrayList.add("PriorityAsyncTask #\\d+");
        q.e("busi_threadpool-\\d+", "pool-\\d+-thread-\\d+", "AsyncTask #\\d+", "priority-thread-pool-\\d+", arrayList);
    }

    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public final String getName() {
        return "DefaultNonSystemThreadIgnore";
    }

    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public final boolean uncaughtExceptionIgnore(Thread thread, Throwable th2) {
        try {
            String name = thread.getName();
            if (!x.c(name) && !f14788b.contains(name)) {
                int i12 = 0;
                while (true) {
                    ArrayList arrayList = f14787a;
                    if (i12 < arrayList.size()) {
                        try {
                            if (Pattern.compile((String) arrayList.get(i12)).matcher(name).find()) {
                                return true;
                            }
                            i12++;
                        } catch (Throwable unused) {
                        }
                    } else if (thread.isDaemon()) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused2) {
        }
    }
}
