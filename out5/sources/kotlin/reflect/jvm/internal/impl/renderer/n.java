package kotlin.reflect.jvm.internal.impl.renderer;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.lang.reflect.Field;
import kotlin.collections.o0;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.a {
    public final s a;

    public n(s sVar) {
        this.a = sVar;
    }

    @Override // kv1.a
    public final Object invoke() throws IllegalAccessException {
        s sVar = this.a;
        sVar.getClass();
        x xVar = sVar.d;
        xVar.getClass();
        x xVar2 = new x();
        kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(x.class.getDeclaredFields());
        while (aVarA.hasNext()) {
            Field field = (Field) aVarA.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(xVar);
                nv1.b bVar = obj instanceof nv1.b ? (nv1.b) obj : null;
                if (bVar != null) {
                    String name = field.getName();
                    kotlin.jvm.internal.i.e(name, "getName(...)");
                    kotlin.text.t.t(name, "is", false);
                    kotlin.reflect.d orCreateKotlinClass = kotlin.jvm.internal.l.a.getOrCreateKotlinClass(x.class);
                    String name2 = field.getName();
                    StringBuilder sb = new StringBuilder(MtopConnection.REQ_MODE_GET);
                    String name3 = field.getName();
                    kotlin.jvm.internal.i.e(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb.append(name3);
                    new PropertyReference1Impl(orCreateKotlinClass, name2, sb.toString());
                    field.set(xVar2, new w(bVar.a, xVar2));
                }
            }
        }
        int i = s.f;
        xVar2.k(o0.c(xVar2.g(), kotlin.collections.r.g(qv1.n.a.p, qv1.n.a.q)));
        kotlin.l lVar = kotlin.l.a;
        xVar2.a = true;
        return new s(xVar2);
    }
}
