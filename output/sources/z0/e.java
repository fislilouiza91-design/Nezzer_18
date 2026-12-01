package z0;

import android.taobao.windvane.webview.h;
import android.taobao.windvane.webview.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e implements b {
    public n b(String str) {
        return null;
    }

    @Override // z0.b
    public final c onEvent(int i12, a aVar, Object... objArr) {
        c cVar = new c(false);
        if (i12 != 1008) {
            switch (i12) {
                case 1002:
                    a(aVar.f75006a);
                case 1001:
                    return cVar;
                case 1003:
                    cVar.f75008a = false;
                    return cVar;
                case 1004:
                    break;
                case 1005:
                    ((Integer) objArr[0]).getClass();
                    return cVar;
                default:
                    return null;
            }
        }
        n nVarB = b(aVar.f75007b);
        if (nVarB != null) {
            cVar.f75008a = true;
            cVar.f75009b = nVarB;
        }
        return cVar;
    }

    public void a(h hVar) {
    }
}
