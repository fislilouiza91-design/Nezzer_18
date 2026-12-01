package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final /* synthetic */ int b = 0;
    public final Map<a, GeneratedMessageLite.e<?, ?>> a;

    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    static {
        new e(0);
    }

    public e() {
        this.a = new HashMap();
    }

    public final void a(GeneratedMessageLite.e<?, ?> eVar) {
        this.a.put(new a(eVar.a, eVar.d.b), eVar);
    }

    public e(int i) {
        this.a = Collections.EMPTY_MAP;
    }
}
