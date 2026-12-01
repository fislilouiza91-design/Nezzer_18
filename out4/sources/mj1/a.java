package mj1;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final int[] a = {R.attr.state_pressed};
    public static final int[] b = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] c = {R.attr.state_selected};
    public static final int[] d = {R.attr.state_enabled, R.attr.state_pressed};

    @NonNull
    public static ColorStateList a(@Nullable ColorStateList colorStateList) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(b, colorStateList.getDefaultColor()) : 0;
        int iE = o1.a.e(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
        int[][] iArr = {c, StateSet.NOTHING};
        int colorForState2 = colorStateList != null ? colorStateList.getColorForState(a, colorStateList.getDefaultColor()) : 0;
        return new ColorStateList(iArr, new int[]{iE, o1.a.e(colorForState2, Math.min(Color.alpha(colorForState2) * 2, 255))});
    }

    @NonNull
    public static ColorStateList b(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(d, 0));
        }
        return colorStateList;
    }
}
