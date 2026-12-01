package com.taobao.android.tcrash.core;

import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TCrashJvmFileBuilder {
    File build(Thread thread, Throwable th2, Map<String, Object> map);
}
