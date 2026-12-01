package com.taobao.process.interaction.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DefaultImpl("com.taobao.process.interaction.DefaultEnvironmentImpl")
public interface PREnvironmentService extends Proxiable {
    String defaultPlatform();

    Application getApplicationContext();

    int getLpid();

    String getProcessName();

    WeakReference<Activity> getTopActivity();

    boolean isForeground(Context context);
}
