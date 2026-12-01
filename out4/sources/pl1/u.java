package pl1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {
    public final SharedPreferences a;

    public u(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        if (Build.VERSION.SDK_INT < 24) {
            this.a = context.getSharedPreferences("push", 0);
            return;
        }
        Context contextA = androidx.profileinstaller.a.a(context);
        SharedPreferences sharedPreferences = contextA.getSharedPreferences("move_to_de_records", 0);
        if (com.alibaba.sky.auth.snsuser.ui.c.c(contextA, context) & (!sharedPreferences.getBoolean("push", false))) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("push", true);
            editorEdit.apply();
        }
        this.a = contextA.getSharedPreferences("push", 0);
    }

    public final void a(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.remove(str).commit();
    }

    public final boolean b(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }
}
