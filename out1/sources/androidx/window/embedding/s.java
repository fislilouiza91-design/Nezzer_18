package androidx.window.embedding;

import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class s extends SplitRule {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Intent f3715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Set<a> f3717g;

    public s(@NotNull HashSet hashSet, @NotNull Intent intent, int i10, int i11) {
        super(i11, 1);
        this.f3715e = intent;
        this.f3716f = i10;
        this.f3717g = y.m0(hashSet);
    }

    @Override // androidx.window.embedding.SplitRule
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s) || !super.equals(obj)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.i.a(this.f3715e, sVar.f3715e) && this.f3716f == sVar.f3716f && kotlin.jvm.internal.i.a(this.f3717g, sVar.f3717g);
    }

    @Override // androidx.window.embedding.SplitRule
    public final int hashCode() {
        return this.f3717g.hashCode() + ((((((this.f3715e.hashCode() + (super.hashCode() * 31)) * 31) + 1237) * 31) + this.f3716f) * 31);
    }
}
