package fa0;

import com.aliexpress.arch.Status;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f52741d = new b(Status.SUCCESS, null, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final b f52742e = new b(Status.RUNNING, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Status f52743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f52744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Exception f52745c;

    public b(Status status, String str, Exception exc) {
        this.f52743a = status;
        this.f52744b = str;
        this.f52745c = exc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f52743a == bVar.f52743a && i.a(this.f52744b, bVar.f52744b) && i.a(this.f52745c, bVar.f52745c);
    }

    public final int hashCode() {
        int iHashCode = this.f52743a.hashCode() * 31;
        String str = this.f52744b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Exception exc = this.f52745c;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "NetworkState(status=" + this.f52743a + ", msg=" + ((Object) this.f52744b) + ", exception=" + this.f52745c + ')';
    }
}
