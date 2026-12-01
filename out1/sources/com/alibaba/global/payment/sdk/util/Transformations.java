package com.alibaba.global.payment.sdk.util;

import androidx.annotation.CheckResult;
import androidx.annotation.MainThread;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "Transformations")
public final class Transformations {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final /* synthetic */ class a implements f0, kotlin.jvm.internal.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Transformations$safeMap$1 f11153a;

        public a(Transformations$safeMap$1 transformations$safeMap$1) {
            this.f11153a = transformations$safeMap$1;
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1665516504") ? (kotlin.c) iSurgeon.surgeon$dispatch("-1665516504", new Object[]{this}) : this.f11153a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1967532475")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1967532475", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof kotlin.jvm.internal.f)) {
                return kotlin.jvm.internal.i.a(b(), ((kotlin.jvm.internal.f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1113918606") ? ((Integer) iSurgeon.surgeon$dispatch("-1113918606", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    @JvmName(name = "map")
    @NotNull
    @CheckResult
    @MainThread
    public static final <X, Y> LiveData<Y> a(@NotNull final LiveData<X> liveData, @NotNull final kv1.l<X, Y> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157783334")) {
            return (LiveData) iSurgeon.surgeon$dispatch("157783334", new Object[]{liveData, lVar});
        }
        kotlin.jvm.internal.i.f(liveData, "<this>");
        kotlin.jvm.internal.i.f(lVar, "transform");
        final d0 d0Var = new d0();
        d0Var.n(liveData, new a(new kv1.l<X, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.util.Transformations$safeMap$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m212invoke(obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m212invoke(X x10) {
                Object obj;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "837583946")) {
                    iSurgeon2.surgeon$dispatch("837583946", new Object[]{this, x10});
                    return;
                }
                d0<Y> d0Var2 = d0Var;
                try {
                    obj = Result.constructor-impl(lVar.invoke(x10));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                d0Var2.m((Y) obj);
            }
        }));
        return d0Var;
    }
}
