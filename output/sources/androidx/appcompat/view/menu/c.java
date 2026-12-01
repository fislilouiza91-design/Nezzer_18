package androidx.appcompat.view.menu;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import aq0.r;
import d61.f;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f.a, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1262a;

    public static String a(int i12, String str) {
        return str + i12;
    }

    public static void c(Throwable th2, StringBuilder sb2, String str, HashMap map, String str2) {
        sb2.append(th2.getMessage());
        sb2.append(str);
        map.put(str2, sb2.toString());
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i12 = windowInsetsCompat.f2439a.f(2).f63597d;
        Integer num = (Integer) view.getTag(2131366704);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (num != null ? num.intValue() : 0) + i12);
        return windowInsetsCompat;
    }

    @Override // d61.f.a
    public Object run(f.b bVar) {
        f.e eVar = (f.e) bVar;
        switch (this.f1262a) {
            case 1:
                return r.c(eVar);
            default:
                return com.aliexpress.module.home.debug.d.d(eVar);
        }
    }
}
