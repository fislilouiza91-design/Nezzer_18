package sw1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements l {
    public static final a a = new a();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        s1 it = (s1) obj;
        i.f(it, "it");
        f fVarB = it.F0().b();
        return Boolean.valueOf(fVarB != null && (fVarB instanceof z0) && (((z0) fVarB).d() instanceof y0));
    }
}
