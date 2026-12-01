package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f4235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f4236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4237c;

    public p(@NotNull c cVar, @NotNull c cVar2, float f12) {
        this.f4235a = cVar;
        this.f4236b = cVar2;
        this.f4237c = f12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.i.a(this.f4235a, pVar.f4235a) && kotlin.jvm.internal.i.a(this.f4236b, pVar.f4236b) && this.f4237c == pVar.f4237c;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f4237c) + ((this.f4236b.hashCode() + (this.f4235a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SplitInfo:{");
        sb2.append("primaryActivityStack=" + this.f4235a + ',');
        sb2.append("secondaryActivityStack=" + this.f4236b + ',');
        sb2.append("splitRatio=" + this.f4237c + '}');
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
