package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a f46877b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f46878c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<Activity> f46879a = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f46878c) {
            try {
                for (Activity activity2 : this.f46879a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f46879a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f46878c) {
            this.f46879a.remove(activity);
        }
    }
}
