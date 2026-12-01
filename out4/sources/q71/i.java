package q71;

import android.app.Application;
import android.content.SharedPreferences;
import com.aliexpress.service.utils.l;
import com.facebook.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    public static volatile i b;
    public final SharedPreferences a;

    public i() {
        this.a = null;
        try {
            Application application = g.a().a;
            if (application != null) {
                this.a = application.getSharedPreferences("tsconfig", 0);
            }
        } catch (Throwable unused) {
        }
    }

    public static i a() {
        if (b == null) {
            synchronized (i.class) {
                try {
                    if (b == null) {
                        b = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final String b(String str) {
        SharedPreferences sharedPreferences = this.a;
        String string = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
        l.e("TSharedPreferences", m.c("getString key: ", str, " value: ", string), new Object[0]);
        return string;
    }

    public final void c(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        l.e("TSharedPreferences", m.c("putString key: ", str, " value: ", str2), new Object[0]);
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
