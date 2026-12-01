package el1;

import android.os.Trace;
import com.aliexpress.framework.module.gdpr.pojo.CookieRenderResult;
import com.google.firebase.components.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements d, vg0.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f52287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52288b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f52287a = obj;
        this.f52288b = obj2;
    }

    @Override // vg0.d.c
    public void a(boolean z12, CookieRenderResult cookieRenderResult) {
        nq0.a.C0797a.n((nq0.a) this.f52287a, (nq0.a.C0797a) this.f52288b, z12, cookieRenderResult);
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        String str = (String) this.f52287a;
        com.google.firebase.components.a aVar = (com.google.firebase.components.a) this.f52288b;
        try {
            Trace.beginSection(str);
            return aVar.f46361f.create(bVar);
        } finally {
            Trace.endSection();
        }
    }
}
