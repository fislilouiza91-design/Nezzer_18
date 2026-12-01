package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f59050b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, GeneratedMessageLite.e<?, ?>> f59051a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f59052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59053b;

        public a(Object obj, int i12) {
            this.f59052a = obj;
            this.f59053b = i12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59052a == aVar.f59052a && this.f59053b == aVar.f59053b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f59052a) * 65535) + this.f59053b;
        }
    }

    static {
        new e(0);
    }

    public e() {
        this.f59051a = new HashMap();
    }

    public final void a(GeneratedMessageLite.e<?, ?> eVar) {
        this.f59051a.put(new a(eVar.f59028a, eVar.f59031d.f59024b), eVar);
    }

    public e(int i12) {
        this.f59051a = Collections.EMPTY_MAP;
    }
}
