package fa0;

import com.aliexpress.arch.Status;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @NotNull
    public static final b d = new b(Status.SUCCESS, null, null);

    @NotNull
    public static final b e = new b(Status.RUNNING, null, null);

    @NotNull
    public final Status a;

    @Nullable
    public final String b;

    @Nullable
    public final Exception c;

    public b(Status status, String str, Exception exc) {
        this.a = status;
        this.b = str;
        this.c = exc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Exception exc = this.c;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "NetworkState(status=" + this.a + ", msg=" + ((Object) this.b) + ", exception=" + this.c + ')';
    }
}
