package com.alibaba.motu.crashreporter;

import androidx.core.app.q;
import com.aliexpress.service.utils.x;
import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements UncaughtExceptionIgnore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f12670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f12671b;

    static {
        ArrayList arrayList = new ArrayList();
        f12670a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f12671b = arrayList2;
        arrayList2.add("firebase-iid-executor");
        arrayList.add("Thread-\\d+");
        arrayList.add("PriorityAsyncTask #\\d+");
        q.e("busi_threadpool-\\d+", "pool-\\d+-thread-\\d+", "AsyncTask #\\d+", "priority-thread-pool-\\d+", arrayList);
    }

    public final String getName() {
        return "DefaultNonSystemThreadIgnore";
    }

    public final boolean uncaughtExceptionIgnore(Thread thread, Throwable th2) {
        try {
            String name = thread.getName();
            if (!x.c(name) && !f12671b.contains(name)) {
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = f12670a;
                    if (i10 < arrayList.size()) {
                        try {
                            if (Pattern.compile((String) arrayList.get(i10)).matcher(name).find()) {
                                return true;
                            }
                            i10++;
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
