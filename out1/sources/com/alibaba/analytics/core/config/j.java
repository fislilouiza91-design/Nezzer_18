package com.alibaba.analytics.core.config;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f8915a = new HashMap();

    public static synchronized void a() {
        for (Map.Entry entry : f8915a.entrySet()) {
            b((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static synchronized void b(String str, String str2) {
        try {
            Context context = fh.c.E.f13359b;
            if (context == null) {
                context = fh.a.a().f13349a;
            }
            if (context == null) {
                return;
            }
            if (!TextUtils.isEmpty(str2) && str2.length() > 100000) {
                return;
            }
            f8915a.put(str, str2);
            String packageName = context.getPackageName();
            ph.e.f("UTConfigMgr", "postServerConfig packageName", packageName, "key", str, "value", str2);
            Intent intent = new Intent("com.alibaba.analytics.config.change");
            intent.setPackage(packageName);
            intent.putExtra("key", str);
            intent.putExtra("value", str2);
            context.sendBroadcast(intent);
        } catch (Throwable th2) {
            ph.e.h("UTConfigMgr", th2, new Object[0]);
        }
    }
}
