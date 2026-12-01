package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<Object, x70.c> a = new LinkedHashMap<>();

    @NotNull
    public final ArrayList b = new ArrayList();

    @Nullable
    public Lambda c;

    @Nullable
    public FunctionReferenceImpl d;

    @Nullable
    public Lambda e;

    @Nullable
    public Lambda f;

    public final void a(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113987375")) {
            iSurgeon.surgeon$dispatch("1113987375", new Object[]{this, fVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        Collection<x70.c> collectionValues = this.a.values();
        kotlin.jvm.internal.i.e(collectionValues, "floorHandlers.values");
        Iterator it = kotlin.collections.y.i0(collectionValues).iterator();
        while (it.hasNext() && !((x70.c) it.next()).I0(fVar)) {
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409343990")) {
            iSurgeon.surgeon$dispatch("-409343990", new Object[]{this});
            return;
        }
        this.a.clear();
        this.b.clear();
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172244707")) {
            iSurgeon.surgeon$dispatch("1172244707", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    public final void d(@NotNull x70.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961354384")) {
            iSurgeon.surgeon$dispatch("961354384", new Object[]{this, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "event");
        Lambda lambda = this.c;
        if (lambda != null) {
            lambda.invoke(eVar);
        }
    }

    public final void e(@NotNull q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570249429")) {
            iSurgeon.surgeon$dispatch("-1570249429", new Object[]{this, qVar});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "event");
        FunctionReferenceImpl functionReferenceImpl = this.d;
        if (functionReferenceImpl != null) {
            functionReferenceImpl.invoke(qVar);
        }
    }

    public final void f(@NotNull x70.c cVar, @NotNull x70.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513618371")) {
            iSurgeon.surgeon$dispatch("1513618371", new Object[]{this, cVar, cVar2});
        } else {
            this.a.put(cVar, cVar2);
        }
    }

    public final void g(@NotNull kv1.l<? super x70.e, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068320523")) {
            iSurgeon.surgeon$dispatch("1068320523", new Object[]{this, lVar});
        } else {
            this.c = (Lambda) lVar;
        }
    }

    public final void h(@NotNull kv1.l<? super q, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032097652")) {
            iSurgeon.surgeon$dispatch("-1032097652", new Object[]{this, lVar});
        } else {
            this.d = (FunctionReferenceImpl) lVar;
        }
    }

    public final void i(@NotNull kv1.l<? super Map<String, String>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041518669")) {
            iSurgeon.surgeon$dispatch("-2041518669", new Object[]{this, lVar});
        } else {
            this.f = (Lambda) lVar;
        }
    }

    public final void j(@NotNull kv1.p<? super String, ? super Map<String, String>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669847429")) {
            iSurgeon.surgeon$dispatch("-669847429", new Object[]{this, pVar});
        } else {
            kotlin.jvm.internal.i.f(pVar, "handler");
            this.e = (Lambda) pVar;
        }
    }

    public final void k(@NotNull String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399165597")) {
            iSurgeon.surgeon$dispatch("1399165597", new Object[]{this, str, map});
            return;
        }
        kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        kotlin.jvm.internal.i.f(map, "params");
        Lambda lambda = this.e;
        if (lambda != null) {
            lambda.invoke(str, map);
        }
    }

    public final void l(@NotNull x70.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170343395")) {
            iSurgeon.surgeon$dispatch("170343395", new Object[]{this, cVar});
        } else {
            this.a.remove(cVar);
        }
    }

    public final void m(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467545219")) {
            iSurgeon.surgeon$dispatch("-467545219", new Object[]{this, map});
            return;
        }
        Lambda lambda = this.f;
        if (lambda != null) {
            lambda.invoke(map);
        }
    }
}
