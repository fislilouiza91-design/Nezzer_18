package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ g a;
    public final /* synthetic */ SearchPageViewModel$requestStream$1.AnonymousClass1 b;
    public final /* synthetic */ Ref.ObjectRef<fy.a> c;
    public final /* synthetic */ Ref.IntRef d;

    public h(g gVar, SearchPageViewModel$requestStream$1.AnonymousClass1 anonymousClass1, Ref.ObjectRef objectRef, Ref.IntRef intRef) {
        this.a = gVar;
        this.b = anonymousClass1;
        this.c = objectRef;
        this.d = intRef;
    }

    @Override // z10.p
    public final void a(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull String str2, @Nullable Object obj) {
        List<wx.a> listC;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433958995")) {
            iSurgeon.surgeon$dispatch("-433958995", new Object[]{this, jSONObject, str, str2, obj});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(str2, "traceId");
        g gVar = this.a;
        SearchResultFragment.AnonymousClass4 anonymousClass4 = gVar.g;
        if (anonymousClass4 != null) {
            anonymousClass4.invoke(obj, str2);
        }
        Ref.ObjectRef<fy.a> objectRef = this.c;
        SearchPageViewModel$requestStream$1.AnonymousClass1 anonymousClass1 = this.b;
        Ref.IntRef intRef = this.d;
        if (str != null && !str.equals("1")) {
            fy.a aVar = (fy.a) objectRef.element;
            if (aVar == null || (listC = gVar.i.c(jSONObject, aVar, intRef.element)) == null) {
                listC = EmptyList.INSTANCE;
            }
            intRef.element = listC.size() + intRef.element;
            anonymousClass1.d(listC);
            return;
        }
        a20.c cVarE = gVar.e(jSONObject);
        if (cVarE == null) {
            anonymousClass1.b(new z10.b(-1, "Parse error", null, null));
            return;
        }
        fy.a aVarG = cVarE.g();
        if (aVarG != null) {
            aVarG.l(str2);
        }
        gVar.b(cVarE);
        objectRef.element = cVarE.g();
        List<wx.a> listA = cVarE.a();
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                if ((((wx.a) it.next()) instanceof com.aliexpress.android.aesearch.common.floor.product.d) && (i = i + 1) < 0) {
                    r.k();
                    throw null;
                }
            }
        }
        intRef.element = i;
        anonymousClass1.c(cVarE);
    }

    @Override // z10.p
    public final void b(@NotNull z10.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899620625")) {
            iSurgeon.surgeon$dispatch("899620625", new Object[]{this, bVar});
        } else {
            kotlin.jvm.internal.i.f(bVar, "errorInfo");
            this.b.b(bVar);
        }
    }

    @Override // z10.p
    public final void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803606017")) {
            iSurgeon.surgeon$dispatch("1803606017", new Object[]{this});
            return;
        }
        SearchResultFragment.AnonymousClass5 anonymousClass5 = this.a.h;
        if (anonymousClass5 != null) {
            anonymousClass5.invoke();
        }
        this.b.a();
    }
}
