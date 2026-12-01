package com.alibaba.droid.ripper;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c {
    public static final <T extends c> T getServiceInstance(Class<T> cls) {
        d.a aVar;
        d dVar = d.f11475f;
        dVar.getClass();
        T t7 = (T) li.a.f60763b.a(cls);
        if (t7 == null && (aVar = dVar.f11481d) != null) {
            aVar.a(cls.getName());
        }
        return t7;
    }

    @Deprecated
    public void doInit(Application application, li.a aVar) {
        init(application);
    }

    public final Application getApplication() {
        return d.f11475f.f11479b;
    }

    public final e getRuntimeContext() {
        return d.f11475f.e();
    }

    public abstract void init(Application application);
}
