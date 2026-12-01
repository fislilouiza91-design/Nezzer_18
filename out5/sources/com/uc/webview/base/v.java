package com.uc.webview.base;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v {
    public final HashMap a = new HashMap();

    public final void a() {
        try {
            SharedPreferences.Editor editorEdit = w.b().edit();
            for (Map.Entry entry : this.a.entrySet()) {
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
            this.a.clear();
        } catch (Throwable th) {
            Log.w("w", "commitSp failed", th);
        }
    }

    public final v a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            this.a.put(str, str2);
        }
        return this;
    }
}
