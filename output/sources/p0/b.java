package p0;

import android.taobao.windvane.webview.h;
import c1.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<h> f65286a;

    public b(h hVar) {
        this.f65286a = new WeakReference<>(hVar);
    }

    @Override // z0.b
    public final z0.c onEvent(int i12, z0.a aVar, Object... objArr) {
        WeakReference<h> weakReference = this.f65286a;
        try {
            if (i12 != 3006) {
                if (i12 != 3014 || weakReference == null) {
                    return null;
                }
                h hVar = weakReference.get();
                if (hVar == null) {
                    if (!n.e()) {
                        return null;
                    }
                    n.f();
                    return null;
                }
                hVar.fireEvent("WV.Event.APP.TakeScreenshot", "{}");
            } else {
                if (weakReference == null) {
                    return null;
                }
                h hVar2 = weakReference.get();
                if (hVar2 == null) {
                    if (!n.e()) {
                        return null;
                    }
                    n.f();
                    return null;
                }
                hVar2.fireEvent((String) objArr[0], (String) objArr[1]);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
