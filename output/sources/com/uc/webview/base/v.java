package com.uc.webview.base;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f49274a = new HashMap();

    public final void a() {
        try {
            SharedPreferences.Editor editorEdit = w.b().edit();
            for (Map.Entry entry : this.f49274a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    editorEdit.putBoolean(str, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    editorEdit.putInt(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    editorEdit.putLong(str, ((Long) value).longValue());
                } else {
                    editorEdit.putString(str, (String) value);
                }
            }
            editorEdit.commit();
            this.f49274a.clear();
        } catch (Throwable th2) {
            Log.w("w", "commitSp failed", th2);
        }
    }

    public final v a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            this.f49274a.put(str, str2);
        }
        return this;
    }
}
