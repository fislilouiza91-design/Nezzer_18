package v2;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    @Nullable
    public static View a(@IdRes int i12, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View viewFindViewById = viewGroup.getChildAt(i13).findViewById(i12);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }
}
