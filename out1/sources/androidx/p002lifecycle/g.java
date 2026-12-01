package androidx.p002lifecycle;

import ax1.b;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g<T> extends d0<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public b<T> f2907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public EmittedSource f2908n;

    public g() {
        throw null;
    }

    @Override // androidx.p002lifecycle.d0, androidx.p002lifecycle.LiveData
    public final void h() {
        super.h();
        b<T> bVar = this.f2907m;
        if (bVar != null) {
            z1 z1Var = bVar.f2886f;
            if (z1Var != null) {
                z1Var.f((CancellationException) null);
            }
            bVar.f2886f = null;
            if (bVar.f2885e != null) {
                return;
            }
            bVar.f2885e = f.a(bVar.f2883c, (z) null, (CoroutineStart) null, new BlockRunner$maybeRun$1(bVar, null), 3);
        }
    }

    @Override // androidx.p002lifecycle.d0, androidx.p002lifecycle.LiveData
    public final void i() {
        super.i();
        b<T> bVar = this.f2907m;
        if (bVar != null) {
            if (bVar.f2886f != null) {
                throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
            }
            b bVar2 = q0.a;
            bVar.f2886f = f.a(bVar.f2883c, u.a.m0(), (CoroutineStart) null, new BlockRunner$cancel$1(bVar, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object p(@NotNull ContinuationImpl continuationImpl) {
        CoroutineLiveData$clearSource$1 coroutineLiveData$clearSource$1;
        g<T> gVar;
        if (continuationImpl instanceof CoroutineLiveData$clearSource$1) {
            coroutineLiveData$clearSource$1 = (CoroutineLiveData$clearSource$1) continuationImpl;
            int i10 = coroutineLiveData$clearSource$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$clearSource$1.label = i10 - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuationImpl);
            }
        } else {
            coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuationImpl);
        }
        Object obj = coroutineLiveData$clearSource$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = coroutineLiveData$clearSource$1.label;
        if (i11 == 0) {
            kotlin.g.b(obj);
            EmittedSource emittedSource = this.f2908n;
            if (emittedSource != null) {
                coroutineLiveData$clearSource$1.L$0 = this;
                coroutineLiveData$clearSource$1.label = 1;
                b bVar = q0.a;
                Object objC = f.c(u.a.m0(), new e0(emittedSource, null), coroutineLiveData$clearSource$1);
                if (objC != coroutineSingletons) {
                    objC = l.a;
                }
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            gVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (g) coroutineLiveData$clearSource$1.L$0;
            kotlin.g.b(obj);
        }
        gVar.f2908n = null;
        return l.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r7 == r1) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(@org.jetbrains.annotations.NotNull androidx.p002lifecycle.LiveData r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.p002lifecycle.CoroutineLiveData$emitSource$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.lifecycle.CoroutineLiveData$emitSource$1 r0 = (androidx.p002lifecycle.CoroutineLiveData$emitSource$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$emitSource$1 r0 = new androidx.lifecycle.CoroutineLiveData$emitSource$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            androidx.lifecycle.g r6 = (androidx.p002lifecycle.g) r6
            kotlin.g.b(r7)
            goto L71
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$1
            androidx.lifecycle.LiveData r6 = (androidx.p002lifecycle.LiveData) r6
            java.lang.Object r2 = r0.L$0
            androidx.lifecycle.g r2 = (androidx.p002lifecycle.g) r2
            kotlin.g.b(r7)
            r7 = r6
            r6 = r2
            goto L56
        L44:
            kotlin.g.b(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.p(r0)
            if (r7 != r1) goto L54
            goto L70
        L54:
            r7 = r6
            r6 = r5
        L56:
            r0.L$0 = r6
            r2 = 0
            r0.L$1 = r2
            r0.label = r3
            ax1.b r3 = kotlinx.coroutines.q0.a
            kotlinx.coroutines.s1 r3 = kotlinx.coroutines.internal.u.a
            kotlinx.coroutines.s1 r3 = r3.m0()
            androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2 r4 = new androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2
            r4.<init>(r6, r7, r2)
            java.lang.Object r7 = kotlinx.coroutines.f.c(r3, r4, r0)
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            androidx.lifecycle.EmittedSource r7 = (androidx.p002lifecycle.EmittedSource) r7
            r6.f2908n = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.p002lifecycle.g.q(androidx.lifecycle.LiveData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
