package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.ContextCompat;
import aq0.a0;
import com.lazada.msg.ui.component.translationpanel.i;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final SharedPreferences a;

    @GuardedBy("this")
    public final androidx.collection.a b = new androidx.collection.a();

    /* JADX INFO: renamed from: com.google.firebase.iid.a$a, reason: collision with other inner class name */
    public static class C0039a {
        public static final long d = TimeUnit.DAYS.toMillis(7);
        public static final /* synthetic */ int e = 0;
        public final String a;
        public final String b;
        public final long c;

        public C0039a(String str, String str2, long j) {
            this.a = str;
            this.b = str2;
            this.c = j;
        }

        public static C0039a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new C0039a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new C0039a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e2) {
                new StringBuilder(String.valueOf(e2).length() + 23);
                return null;
            }
        }
    }

    public a(Context context) {
        boolean zIsEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.a = sharedPreferences;
        File file = new File(ContextCompat.c.c(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                c();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e.getMessage());
                if (strValueOf.length() != 0) {
                    "Error creating file in no backup dir: ".concat(strValueOf);
                }
            }
        }
    }

    public static String a(String str) {
        return a0.b(new StringBuilder(String.valueOf(str).length() + 6), str, "|S|cre");
    }

    public static String b(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(str2).length() + str3.length());
        i.b(sb, str, "|T|", str2, "|");
        sb.append(str3);
        return sb.toString();
    }

    public final synchronized void c() {
        this.b.clear();
        this.a.edit().clear().commit();
    }

    public final synchronized void d(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = a(str);
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences.contains(strA)) {
            String string = sharedPreferences.getString(a(str), null);
            if (string != null) {
                try {
                    jCurrentTimeMillis = Long.parseLong(string);
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = 0;
                }
            } else {
                jCurrentTimeMillis = 0;
            }
        } else {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(a(str), String.valueOf(jCurrentTimeMillis));
            editorEdit.commit();
        }
        this.b.put(str, Long.valueOf(jCurrentTimeMillis));
    }
}
