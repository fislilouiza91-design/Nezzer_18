package com.alibaba.droid.ripper;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {
    boolean loaded = false;

    public final Application getApplication() {
        return d.f11475f.f11479b;
    }

    public final e getRuntimeContext() {
        return d.f11475f.e();
    }

    public abstract boolean onLoad(Application application, e eVar);
}
