package androidx.fragment.app;

import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h0 implements d61.f.a {
    public static Map a() {
        return Collections.synchronizedMap(new HashMap());
    }

    public static void c(int i12, Window window) {
        window.setBackgroundDrawable(new ColorDrawable(i12));
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return sf.f.e((d61.f.e) bVar);
    }
}
