package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class r extends SplitRule {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Set<q> f3714g;

    public r(@NotNull HashSet hashSet, int i10, boolean z10, int i11, int i12) {
        super(i11, i12);
        this.f3712e = i10;
        this.f3713f = z10;
        this.f3714g = y.m0(hashSet);
    }

    @Override // androidx.window.embedding.SplitRule
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r) || !super.equals(obj)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.i.a(this.f3714g, rVar.f3714g) && this.f3712e == rVar.f3712e && this.f3713f == rVar.f3713f;
    }

    @Override // androidx.window.embedding.SplitRule
    public final int hashCode() {
        return ((((this.f3714g.hashCode() + (super.hashCode() * 31)) * 961) + this.f3712e) * 31) + (this.f3713f ? 1231 : 1237);
    }
}
