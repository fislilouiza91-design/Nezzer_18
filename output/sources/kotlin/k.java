package kotlin;

import kotlin.jvm.JvmInline;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.5")
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class k implements Comparable<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f58019a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(k kVar) {
        return kotlin.jvm.internal.i.h(this.f58019a & 65535, kVar.f58019a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f58019a == ((k) obj).f58019a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f58019a;
    }

    @NotNull
    public final String toString() {
        return String.valueOf(65535 & this.f58019a);
    }
}
