package anetwork.channel.entity;

import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.types.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements v6.a, xw1.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4297a;

    public /* synthetic */ c(Object obj) {
        this.f4297a = obj;
    }

    public Iterable a(Object obj) {
        Collection supertypes = ((kotlin.reflect.jvm.internal.impl.descriptors.d) obj).g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = supertypes.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((e0) it.next()).F0().b();
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarF = null;
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarA = fVarB != null ? fVarB.a() : null;
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarA instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarA : null;
            if (dVar != null && (dVarF = ((JvmBuiltInsCustomizer) this.f4297a).f(dVar)) == null) {
                dVarF = dVar;
            }
            if (dVarF != null) {
                arrayList.add(dVarF);
            }
        }
        return arrayList;
    }

    @Override // v6.a
    public void b(com.aidc.netdetect.g gVar, String str) {
        ALog.e("anet.ProbeTaskInfo", b.b.a((String) this.f4297a, ", result: ", str, new StringBuilder("[MTR探测完成] target: ")), null, new Object[0]);
    }
}
