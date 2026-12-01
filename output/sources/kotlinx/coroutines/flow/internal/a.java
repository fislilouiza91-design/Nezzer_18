package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,132:1\n28#2,4:133\n28#2,4:138\n28#2,4:144\n20#3:137\n20#3:142\n20#3:148\n1#4:143\n13579#5,2:149\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n*L\n30#1:133,4\n45#1:138,4\n76#1:144,4\n30#1:137\n45#1:142\n76#1:148\n95#1:149,2\n*E\n"})
public abstract class a<S extends c<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public S[] f59974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public r f59977d;

    @NotNull
    public final r b() {
        r rVar;
        synchronized (this) {
            rVar = this.f59977d;
            if (rVar == null) {
                int i12 = this.f59975b;
                rVar = new r(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
                rVar.a(Integer.valueOf(i12));
                this.f59977d = rVar;
            }
        }
        return rVar;
    }

    @NotNull
    public final S e() {
        S s12;
        r rVar;
        synchronized (this) {
            try {
                S[] sArr = this.f59974a;
                if (sArr == null) {
                    sArr = (S[]) h();
                    this.f59974a = sArr;
                } else if (this.f59975b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    kotlin.jvm.internal.i.e(objArrCopyOf, "copyOf(this, newSize)");
                    this.f59974a = (S[]) ((c[]) objArrCopyOf);
                    sArr = (S[]) ((c[]) objArrCopyOf);
                }
                int i12 = this.f59976c;
                do {
                    s12 = sArr[i12];
                    if (s12 == null) {
                        s12 = (S) g();
                        sArr[i12] = s12;
                    }
                    i12++;
                    if (i12 >= sArr.length) {
                        i12 = 0;
                    }
                } while (!s12.a(this));
                this.f59976c = i12;
                this.f59975b++;
                rVar = this.f59977d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (rVar != null) {
            rVar.w(1);
        }
        return s12;
    }

    @NotNull
    public abstract S g();

    @NotNull
    public abstract c[] h();

    public final void i(@NotNull S s12) {
        r rVar;
        int i12;
        kotlin.coroutines.e[] eVarArrB;
        synchronized (this) {
            try {
                int i13 = this.f59975b - 1;
                this.f59975b = i13;
                rVar = this.f59977d;
                if (i13 == 0) {
                    this.f59976c = 0;
                }
                kotlin.jvm.internal.i.d(s12, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = s12.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (kotlin.coroutines.e eVar : eVarArrB) {
            if (eVar != null) {
                eVar.resumeWith(Result.m197constructorimpl(kotlin.l.f58020a));
            }
        }
        if (rVar != null) {
            rVar.w(-1);
        }
    }
}
