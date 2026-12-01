package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CompletedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,662:1\n1#2:663\n*E\n"})
public final class s {

    @JvmField
    @Nullable
    public final Object a;

    @JvmField
    @Nullable
    public final h b;

    @JvmField
    @Nullable
    public final kv1.l<Throwable, kotlin.l> c;

    @JvmField
    @Nullable
    public final Object d;

    @JvmField
    @Nullable
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@Nullable Object obj, @Nullable h hVar, @Nullable kv1.l<? super Throwable, kotlin.l> lVar, @Nullable Object obj2, @Nullable Throwable th) {
        this.a = obj;
        this.b = hVar;
        this.c = lVar;
        this.d = obj2;
        this.e = th;
    }

    public static s a(s sVar, h hVar, CancellationException cancellationException, int i) {
        Object obj = sVar.a;
        if ((i & 2) != 0) {
            hVar = sVar.b;
        }
        h hVar2 = hVar;
        kv1.l<Throwable, kotlin.l> lVar = sVar.c;
        Object obj2 = sVar.d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = sVar.e;
        }
        sVar.getClass();
        return new s(obj, hVar2, lVar, obj2, th);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.i.a(this.a, sVar.a) && kotlin.jvm.internal.i.a(this.b, sVar.b) && kotlin.jvm.internal.i.a(this.c, sVar.c) && kotlin.jvm.internal.i.a(this.d, sVar.d) && kotlin.jvm.internal.i.a(this.e, sVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        h hVar = this.b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        kv1.l<Throwable, kotlin.l> lVar = this.c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ s(Object obj, h hVar, kv1.l lVar, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : hVar, (kv1.l<? super Throwable, kotlin.l>) ((i & 4) != 0 ? null : lVar), (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
