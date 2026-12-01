package fj1;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import lj1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    @ColorInt
    public static int a(@ColorInt int i, @IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i2) {
        return o1.a.e(i, (Color.alpha(i) * i2) / 255);
    }

    @ColorInt
    public static int b(@AttrRes int i, @NonNull View view) {
        return b.b(view.getContext(), i, view.getClass().getCanonicalName());
    }

    @ColorInt
    public static int c(@NonNull Context context, @AttrRes int i, @ColorInt int i2) {
        TypedValue typedValueA = b.a(i, context);
        return typedValueA != null ? typedValueA.data : i2;
    }

    public static boolean d(@ColorInt int i) {
        return i != 0 && o1.a.b(i) > 0.5d;
    }

    @ColorInt
    public static int e(@FloatRange(from = 0.0d, to = 1.0d) float f, @ColorInt int i, @ColorInt int i2) {
        return o1.a.c(o1.a.e(i2, Math.round(Color.alpha(i2) * f)), i);
    }
}
