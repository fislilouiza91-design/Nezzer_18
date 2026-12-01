package pj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f65770a = "";

    public static String a(Context context, String str) {
        b(context);
        return context.getSharedPreferences(f65770a, 0).getString(str, "");
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(f65770a)) {
            f65770a = context.getPackageName() + "sp_global_locale_name";
        }
    }

    public static void c(Context context, String str, String str2) {
        b(context);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f65770a, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
