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
    public final /* synthetic */ int f734a;

    public static String a(int i10, String str) {
        return str + i10;
    }

    public static void c(Throwable th2, StringBuilder sb2, String str, HashMap map, String str2) {
        sb2.append(th2.getMessage());
        sb2.append(str);
        map.put(str2, sb2.toString());
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = windowInsetsCompat.f1911a.f(2).f14918d;
        Integer num = (Integer) view.getTag(2131366704);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (num != null ? num.intValue() : 0) + i10);
        return windowInsetsCompat;
    }

    public Object run(f.b bVar) {
        f.e eVar = (f.e) bVar;
        switch (this.f734a) {
            case 1:
                return r.c(eVar);
            default:
                return com.aliexpress.module.home.debug.d.d(eVar);
        }
    }
}
