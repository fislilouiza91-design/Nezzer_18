package qv1;

import java.util.EnumMap;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements kv1.a<l.a> {
    public final /* synthetic */ l a;

    public j(l lVar) {
        this.a = lVar;
    }

    @Override // kv1.a
    public final l.a invoke() {
        EnumMap enumMap = new EnumMap(PrimitiveType.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (PrimitiveType primitiveType : PrimitiveType.values()) {
            String strB = primitiveType.getTypeName().b();
            l lVar = this.a;
            if (strB == null) {
                lVar.getClass();
                l.a(47);
                throw null;
            }
            n0 n0VarN = lVar.k(strB).n();
            if (n0VarN == null) {
                l.a(48);
                throw null;
            }
            String strB2 = primitiveType.getArrayTypeName().b();
            if (strB2 == null) {
                l.a(47);
                throw null;
            }
            n0 n0VarN2 = lVar.k(strB2).n();
            if (n0VarN2 == null) {
                l.a(48);
                throw null;
            }
            enumMap.put(primitiveType, n0VarN2);
            map.put(n0VarN, n0VarN2);
            map2.put(n0VarN2, n0VarN);
        }
        return new l.a(enumMap, map, map2);
    }
}
