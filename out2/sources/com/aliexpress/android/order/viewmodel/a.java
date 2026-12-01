package com.aliexpress.android.order.viewmodel;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    @NotNull
    public final androidx.lifecycle.e0<q> b = new androidx.lifecycle.e0<>();

    @Nullable
    public Lambda c;

    public a(@NotNull kv1.a<? extends g> aVar) {
        this.a = (Lambda) aVar;
    }

    @NotNull
    public final androidx.lifecycle.e0<q> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "939926027") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("939926027", new Object[]{this}) : this.b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(@NotNull q qVar) throws NoWhenBranchMatchedException {
        Activity activity;
        g gVar;
        Activity activity2;
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329625403")) {
            iSurgeon.surgeon$dispatch("329625403", new Object[]{this, qVar});
            return;
        }
        boolean z2 = qVar instanceof q.d;
        Lambda lambda = this.a;
        kotlin.l lVar = null;
        str = null;
        String str = null;
        if (!z2) {
            if (qVar instanceof q.c) {
                g gVar2 = (g) lambda.invoke();
                if (gVar2 == null || (activity = gVar2.getActivity()) == null) {
                    return;
                }
                activity.finish();
                return;
            }
            boolean z3 = qVar instanceof q.b;
            androidx.lifecycle.e0<q> e0Var = this.b;
            if (!z3) {
                if (qVar instanceof q.f ? true : qVar instanceof q.a ? true : qVar instanceof q.h ? true : qVar instanceof q.e ? true : qVar instanceof q.g) {
                    e0Var.j(qVar);
                    return;
                }
                return;
            }
            Lambda lambda2 = this.c;
            if (lambda2 != null) {
                lambda2.invoke(qVar);
                lVar = kotlin.l.a;
            }
            if (lVar == null) {
                e0Var.j(qVar);
                return;
            }
            return;
        }
        q.d dVar = (q.d) qVar;
        String strC = dVar.c();
        Map<String, Object> mapB = dVar.b();
        Map<String, String> mapA = dVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1763695519")) {
            iSurgeon2.surgeon$dispatch("-1763695519", new Object[]{this, strC, mapB, mapA});
            return;
        }
        if (strC.length() == 0 || (gVar = (g) lambda.invoke()) == null || (activity2 = gVar.getActivity()) == null) {
            return;
        }
        if (!kotlin.jvm.internal.i.a(z70.b.a.b(activity2, strC), z70.b.a.C0249a.a)) {
            if (mapB != null && !mapB.isEmpty()) {
                try {
                    obj = Result.constructor-impl(JSON.toJSONString(mapB));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("BottomActionDispatch", i.a.a(th2, new StringBuilder("toJSONString extras failed: ")), new Object[0]);
                    mapC.put("print", th2.toString());
                    mapC.put("tag", "BottomActionDispatch_toJsonString");
                    ke.i.u("OrderJSONParseError", mapC);
                }
                str = (String) (Result.isFailure-impl(obj) ? null : obj);
            }
            z70.b.a.a(activity2, strC, str);
            return;
        }
        boolean z4 = mapB == null || mapB.isEmpty();
        if (mapA != null && !mapA.isEmpty()) {
            z = false;
        }
        if (z4 && z) {
            Nav.d(activity2).z(strC);
            return;
        }
        Bundle bundle = new Bundle();
        if (mapA != null) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        if (!z4) {
            kotlin.jvm.internal.i.c(mapB);
            bundle.putSerializable(AHEWrapperView.DATA, new HashMap(mapB));
        }
        androidx.credentials.e.c(activity2, bundle, strC);
    }

    public final void c(@Nullable kv1.l<? super q.b, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499541145")) {
            iSurgeon.surgeon$dispatch("499541145", new Object[]{this, lVar});
        } else {
            this.c = (Lambda) lVar;
        }
    }
}
