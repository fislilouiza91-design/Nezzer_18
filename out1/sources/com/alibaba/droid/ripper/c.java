package com.alibaba.droid.ripper;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c {
    public static final <T extends c> T getServiceInstance(Class<T> cls) {
        d.a aVar;
        d dVar = d.f9368f;
        dVar.getClass();
        T t7 = (T) li.a.f14610b.a(cls);
        if (t7 == null && (aVar = dVar.f9374d) != null) {
            aVar.a(cls.getName());
        }
        return t7;
    }

    @Deprecated
    public void doInit(Application application, li.a aVar) {
        init(application);
    }

    public final Application getApplication() {
        return d.f9368f.f9372b;
    }

    public final e getRuntimeContext() {
        return d.f9368f.e();
    }

    public abstract void init(Application application);
}
