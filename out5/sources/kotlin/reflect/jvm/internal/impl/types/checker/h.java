package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public final class h extends n0 implements rw1.a {

    @NotNull
    public final CaptureStatus b;

    @NotNull
    public final k c;

    @Nullable
    public final s1 d;

    @NotNull
    public final c1 e;
    public final boolean f;
    public final boolean g;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(CaptureStatus captureStatus, k kVar, s1 s1Var, c1 c1Var, boolean z, int i) {
        if ((i & 8) != 0) {
            c1.b.getClass();
            c1Var = c1.c;
        }
        this(captureStatus, kVar, s1Var, c1Var, (i & 16) != 0 ? false : z, false);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final List<i1> D0() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final c1 E0() {
        return this.e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final e1 F0() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    public final boolean G0() {
        return this.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0, kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 J0(boolean z) {
        return new h(this.b, this.c, this.d, this.e, z, 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    /* JADX INFO: renamed from: M0 */
    public final n0 J0(boolean z) {
        return new h(this.b, this.c, this.d, this.e, z, 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.n0
    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final n0 L0(@NotNull c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new h(this.b, this.c, this.d, newAttributes, this.f, this.g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final h H0(@NotNull f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        k kVar = this.c;
        kVar.getClass();
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        i1 i1VarC = kVar.a.c(kotlinTypeRefiner);
        j jVar = kVar.b != null ? new j(kVar, kotlinTypeRefiner) : null;
        k kVar2 = kVar.c;
        if (kVar2 == null) {
            kVar2 = kVar;
        }
        k kVar3 = new k(i1VarC, jVar, kVar2, kVar.d);
        s1 s1Var = this.d;
        return new h(this.b, kVar3, s1Var != null ? kotlinTypeRefiner.a(s1Var).I0() : null, this.e, this.f, 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final nw1.j l() {
        return qw1.i.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public h(@NotNull CaptureStatus captureStatus, @NotNull k constructor, @Nullable s1 s1Var, @NotNull c1 attributes, boolean z, boolean z2) {
        kotlin.jvm.internal.i.f(captureStatus, "captureStatus");
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(attributes, "attributes");
        this.b = captureStatus;
        this.c = constructor;
        this.d = s1Var;
        this.e = attributes;
        this.f = z;
        this.g = z2;
    }
}
