package com.aliexpress.android.moduleaidetail.ui.event;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.d1;
import java.util.List;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d1 a;

    @Nullable
    public vm.b b;
    public boolean c;

    @NotNull
    public final com.alibaba.aliexpress.android.search.activate.nav.activate.f d = new com.alibaba.aliexpress.android.search.activate.nav.activate.f(this, 1);

    public g(@NotNull d1 d1Var) {
        this.a = d1Var;
    }

    public static EventStatus a(g gVar, xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565290722")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("565290722", new Object[]{gVar, aVar});
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        Object objA = aVar != null ? aVar.a() : null;
        JSONObject jSONObject = objA instanceof JSONObject ? (JSONObject) objA : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "695022405")) {
            iSurgeon2.surgeon$dispatch("695022405", new Object[]{gVar, jSONObject});
        } else {
            String string = jSONObject != null ? jSONObject.getString("eventId") : null;
            boolean booleanValue = jSONObject != null ? jSONObject.getBooleanValue("result") : false;
            List listM = string != null ? w.M(string, new String[]{"_"}, 0, 6) : null;
            String str = listM != null ? (String) y.J(0, listM) : null;
            String str2 = listM != null ? (String) y.J(1, listM) : null;
            boolean z = kotlin.jvm.internal.i.a(str, "add") && !booleanValue;
            boolean zA = kotlin.jvm.internal.i.a(str, "async");
            d1 d1Var = gVar.a;
            boolean z2 = zA && !kotlin.jvm.internal.i.a(str2, String.valueOf(d1Var.a()));
            if (!z && !z2) {
                d1Var.b(string);
            }
            d1Var.c();
        }
        return EventStatus.SUCCESS;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954516960")) {
            iSurgeon.surgeon$dispatch("1954516960", new Object[]{this});
        } else {
            if (this.c) {
                return;
            }
            this.b = new vm.b("AEDefaultCartDataDidUpdate", this.d);
            vm.e.a().b(this.b);
            this.c = true;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-318291673")) {
            iSurgeon.surgeon$dispatch("-318291673", new Object[]{this});
            return;
        }
        if (this.c) {
            vm.b bVar = this.b;
            if (bVar != null) {
                vm.e.a().g(bVar);
            }
            this.b = null;
            this.c = false;
        }
    }
}
