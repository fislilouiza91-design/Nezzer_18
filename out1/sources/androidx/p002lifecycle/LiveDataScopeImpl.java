package androidx.p002lifecycle;

import android.annotation.SuppressLint;
import ax1.b;
import com.alibaba.global.payment.sdk.repo.PaymentRepository$submit$1;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class LiveDataScopeImpl<T> implements c0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g<T> f2847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f2848b;

    /* JADX INFO: renamed from: androidx.lifecycle.LiveDataScopeImpl$emit$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        final /* synthetic */ T $value;
        int label;
        final /* synthetic */ LiveDataScopeImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LiveDataScopeImpl<T> liveDataScopeImpl, T t7, e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.this$0 = liveDataScopeImpl;
            this.$value = t7;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            return new AnonymousClass2(this.this$0, this.$value, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                g.b(obj);
                g<T> gVar = this.this$0.f2847a;
                this.label = 1;
                if (gVar.p(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            this.this$0.f2847a.m(this.$value);
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            return create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public LiveDataScopeImpl(@NotNull g<T> gVar, @NotNull h hVar) {
        i.f(hVar, "context");
        this.f2847a = gVar;
        b bVar = q0.a;
        this.f2848b = hVar.plus(u.a.m0());
    }

    @Override // androidx.p002lifecycle.c0
    @Nullable
    public final Object a(@NotNull LiveData liveData, @NotNull PaymentRepository$submit$1 paymentRepository$submit$1) {
        return f.c(this.f2848b, new LiveDataScopeImpl$emitSource$2(this, liveData, null), paymentRepository$submit$1);
    }

    @Override // androidx.p002lifecycle.c0
    @SuppressLint({"NullSafeMutableLiveData"})
    @Nullable
    public final Object emit(T t7, @NotNull e<? super l> eVar) {
        Object objC = f.c(this.f2848b, new AnonymousClass2(this, t7, null), eVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : l.a;
    }
}
