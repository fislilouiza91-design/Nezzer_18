package el1;

import android.os.Trace;
import com.aliexpress.framework.module.gdpr.pojo.CookieRenderResult;
import com.google.firebase.components.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements d, vg0.d.c {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public void a(boolean z, CookieRenderResult cookieRenderResult) {
        nq0.a.a.n((nq0.a) this.a, (nq0.a.a) this.b, z, cookieRenderResult);
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        String str = (String) this.a;
        com.google.firebase.components.a aVar = (com.google.firebase.components.a) this.b;
        try {
            Trace.beginSection(str);
            return aVar.f.create(bVar);
        } finally {
            Trace.endSection();
        }
    }
}
