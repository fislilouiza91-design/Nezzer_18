package androidx.recyclerview.widget;

import android.view.View;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {
    public static StringBuilder a(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(str);
        return sb2;
    }

    public static void b(int i10, int i11, String str, String str2, HashMap map) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static void c(View view, String str) {
        Nav.d(view.getContext()).z(str);
    }
}
