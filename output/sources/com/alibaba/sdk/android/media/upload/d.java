package com.alibaba.sdk.android.media.upload;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import ol.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f14810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, j> f14811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ol.b f14812c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f14813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ThreadPoolExecutor f14814b;
    }

    public d(a aVar) {
        Context context = aVar.f14813a;
        this.f14810a = aVar.f14814b;
        this.f14811b = new HashMap<>();
        File file = new File(context.getCacheDir(), "MediaService".toLowerCase(Locale.getDefault()));
        ol.b bVar = new ol.b();
        bVar.f64861a = file;
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null) {
                    file2.length();
                }
            }
        }
        this.f14812c = bVar;
        if (k.f64889b == null) {
            synchronized (k.class) {
                try {
                    if (k.f64889b == null) {
                        Context applicationContext = context.getApplicationContext();
                        k kVar = new k();
                        kVar.f64890a = applicationContext.getSharedPreferences("PreferenceUtils", 0);
                        k.f64889b = kVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        k kVar2 = k.f64889b;
        c.f14806b = kVar2;
        if (kVar2 == null) {
            return;
        }
        Map<String, ?> all = kVar2.f64890a.getAll();
        c.f14805a = new HashMap();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                c.a aVarB = c.b(key, (String) entry.getValue());
                if (aVarB != null) {
                    c.f14805a.put(key, aVarB);
                } else {
                    SharedPreferences.Editor editorEdit = c.f14806b.f64890a.edit();
                    editorEdit.remove(key);
                    editorEdit.apply();
                }
            }
        }
    }
}
