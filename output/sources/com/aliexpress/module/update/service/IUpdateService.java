package com.aliexpress.module.update.service;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.aliexpress.service.task.task.async.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IUpdateService extends c {
    public abstract void checkUpdate(Context context, a aVar);

    public abstract void checkUpdate(Context context, a aVar, boolean z12);

    public abstract int getDeviceLevel();

    public abstract int getDeviceScore();

    public abstract long getLastRemindElapseTime();

    public abstract int getNewDeviceLevel();
}
