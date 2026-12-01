package com.alibaba.droid.ripper;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {
    boolean loaded = false;

    public final Application getApplication() {
        return d.f9368f.f9372b;
    }

    public final e getRuntimeContext() {
        return d.f9368f.e();
    }

    public abstract boolean onLoad(Application application, e eVar);
}
