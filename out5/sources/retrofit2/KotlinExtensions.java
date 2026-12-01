package retrofit2;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "KotlinExtensions")
public final class KotlinExtensions {

    public static final class a implements Runnable {
        public final /* synthetic */ kotlin.coroutines.e a;
        public final /* synthetic */ Exception b;

        public a(Exception exc, kotlin.coroutines.e eVar) {
            this.a = eVar;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IntrinsicsKt__IntrinsicsJvmKt.c(this.a).resumeWith(Result.m42constructorimpl(kotlin.g.a(this.b)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object a(@NotNull Exception exc, @NotNull kotlin.coroutines.e<?> eVar) throws Throwable {
        KotlinExtensions$suspendAndThrow$1 kotlinExtensions$suspendAndThrow$1;
        if (eVar instanceof KotlinExtensions$suspendAndThrow$1) {
            kotlinExtensions$suspendAndThrow$1 = (KotlinExtensions$suspendAndThrow$1) eVar;
            int i = kotlinExtensions$suspendAndThrow$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kotlinExtensions$suspendAndThrow$1.label = i - Integer.MIN_VALUE;
            } else {
                kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(eVar);
            }
        } else {
            kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(eVar);
        }
        Object obj = kotlinExtensions$suspendAndThrow$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = kotlinExtensions$suspendAndThrow$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return kotlin.l.a;
        }
        kotlin.g.b(obj);
        kotlinExtensions$suspendAndThrow$1.L$0 = exc;
        kotlinExtensions$suspendAndThrow$1.label = 1;
        q0.a.j0(kotlinExtensions$suspendAndThrow$1.getContext(), new a(exc, kotlinExtensions$suspendAndThrow$1));
        return coroutineSingletons;
    }
}
