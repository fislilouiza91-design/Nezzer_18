package com.aliexpress.module.windvane.service;

import android.app.Application;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import androidx.annotation.Nullable;
import com.alibaba.droid.ripper.c;
import com.aliexpress.common.config.EnvConfig;
import org.jetbrains.annotations.NotNull;
import y.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IWindvaneService extends c {
    public abstract e getUcInitParams(Context context, String str);

    public abstract void initWindVane(Application application, EnvConfig envConfig);

    public abstract boolean isUcInstalled();

    public abstract void registerAeMtopWvPlugin();

    public abstract void registerPlugin(@Nullable String str, @NotNull String str2, Class<? extends WVApiPlugin> cls);
}
