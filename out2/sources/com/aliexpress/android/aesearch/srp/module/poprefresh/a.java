package com.aliexpress.android.aesearch.srp.module.poprefresh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import h10.b;
import j00.c;
import j00.d;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.k0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__popRefresh__";

    @Nullable
    public b d;

    @Nullable
    public PopRefreshModule$registerBroadcastReceiver$receiver$1 e;

    @Nullable
    public Context f;

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1364686879") ? (String) iSurgeon.surgeon$dispatch("-1364686879", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.BroadcastReceiver, com.aliexpress.android.aesearch.srp.module.poprefresh.PopRefreshModule$registerBroadcastReceiver$receiver$1] */
    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443962901")) {
            iSurgeon.surgeon$dispatch("-443962901", new Object[]{this, dVar});
            return;
        }
        this.d = new b();
        this.f = dVar.d().getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-385303133")) {
            iSurgeon2.surgeon$dispatch("-385303133", new Object[]{this});
        } else {
            try {
                EventCenter.b().e(this, new EventType[]{EventType.build("AEPopBroadcast", 0, EventType.ThreadMode.MainThread)});
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1649912322")) {
            iSurgeon3.surgeon$dispatch("1649912322", new Object[]{this});
            return;
        }
        Context context = this.f;
        if (context == null) {
            return;
        }
        try {
            ?? r0 = new BroadcastReceiver() { // from class: com.aliexpress.android.aesearch.srp.module.poprefresh.PopRefreshModule$registerBroadcastReceiver$receiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                    h10.a aVarB;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-46560907")) {
                        iSurgeon4.surgeon$dispatch("-46560907", new Object[]{this, context2, intent});
                        return;
                    }
                    if (intent == null) {
                        return;
                    }
                    Bundle extras = intent.getExtras();
                    Object obj = extras != null ? extras.get("param") : null;
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                    b bVar = this.this$0.d;
                    if (bVar == null || (aVarB = bVar.b(jSONString)) == null) {
                        return;
                    }
                    this.this$0.p(aVarB);
                }
            };
            this.e = r0;
            l2.a.b(context).c((BroadcastReceiver) r0, new IntentFilter("AEPopBroadcast"));
        } catch (Exception unused2) {
        }
    }

    @Override // j00.c
    public final void g() {
        PopRefreshModule$registerBroadcastReceiver$receiver$1 popRefreshModule$registerBroadcastReceiver$receiver$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801433492")) {
            iSurgeon.surgeon$dispatch("801433492", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1713218812")) {
            iSurgeon2.surgeon$dispatch("1713218812", new Object[]{this});
        } else {
            try {
                EventCenter.b().f(this);
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-470947173")) {
            iSurgeon3.surgeon$dispatch("-470947173", new Object[]{this});
        } else {
            Context context = this.f;
            if (context != null && (popRefreshModule$registerBroadcastReceiver$receiver$1 = this.e) != null) {
                try {
                    l2.a.b(context).e(popRefreshModule$registerBroadcastReceiver$receiver$1);
                } catch (Exception unused2) {
                }
                this.e = null;
            }
        }
        this.d = null;
        this.f = null;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        h10.a aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "616078042")) {
            iSurgeon.surgeon$dispatch("616078042", new Object[]{this, eventBean});
            return;
        }
        Object obj = eventBean != null ? eventBean.object : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        b bVar = this.d;
        if (bVar == null || (aVarC = bVar.c(jSONString)) == null) {
            return;
        }
        p(aVarC);
    }

    public final void p(h10.a aVar) {
        Map<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160987975")) {
            iSurgeon.surgeon$dispatch("160987975", new Object[]{this, aVar});
            return;
        }
        if (!(aVar instanceof h10.a.C0126a)) {
            if (aVar instanceof h10.a.b) {
                k(null, "event_pop_price_anim_requested");
                k(null, "event_page_refresh");
                return;
            } else {
                if (aVar instanceof h10.a.c) {
                    Pair[] pairArr = (Pair[]) k0.t(((h10.a.c) aVar).a()).toArray(new Pair[0]);
                    k(new i((Pair<String, String>[]) Arrays.copyOf(pairArr, pairArr.length)), "event_page_refresh");
                    return;
                }
                return;
            }
        }
        h10.a.C0126a c0126a = (h10.a.C0126a) aVar;
        i iVar = new i((Pair<String, String>[]) new Pair[]{new Pair(c0126a.a(), c0126a.b())});
        k(null, "event_pop_price_anim_requested");
        k(iVar, "event_page_refresh");
        String strA = c0126a.a();
        String strB = c0126a.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1309712680")) {
            iSurgeon2.surgeon$dispatch("-1309712680", new Object[]{this, strA, strB});
            return;
        }
        try {
            b bVar = this.d;
            if (bVar != null && (mapA = bVar.a(strA, strB)) != null) {
                ke.i.E("Page_ProductList", "Page_ProductList_PopNotifySearch", "a1z65.search.pop.1000", mapA);
            }
        } catch (Exception unused) {
        }
    }
}
