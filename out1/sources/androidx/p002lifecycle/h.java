package androidx.p002lifecycle;

import ax1.b;
import com.alibaba.global.payment.sdk.repo.PaymentRepository$submit$1;
import kotlin.c;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.z;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    public static final class a implements f0, f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f2910a;

        public a(l lVar) {
            this.f2910a = lVar;
        }

        @NotNull
        public final c<?> b() {
            return this.f2910a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof f0) || !(obj instanceof f)) {
                return false;
            }
            return this.f2910a.equals(((f) obj).b());
        }

        public final int hashCode() {
            return this.f2910a.hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f2910a.invoke(obj);
        }
    }

    public static g a(z zVar, PaymentRepository$submit$1 paymentRepository$submit$1) {
        i.f(zVar, "context");
        final g gVar = new g();
        a2 a2Var = new a2(zVar.get(i1.b.a));
        b bVar = q0.a;
        s1 s1VarM0 = u.a.m0();
        s1VarM0.getClass();
        gVar.f2907m = new b<>(gVar, paymentRepository$submit$1, f0.a(kotlin.coroutines.h.a.a.b(zVar, s1VarM0).plus(a2Var)), new kv1.a<kotlin.l>() { // from class: androidx.lifecycle.CoroutineLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m79invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m79invoke() {
                gVar.f2907m = null;
            }
        });
        return gVar;
    }
}
