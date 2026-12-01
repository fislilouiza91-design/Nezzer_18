package nh1;

import com.google.android.datatransport.Priority;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f63053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kh1.b f63054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.taobao.windvane.jsbridge.api.a f63055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f63056d;

    public u(j jVar, kh1.b bVar, android.taobao.windvane.jsbridge.api.a aVar, v vVar) {
        this.f63053a = jVar;
        this.f63054b = bVar;
        this.f63055c = aVar;
        this.f63056d = vVar;
    }

    public final void a(kh1.a aVar) {
        jc.a aVar2 = new jc.a();
        i iVar = new i(this.f63053a, aVar, this.f63055c, this.f63054b);
        v vVar = this.f63056d;
        kh1.a aVar3 = iVar.f63028c;
        Priority priority = aVar3.f57753b;
        j jVar = iVar.f63026a;
        jVar.getClass();
        j.a aVarA = s.a();
        aVarA.b(jVar.b());
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        aVarA.f63036c = priority;
        aVarA.f63035b = jVar.c();
        j jVarA = aVarA.a();
        h.a aVar4 = new h.a();
        aVar4.f63025f = new HashMap();
        aVar4.f63023d = Long.valueOf(vVar.f63058a.c());
        aVar4.f63024e = Long.valueOf(vVar.f63059b.c());
        String str = iVar.f63027b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar4.f63020a = str;
        MessagingClientEventExtension messagingClientEventExtension = aVar3.f57752a;
        iVar.f63029d.getClass();
        aVar4.f63022c = new l(iVar.f63030e, messagingClientEventExtension.toByteArray());
        aVar3.getClass();
        aVar4.f63021b = null;
        vVar.f63060c.a(jVarA, aVar4.b(), aVar2);
    }
}
