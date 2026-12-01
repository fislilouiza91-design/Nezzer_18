package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f46888b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f46889c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Activity> f46890a = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f46889c) {
            try {
                for (Activity activity2 : this.f46890a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f46890a.add(activity);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f46889c) {
            this.f46890a.remove(activity);
        }
    }
}
