package com.alibaba.droid.ripper;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f9368f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList<com.alibaba.droid.ripper.a> f9369g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9370h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f9373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f9374d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9371a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f9372b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, c> f9375e = new HashMap<>();

    public interface a {
        void a(String str);
    }

    public final void a(com.alibaba.droid.ripper.a aVar) {
        ArrayList<com.alibaba.droid.ripper.a> arrayList = f9369g;
        if (arrayList.contains(aVar)) {
            return;
        }
        int size = arrayList.size();
        if (size >= 0) {
            size = 0;
        }
        synchronized (arrayList) {
            arrayList.add(size, aVar);
        }
        if (f9370h) {
            f(aVar);
        }
    }

    public final void b(Application application) {
        if (this.f9372b == null && application == null) {
            throw new IllegalStateException("please invoke method setApplicationContext first in your Application.onCreate first");
        }
        if (application != null) {
            this.f9372b = application;
        }
        if (this.f9373c == null) {
            this.f9373c = new e();
        }
        li.c.a(this.f9372b);
        ArrayList<com.alibaba.droid.ripper.a> arrayList = li.c.f14614b;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<com.alibaba.droid.ripper.a> arrayList2 = f9369g;
            synchronized (arrayList2) {
                arrayList2.addAll(arrayList);
            }
        }
        if (!f9370h) {
            ArrayList<com.alibaba.droid.ripper.a> arrayList3 = f9369g;
            synchronized (arrayList3) {
                try {
                    Iterator<com.alibaba.droid.ripper.a> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        f(it.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f9370h = true;
    }

    public final String c() {
        return "allBaseModule: {" + TextUtils.join(",", f9369g) + "}, skipModuleClass: {" + TextUtils.join(",", this.f9371a) + "}";
    }

    public final synchronized c d(String str) {
        return this.f9375e.get(str);
    }

    public final e e() {
        if (this.f9373c == null) {
            this.f9373c = new e();
        }
        return this.f9373c;
    }

    public final void f(com.alibaba.droid.ripper.a aVar) {
        if (aVar == null) {
            return;
        }
        ArrayList arrayList = this.f9371a;
        if ((arrayList.isEmpty() || !arrayList.contains(aVar.getClass().getName())) && !aVar.loaded) {
            boolean zOnLoad = false;
            try {
                if (e().f9376a) {
                    SystemClock.uptimeMillis();
                    zOnLoad = aVar.onLoad(this.f9372b, e());
                    SystemClock.uptimeMillis();
                } else {
                    zOnLoad = aVar.onLoad(this.f9372b, e());
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (zOnLoad) {
                aVar.loaded = true;
            }
        }
    }
}
