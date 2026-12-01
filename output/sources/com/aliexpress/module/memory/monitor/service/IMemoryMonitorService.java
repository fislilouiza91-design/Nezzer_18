package com.aliexpress.module.memory.monitor.service;

import androidx.annotation.Nullable;
import com.alibaba.droid.ripper.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IMemoryMonitorService extends c {
    public abstract void tryKillPageStack(@Nullable String str);
}
