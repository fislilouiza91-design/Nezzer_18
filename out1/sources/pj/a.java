package pj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f15347a = "";

    public static String a(Context context, String str) {
        b(context);
        return context.getSharedPreferences(f15347a, 0).getString(str, CodeInputView.EMPTY_TEXT);
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(f15347a)) {
            f15347a = context.getPackageName() + "sp_global_locale_name";
        }
    }

    public static void c(Context context, String str, String str2) {
        b(context);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f15347a, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
