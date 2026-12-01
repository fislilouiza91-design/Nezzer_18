package nh1;

import com.google.android.datatransport.Priority;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u<T> {
    public final j a;
    public final kh1.b b;
    public final android.taobao.windvane.jsbridge.api.a c;
    public final v d;

    public u(j jVar, kh1.b bVar, android.taobao.windvane.jsbridge.api.a aVar, v vVar) {
        this.a = jVar;
        this.b = bVar;
        this.c = aVar;
        this.d = vVar;
    }

    public final void a(kh1.a aVar) {
        jc.a aVar2 = new jc.a();
        i iVar = new i(this.a, aVar, this.c, this.b);
        v vVar = this.d;
        kh1.a aVar3 = iVar.c;
        Priority priority = aVar3.b;
        j jVar = iVar.a;
        jVar.getClass();
        j.a aVarA = s.a();
        aVarA.b(jVar.b());
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        aVarA.c = priority;
        aVarA.b = jVar.c();
        j jVarA = aVarA.a();
        h.a aVar4 = new h.a();
        aVar4.f = new HashMap();
        aVar4.d = Long.valueOf(vVar.a.c());
        aVar4.e = Long.valueOf(vVar.b.c());
        String str = iVar.b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar4.a = str;
        MessagingClientEventExtension messagingClientEventExtension = aVar3.a;
        iVar.d.getClass();
        aVar4.c = new l(iVar.e, messagingClientEventExtension.toByteArray());
        aVar3.getClass();
        aVar4.b = null;
        vVar.c.a(jVarA, aVar4.b(), aVar2);
    }
}
