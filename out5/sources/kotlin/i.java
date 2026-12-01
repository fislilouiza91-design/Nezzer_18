package kotlin;

import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.5")
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class i implements Comparable<i> {
    public final long a;

    @PublishedApi
    @IntrinsicConstEvaluation
    public /* synthetic */ i(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(i iVar) {
        return kotlin.jvm.internal.i.i(this.a ^ Long.MIN_VALUE, iVar.a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.a == ((i) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    @NotNull
    public final String toString() {
        long j = this.a;
        if (j >= 0) {
            kotlin.text.c.a(10);
            String string = Long.toString(j, 10);
            kotlin.jvm.internal.i.e(string, "toString(...)");
            return string;
        }
        long j2 = 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        kotlin.text.c.a(10);
        String string2 = Long.toString(j3, 10);
        kotlin.jvm.internal.i.e(string2, "toString(...)");
        kotlin.text.c.a(10);
        String string3 = Long.toString(j4, 10);
        kotlin.jvm.internal.i.e(string3, "toString(...)");
        return string2.concat(string3);
    }
}
