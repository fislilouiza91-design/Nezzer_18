package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f3707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f3708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3709c;

    public p(@NotNull c cVar, @NotNull c cVar2, float f10) {
        this.f3707a = cVar;
        this.f3708b = cVar2;
        this.f3709c = f10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.i.a(this.f3707a, pVar.f3707a) && kotlin.jvm.internal.i.a(this.f3708b, pVar.f3708b) && this.f3709c == pVar.f3709c;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f3709c) + ((this.f3708b.hashCode() + (this.f3707a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SplitInfo:{");
        sb2.append("primaryActivityStack=" + this.f3707a + ',');
        sb2.append("secondaryActivityStack=" + this.f3708b + ',');
        sb2.append("splitRatio=" + this.f3709c + '}');
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
