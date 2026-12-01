package z0;

import android.taobao.windvane.webview.h;
import android.taobao.windvane.webview.n;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e implements b {
    public n b(String str) {
        return null;
    }

    @Override // z0.b
    public final c onEvent(int i10, a aVar, Object... objArr) {
        c cVar = new c(false);
        if (i10 != 1008) {
            switch (i10) {
                case 1002:
                    a(aVar.f17364a);
                case 1001:
                    return cVar;
                case 1003:
                    cVar.f17366a = false;
                    return cVar;
                case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
                    break;
                case GdmRequestException.CODE_IO_EXCEPTION /* 1005 */:
                    ((Integer) objArr[0]).getClass();
                    return cVar;
                default:
                    return null;
            }
        }
        n nVarB = b(aVar.f17365b);
        if (nVarB != null) {
            cVar.f17366a = true;
            cVar.f17367b = nVarB;
        }
        return cVar;
    }

    public void a(h hVar) {
    }
}
