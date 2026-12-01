package cv1;

import androidx.core.util.c;
import io.reactivex.annotations.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f50487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f50488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f50489c;

    public b(@NonNull T t7, long j12, @NonNull TimeUnit timeUnit) {
        this.f50487a = t7;
        this.f50488b = j12;
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        this.f50489c = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (io.reactivex.internal.functions.a.a(this.f50487a, bVar.f50487a) && this.f50488b == bVar.f50488b && io.reactivex.internal.functions.a.a(this.f50489c, bVar.f50489c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        T t7 = this.f50487a;
        int iHashCode = t7 != null ? t7.hashCode() : 0;
        long j12 = this.f50488b;
        return this.f50489c.hashCode() + (((iHashCode * 31) + ((int) (j12 ^ (j12 >>> 31)))) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Timed[time=");
        sb2.append(this.f50488b);
        sb2.append(", unit=");
        sb2.append(this.f50489c);
        sb2.append(", value=");
        return c.a(sb2, "]", this.f50487a);
    }
}
