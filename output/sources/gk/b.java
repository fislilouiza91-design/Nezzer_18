package gk;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements g0 {
    public static String a(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        String string = sb2.toString();
        i.e(string, str2);
        return string;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i12 = windowInsetsCompat.f2439a.f(2).f63597d;
        Integer numValueOf = (Integer) view.getTag(2131366704);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getPaddingBottom());
            view.setTag(2131366704, numValueOf);
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), numValueOf.intValue() + i12);
        return windowInsetsCompat;
    }
}
