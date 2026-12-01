package q71;

import android.app.Application;
import android.content.SharedPreferences;
import com.aliexpress.service.utils.l;
import com.facebook.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile i f66311b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f66312a;

    public i() {
        this.f66312a = null;
        try {
            Application application = g.a().f66308a;
            if (application != null) {
                this.f66312a = application.getSharedPreferences("tsconfig", 0);
            }
        } catch (Throwable unused) {
        }
    }

    public static i a() {
        if (f66311b == null) {
            synchronized (i.class) {
                try {
                    if (f66311b == null) {
                        f66311b = new i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66311b;
    }

    public final String b(String str) {
        SharedPreferences sharedPreferences = this.f66312a;
        String string = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
        l.e("TSharedPreferences", m.c("getString key: ", str, " value: ", string), new Object[0]);
        return string;
    }

    public final void c(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        l.e("TSharedPreferences", m.c("putString key: ", str, " value: ", str2), new Object[0]);
        SharedPreferences sharedPreferences = this.f66312a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
