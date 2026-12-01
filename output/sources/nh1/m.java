package nh1;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@AutoValue
public abstract class m {

    @AutoValue.Builder
    public static abstract class a {
        public final void a(String str, String str2) {
            HashMap map = ((h.a) this).f63025f;
            if (map == null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put(str, str2);
        }
    }

    public final String a(String str) {
        String str2 = b().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map<String, String> b();

    @Nullable
    public abstract Integer c();

    public abstract l d();

    public abstract long e();

    public final int f(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract String g();

    public abstract long h();

    public final h.a i() {
        h.a aVar = new h.a();
        String strG = g();
        if (strG == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar.f63020a = strG;
        aVar.f63021b = c();
        l lVarD = d();
        if (lVarD == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        aVar.f63022c = lVarD;
        aVar.f63023d = Long.valueOf(e());
        aVar.f63024e = Long.valueOf(h());
        aVar.f63025f = new HashMap(b());
        return aVar;
    }
}
