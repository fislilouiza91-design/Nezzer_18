package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.d0;
import kotlin.jvm.internal.Ref;
import kv1.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    @NotNull
    public static d0 a(@NotNull C0250e0 c0250e0, @NotNull C0250e0 c0250e1, @NotNull d0 d0Var, final boolean z10, @NotNull final kv1.q qVar) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = null;
        final d0 d0Var2 = new d0();
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.alibaba.arch.lifecycle.TransformationsExt$mapExt$updateWrapper$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m200invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m200invoke() {
                Object objInvoke = qVar.invoke(objectRef.element, objectRef2.element, objectRef3.element);
                if (objInvoke == null && z10) {
                    return;
                }
                d0Var2.m(objInvoke);
            }
        };
        d0Var2.n(c0250e0, new h(objectRef, aVar));
        d0Var2.n(c0250e1, new i(objectRef2, aVar));
        d0Var2.n(d0Var, new j(objectRef3, aVar));
        return d0Var2;
    }

    public static d0 b(d0 d0Var, d0 d0Var2, d0 d0Var3, d0 d0Var4, final r rVar) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = null;
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = null;
        final d0 d0Var5 = new d0();
        final boolean z10 = false;
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.alibaba.arch.lifecycle.TransformationsExt$mapExt$updateWrapper$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m201invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m201invoke() {
                Object objInvoke = rVar.invoke(objectRef.element, objectRef2.element, objectRef3.element, objectRef4.element);
                if (objInvoke == null && z10) {
                    return;
                }
                d0Var5.m(objInvoke);
            }
        };
        d0Var5.n(d0Var, new k(objectRef, aVar));
        d0Var5.n(d0Var2, new l(objectRef2, aVar));
        d0Var5.n(d0Var3, new m(objectRef3, aVar));
        d0Var5.n(d0Var4, new n(objectRef4, aVar));
        return d0Var5;
    }

    public static d0 c(C0250e0 c0250e0, C0250e0 c0250e1, final kv1.p pVar) {
        kotlin.jvm.internal.i.g(pVar, "update");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        final d0 d0Var = new d0();
        final boolean z10 = false;
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.alibaba.arch.lifecycle.TransformationsExt$mapExt$updateWrapper$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m199invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m199invoke() {
                Object objInvoke = pVar.invoke(objectRef.element, objectRef2.element);
                if (objInvoke == null && z10) {
                    return;
                }
                d0Var.m(objInvoke);
            }
        };
        d0Var.n(c0250e0, new f(objectRef, aVar));
        d0Var.n(c0250e1, new g(objectRef2, aVar));
        return d0Var;
    }

    @NotNull
    public static d0 d(@NotNull d0 d0Var, @NotNull d0 d0Var2, @NotNull kv1.p pVar) {
        kotlin.jvm.internal.i.g(pVar, "update");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        d0 d0Var3 = new d0();
        d0Var3.n(d0Var, new o(d0Var3, objectRef, pVar, objectRef2));
        d0Var3.n(d0Var2, new p(d0Var3, objectRef, pVar, objectRef2));
        return d0Var3;
    }
}
