package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f46884c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f46885d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f46886a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Activity> f46887b = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f46885d) {
            try {
                for (Activity activity2 : this.f46887b) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f46887b.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f46885d) {
            this.f46887b.remove(activity);
        }
    }

    public void a(boolean z12) {
        this.f46886a.set(z12);
    }

    public AtomicBoolean a() {
        return this.f46886a;
    }
}
