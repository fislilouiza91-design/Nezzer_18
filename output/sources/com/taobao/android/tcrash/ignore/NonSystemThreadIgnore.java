package com.taobao.android.tcrash.ignore;

import android.text.TextUtils;
import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public class NonSystemThreadIgnore implements UncaughtExceptionIgnore {
    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public String getName() {
        return "NonSystemThreadIgnore";
    }

    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public boolean uncaughtExceptionIgnore(Thread thread, Throwable th2) {
        Pattern patternCompile = Pattern.compile("Thread-\\d+");
        String name = thread.getName();
        return TextUtils.isEmpty(name) || patternCompile.matcher(name).find() || thread.isDaemon();
    }
}
