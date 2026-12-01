package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.order.ui.StatusTabsHolder$wireTracking$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n0 extends u implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.order.ui.c0 a;

    @NotNull
    public final List<x70.m> b;

    @NotNull
    public String c;

    @NotNull
    public final androidx.lifecycle.e0<String> d;

    @Nullable
    public StatusTabsHolder$wireTracking$1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull IGalaxyComponent iGalaxyComponent) {
        JSONArray jSONArray;
        EmptyList emptyList;
        Object next;
        String strA;
        super(iGalaxyComponent);
        String strA2 = InitSecurityBridge.BLANK_STRING;
        this.c = InitSecurityBridge.BLANK_STRING;
        this.d = new androidx.lifecycle.e0<>();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177359458")) {
            emptyList = (List) iSurgeon.surgeon$dispatch("-1177359458", new Object[]{this, iGalaxyComponent});
        } else {
            JSONObject fields = iGalaxyComponent.getFields();
            if (fields == null || (jSONArray = fields.getJSONArray("statusTabs")) == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                EmptyList arrayList = new ArrayList();
                int size = jSONArray.size();
                for (int i = 0; i < size; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                        string = string == null ? InitSecurityBridge.BLANK_STRING : string;
                        if (string.length() != 0) {
                            String string2 = jSONObject.getString("code");
                            string2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
                            String string3 = jSONObject.getString("selected");
                            arrayList.add(new x70.m(string, string2, "true".equalsIgnoreCase(string3 == null ? "false" : string3)));
                        }
                    }
                }
                emptyList = arrayList;
            }
        }
        this.b = emptyList;
        Iterator it = ((Iterable) emptyList).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((x70.m) next).b());
        x70.m mVar = (x70.m) next;
        if (mVar == null || (strA = mVar.a()) == null) {
            x70.m mVar2 = (x70.m) kotlin.collections.y.I(this.b);
            if (mVar2 != null) {
                strA2 = mVar2.a();
            }
        } else {
            strA2 = strA;
        }
        this.c = strA2;
    }

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599527944")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1599527944", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        if (fVar instanceof x70.f.c) {
            x70.f.c cVar = (x70.f.c) fVar;
            this.c = cVar.a();
            this.d.j(cVar.a());
        }
        return false;
    }

    @NotNull
    public final String N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "574591015") ? (String) iSurgeon.surgeon$dispatch("574591015", new Object[]{this}) : this.c;
    }

    @NotNull
    public final androidx.lifecycle.e0<String> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1492730974") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1492730974", new Object[]{this}) : this.d;
    }

    @NotNull
    public final List<x70.m> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1930123769") ? (List) iSurgeon.surgeon$dispatch("-1930123769", new Object[]{this}) : this.b;
    }

    public final void S0(@NotNull String str) {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446812132")) {
            iSurgeon.surgeon$dispatch("-1446812132", new Object[]{this, str});
            return;
        }
        String str2 = this.c;
        this.c = str;
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var == null || (rVarB = c0Var.b()) == null) {
            return;
        }
        if (str2.length() <= 0) {
            str2 = null;
        }
        rVarB.d(new x70.e.b(str, str2));
    }

    public final void T0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740014113")) {
            iSurgeon.surgeon$dispatch("-740014113", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var != null && (rVarB = c0Var.b()) != null) {
            rVarB.l(this);
        }
        this.a = null;
    }

    public final void U0(@NotNull String str) {
        String strC;
        j0 j0VarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191082249")) {
            iSurgeon.surgeon$dispatch("-191082249", new Object[]{this, str});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var == null || (j0VarA = c0Var.a()) == null || (strC = j0VarA.c()) == null) {
            strC = OrderListActivity.PAGE_NAME;
        }
        Map mapA = com.alibaba.global.payment.cards.d.a(INoCaptchaComponent.status, str);
        StatusTabsHolder$wireTracking$1 statusTabsHolder$wireTracking$1 = this.e;
        if (statusTabsHolder$wireTracking$1 != null) {
            statusTabsHolder$wireTracking$1.invoke(strC, "StatusClick", mapA);
        }
    }

    public final void V0(@NotNull String str) {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869686360")) {
            iSurgeon.surgeon$dispatch("869686360", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "code");
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var == null || (rVarB = c0Var.b()) == null) {
            return;
        }
        rVarB.m(kotlin.collections.h0.b(new Pair("tabType", str)));
    }

    public final void W0(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797849414")) {
            iSurgeon.surgeon$dispatch("797849414", new Object[]{this, c0Var});
            return;
        }
        kotlin.jvm.internal.i.f(c0Var, "ctx");
        this.a = c0Var;
        c0Var.b().f(this, this);
    }

    public final void X0(@Nullable kv1.q<? super String, ? super String, ? super Map<String, String>, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417834932")) {
            iSurgeon.surgeon$dispatch("-1417834932", new Object[]{this, qVar});
        } else {
            this.e = (StatusTabsHolder$wireTracking$1) qVar;
        }
    }
}
