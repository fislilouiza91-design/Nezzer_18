package yh1;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class g implements com.google.android.gms.common.api.a.d {
    public static final g c;
    public final boolean a;

    @Nullable
    public final String b;

    static {
        f fVar = new f();
        fVar.a = Boolean.FALSE;
        c = new g(fVar);
    }

    public g(f fVar) {
        this.a = fVar.a.booleanValue();
        this.b = fVar.b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.getClass();
        return com.google.android.gms.common.internal.f.a(null, null) && this.a == gVar.a && com.google.android.gms.common.internal.f.a(this.b, gVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
