package u1;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"InlinedApi"})
public final class b {

    @RequiresApi(24)
    public static class a {
        @DoNotInline
        public static Spanned a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }

        @DoNotInline
        public static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i10, imageGetter, tagHandler);
        }

        @DoNotInline
        public static String c(Spanned spanned, int i10) {
            return Html.toHtml(spanned, i10);
        }
    }

    @NonNull
    public static Spanned a(@NonNull String str) {
        return Build.VERSION.SDK_INT >= 24 ? a.a(str, 0) : Html.fromHtml(str);
    }
}
