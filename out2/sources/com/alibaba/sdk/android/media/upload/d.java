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
    public final ThreadPoolExecutor a;
    public final HashMap<String, j> b;
    public final ol.b c;

    public static class a {
        public Context a;
        public ThreadPoolExecutor b;
    }

    public d(a aVar) {
        Context context = aVar.a;
        this.a = aVar.b;
        this.b = new HashMap<>();
        File file = new File(context.getCacheDir(), "MediaService".toLowerCase(Locale.getDefault()));
        ol.b bVar = new ol.b();
        bVar.a = file;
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
        this.c = bVar;
        if (k.b == null) {
            synchronized (k.class) {
                try {
                    if (k.b == null) {
                        Context applicationContext = context.getApplicationContext();
                        k kVar = new k();
                        kVar.a = applicationContext.getSharedPreferences("PreferenceUtils", 0);
                        k.b = kVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        k kVar2 = k.b;
        c.b = kVar2;
        if (kVar2 == null) {
            return;
        }
        Map<String, ?> all = kVar2.a.getAll();
        c.a = new HashMap();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                c.a aVarB = c.b(key, (String) entry.getValue());
                if (aVarB != null) {
                    c.a.put(key, aVarB);
                } else {
                    SharedPreferences.Editor editorEdit = c.b.a.edit();
                    editorEdit.remove(key);
                    editorEdit.apply();
                }
            }
        }
    }
}
