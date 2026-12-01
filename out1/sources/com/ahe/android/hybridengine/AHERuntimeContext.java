package com.ahe.android.hybridengine;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.ahe.android.hybridengine.customevent.AHECustomEventCenter;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHERuntimeContext implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEWidgetNode f4857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<JSONObject> f4858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, s4.d> f4859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f4860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f4867k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4870n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.ahe.android.hybridengine.eventchain.f f4873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g0 f4874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AHETemplateItem f4875s;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4868l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4869m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4871o = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHERefreshType {
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHETemplateItem f4876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public JSONObject f4877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f4878c;

        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1485845632")) {
                return (a) iSurgeon.surgeon$dispatch("-1485845632", new Object[]{this});
            }
            a aVar = new a();
            aVar.f4876a = this.f4876a;
            aVar.f4878c = this.f4878c;
            aVar.f4877b = this.f4877b;
            return aVar;
        }
    }

    public final AHELongSparseArray<a1> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706470311")) {
            return (AHELongSparseArray) iSurgeon.surgeon$dispatch("1706470311", new Object[]{this});
        }
        WeakReference<AHELongSparseArray<a1>> weakReference = this.f4874r.f5139i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void A0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145557774")) {
            iSurgeon.surgeon$dispatch("1145557774", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4868l = i10;
        }
    }

    public final a1 B(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127506562")) {
            return (a1) iSurgeon.surgeon$dispatch("-2127506562", new Object[]{this, Long.valueOf(j10)});
        }
        WeakReference<AHELongSparseArray<a1>> weakReference = this.f4874r.f5139i;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f4874r.f5139i.get().get(j10);
    }

    public final void B0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146029069")) {
            iSurgeon.surgeon$dispatch("-2146029069", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4872p = i10;
        }
    }

    public final void C0(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484175031")) {
            iSurgeon.surgeon$dispatch("484175031", new Object[]{this, obj});
        } else {
            this.f4862f = obj;
        }
    }

    public final int D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1505550348") ? ((Integer) iSurgeon.surgeon$dispatch("-1505550348", new Object[]{this})).intValue() : this.f4870n;
    }

    public final void D0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345807962")) {
            iSurgeon.surgeon$dispatch("-345807962", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4863g = i10;
        }
    }

    public final void E0(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613484567")) {
            iSurgeon.surgeon$dispatch("613484567", new Object[]{this, aHEWidgetNode});
        } else {
            this.f4857a = aHEWidgetNode;
        }
    }

    public final n F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417578456")) {
            return (n) iSurgeon.surgeon$dispatch("-1417578456", new Object[]{this});
        }
        AHERootView aHERootViewT = T();
        if (aHERootViewT == null) {
            return null;
        }
        return aHERootViewT.getJSContextWrapper();
    }

    public final void F0(long j10, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730172581")) {
            iSurgeon.surgeon$dispatch("1730172581", new Object[]{this, Boolean.valueOf(z10), Long.valueOf(j10), Boolean.valueOf(z11)});
            return;
        }
        if (z11) {
            V().f5150t = j10;
            V().f5151u = 0L;
        }
        V().f5151u += j10;
        if (z10) {
            i0("totalCostTime", String.valueOf(V().f5151u / 1000000.0f));
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("RenderPipeline", "render performTrackData " + JSON.toJSONString(g()));
            }
            AHEAppMonitor.l(0, m(), "Engine", "Engine_Render", k(), g(), V().f5150t);
        }
    }

    public final Map<String, Pair<String, String>> G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527334508")) {
            return (Map) iSurgeon.surgeon$dispatch("1527334508", new Object[]{this});
        }
        this.f4874r.getClass();
        return null;
    }

    public final Map<String, o4.g> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188586490") ? (Map) iSurgeon.surgeon$dispatch("-1188586490", new Object[]{this}) : this.f4860d;
    }

    public final int I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1295777410") ? ((Integer) iSurgeon.surgeon$dispatch("-1295777410", new Object[]{this})).intValue() : this.f4865i;
    }

    public final Object J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-8966120") ? iSurgeon.surgeon$dispatch("-8966120", new Object[]{this}) : this.f4864h;
    }

    public final View K() {
        AHEWidgetNode referenceNode;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544666441")) {
            return (View) iSurgeon.surgeon$dispatch("-1544666441", new Object[]{this});
        }
        if (this.f4861e != null && (aHEWidgetNode = this.f4857a) != null) {
            return aHEWidgetNode.getNativeView();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1256844837")) {
            referenceNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("-1256844837", new Object[]{this});
        } else {
            AHEWidgetNode aHEWidgetNode2 = this.f4857a;
            if (aHEWidgetNode2 == null) {
                referenceNode = null;
            } else {
                referenceNode = aHEWidgetNode2.isFlatten() ? this.f4857a : this.f4857a.getReferenceNode();
            }
        }
        if (referenceNode == null || referenceNode.getWRView() == null) {
            return null;
        }
        return referenceNode.getWRView().get();
    }

    public final FalcoContainerSpan L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "572465889") ? (FalcoContainerSpan) iSurgeon.surgeon$dispatch("572465889", new Object[]{this}) : this.f4874r.f5148r;
    }

    public final r M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782169752")) {
            return (r) iSurgeon.surgeon$dispatch("-782169752", new Object[]{this});
        }
        WeakReference<r> weakReference = this.f4874r.f5144n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final int N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548965500") ? ((Integer) iSurgeon.surgeon$dispatch("1548965500", new Object[]{this})).intValue() : this.f4868l;
    }

    public final AHELongSparseArray<String> O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "704309800") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("704309800", new Object[]{this}) : this.f4874r.f5138h;
    }

    public final AHELongSparseArray<v4.a> P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612722442") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("-1612722442", new Object[]{this}) : this.f4874r.f5137g;
    }

    public final AHEWidgetNode Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014630759")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1014630759", new Object[]{this});
        }
        if (T() == null) {
            return null;
        }
        return T().getExpandWidgetNode();
    }

    public final int R() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1846483308") ? ((Integer) iSurgeon.surgeon$dispatch("-1846483308", new Object[]{this})).intValue() : this.f4874r.f5133c;
    }

    public final int S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064376320")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2064376320", new Object[]{this})).intValue();
        }
        int i10 = this.f4874r.f5132b;
        return i10 == 0 ? o6.d.e() : i10;
    }

    public final AHERootView T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664111000")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("-1664111000", new Object[]{this});
        }
        WeakReference<AHERootView> weakReference = this.f4874r.f5152v;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final int U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604121459")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-604121459", new Object[]{this})).intValue();
        }
        int i10 = this.f4874r.f5131a;
        return i10 == 0 ? o6.d.f() : i10;
    }

    public final g0 V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1562658248") ? (g0) iSurgeon.surgeon$dispatch("1562658248", new Object[]{this}) : this.f4874r;
    }

    public final a5.g W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1696775399") ? (a5.g) iSurgeon.surgeon$dispatch("-1696775399", new Object[]{this}) : this.f4874r.f5153w;
    }

    public final Object X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-776566909") ? iSurgeon.surgeon$dispatch("-776566909", new Object[]{this}) : this.f4862f;
    }

    public final int Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1562662268") ? ((Integer) iSurgeon.surgeon$dispatch("1562662268", new Object[]{this})).intValue() : this.f4863g;
    }

    public final String Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1248082716")) {
            return (String) iSurgeon.surgeon$dispatch("-1248082716", new Object[]{this});
        }
        AHETemplateItem aHETemplateItem = this.f4875s;
        return aHETemplateItem == null ? "tplNUll" : aHETemplateItem.getIdentifier();
    }

    public final AHERuntimeContext a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797532592")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("-1797532592", new Object[]{this, aHEWidgetNode});
        }
        v();
        AHERuntimeContext aHERuntimeContext = new AHERuntimeContext();
        aHERuntimeContext.f4874r = new g0(v());
        aHERuntimeContext.f4857a = aHEWidgetNode;
        aHERuntimeContext.f4858b = this.f4858b;
        aHERuntimeContext.f4862f = this.f4862f;
        aHERuntimeContext.f4863g = this.f4863g;
        aHERuntimeContext.f4867k = this.f4867k;
        aHERuntimeContext.f4861e = this.f4861e;
        aHERuntimeContext.A0(this.f4868l);
        aHERuntimeContext.r0(this.f4869m);
        aHERuntimeContext.f4872p = this.f4872p;
        aHERuntimeContext.f4870n = this.f4870n;
        aHERuntimeContext.f4859c = this.f4859c;
        aHERuntimeContext.f4875s = this.f4875s;
        return aHERuntimeContext;
    }

    public final r0 a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772274482") ? (r0) iSurgeon.surgeon$dispatch("-1772274482", new Object[]{this}) : this.f4874r.f5147q;
    }

    public final AHERuntimeContext b(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557803050")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1557803050", new Object[]{this, aHEWidgetNode});
        }
        v();
        AHERuntimeContext aHERuntimeContext = new AHERuntimeContext();
        aHERuntimeContext.f4874r = this.f4874r;
        aHERuntimeContext.f4857a = aHEWidgetNode;
        aHERuntimeContext.f4858b = this.f4858b;
        aHERuntimeContext.f4862f = this.f4862f;
        aHERuntimeContext.f4863g = this.f4863g;
        aHERuntimeContext.f4867k = this.f4867k;
        aHERuntimeContext.f4861e = this.f4861e;
        aHERuntimeContext.A0(this.f4868l);
        aHERuntimeContext.r0(this.f4869m);
        aHERuntimeContext.f4872p = this.f4872p;
        aHERuntimeContext.f4870n = this.f4870n;
        aHERuntimeContext.f4859c = this.f4859c;
        aHERuntimeContext.f4875s = this.f4875s;
        aHERuntimeContext.f4864h = this.f4864h;
        aHERuntimeContext.f4865i = this.f4865i;
        return aHERuntimeContext;
    }

    public final AHEWidgetNode b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089882993")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2089882993", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode = this.f4857a;
        if (aHEWidgetNode == null) {
            return null;
        }
        return !aHEWidgetNode.isFlatten() ? this.f4857a : this.f4857a.getReferenceNode();
    }

    public final void c(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594108395")) {
            iSurgeon.surgeon$dispatch("-1594108395", new Object[]{this, str, jSONObject});
        } else {
            if (e() == null) {
                return;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            e().a(jSONObject, str);
        }
    }

    public final AHELongSparseArray<String> c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "158432961") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("158432961", new Object[]{this}) : this.f4874r.f5136f;
    }

    public final j6.b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661917256")) {
            return (j6.b) iSurgeon.surgeon$dispatch("-661917256", new Object[]{this});
        }
        WeakReference<j6.b> weakReference = this.f4874r.f5142l;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final AHELongSparseArray<com.ahe.android.hybridengine.widget.u> d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-375193923") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("-375193923", new Object[]{this}) : this.f4874r.f5135e;
    }

    public final AHECustomEventCenter e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354480202")) {
            return (AHECustomEventCenter) iSurgeon.surgeon$dispatch("354480202", new Object[]{this});
        }
        if (v() == null || v().e() == null || v().e().f4892q == null) {
            return null;
        }
        return v().e().f4892q;
    }

    public final boolean e0() {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102054681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2102054681", new Object[]{this})).booleanValue();
        }
        a aVar = this.f4861e;
        h hVar = aVar != null ? aVar.f4878c : this.f4867k;
        return (hVar == null || (arrayList = hVar.f5156c) == null || arrayList.size() <= 0) ? false : true;
    }

    public final h f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067732932")) {
            return (h) iSurgeon.surgeon$dispatch("-2067732932", new Object[]{this});
        }
        a aVar = this.f4861e;
        return aVar != null ? aVar.f4878c : this.f4867k;
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-213056054") ? ((Boolean) iSurgeon.surgeon$dispatch("-213056054", new Object[]{this})).booleanValue() : this.f4871o;
    }

    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "932445327") ? (Map) iSurgeon.surgeon$dispatch("932445327", new Object[]{this}) : V().f5149s;
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377942111")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1377942111", new Object[]{this})).booleanValue();
        }
        return !(v() == null || v().d() == null || !v().d().x()) || (b0() != null && b0().isOpenNewFastReturnLogic());
    }

    public final boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399791079")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1399791079", new Object[]{this})).booleanValue();
        }
        return this.f4872p == 1;
    }

    public final String i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367921742")) {
            return (String) iSurgeon.surgeon$dispatch("1367921742", new Object[]{this, str});
        }
        if (V() == null || V().f5149s == null) {
            return null;
        }
        return (String) V().f5149s.get(str);
    }

    public final void i0(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080529097")) {
            return;
        }
        if (V().f5149s == null) {
            V().f5149s = new ConcurrentHashMap();
        }
        V().f5149s.put(str, str2);
    }

    public final d0 j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359961026")) {
            return (d0) iSurgeon.surgeon$dispatch("-1359961026", new Object[]{this});
        }
        WeakReference<d0> weakReference = this.f4874r.f5143m;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final JSONObject j0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592854111")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1592854111", new Object[]{this, str});
        }
        if (e() == null) {
            return null;
        }
        return e().c(str);
    }

    public final AHETemplateItem k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-639678480")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-639678480", new Object[]{this});
        }
        a aVar = this.f4861e;
        return aVar != null ? aVar.f4876a : this.f4875s;
    }

    public final void k0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753011694")) {
            iSurgeon.surgeon$dispatch("753011694", new Object[]{this, str});
        } else {
            if (e() == null) {
                return;
            }
            e().d(str, this);
        }
    }

    public final Object l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1740701479") ? iSurgeon.surgeon$dispatch("1740701479", new Object[]{this}) : this.f4874r.f5146p;
    }

    public final AHERuntimeContext l0(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364411803")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1364411803", new Object[]{this, aHEWidgetNode, aHEWidgetNode2});
        }
        AHERuntimeContext aHERuntimeContext = aHEWidgetNode2.getAHERuntimeContext();
        v();
        AHERuntimeContext aHERuntimeContext2 = new AHERuntimeContext();
        aHERuntimeContext2.f4874r = aHERuntimeContext.f4874r;
        aHERuntimeContext2.f4857a = aHEWidgetNode;
        aHERuntimeContext2.f4858b = aHERuntimeContext.f4858b;
        aHERuntimeContext2.f4862f = aHERuntimeContext.f4862f;
        aHERuntimeContext2.f4863g = aHERuntimeContext.f4863g;
        aHERuntimeContext2.f4867k = aHERuntimeContext.f4867k;
        aHERuntimeContext2.A0(aHERuntimeContext.f4868l);
        aHERuntimeContext2.r0(aHERuntimeContext.f4869m);
        aHERuntimeContext2.f4872p = aHERuntimeContext.f4872p;
        aHERuntimeContext2.f4870n = aHERuntimeContext.f4870n;
        aHERuntimeContext2.f4859c = aHERuntimeContext.f4859c;
        aHERuntimeContext2.f4875s = aHERuntimeContext.f4875s;
        return aHERuntimeContext2;
    }

    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293261908") ? (String) iSurgeon.surgeon$dispatch("293261908", new Object[]{this}) : this.f4874r.f5134d;
    }

    public final void m0(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258474090")) {
            iSurgeon.surgeon$dispatch("258474090", new Object[]{this, hVar});
            return;
        }
        a aVar = this.f4861e;
        if (aVar != null) {
            aVar.f4878c = hVar;
        } else {
            this.f4867k = hVar;
        }
    }

    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628980587")) {
            return (String) iSurgeon.surgeon$dispatch("-628980587", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.f4866j) && k() != null && t() != null) {
            this.f4866j = k().name + "_" + k().version + "_" + System.identityHashCode(t()) + "w:" + U() + "h:" + S();
        }
        return this.f4866j;
    }

    public final void n0(WeakReference<d0> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86140911")) {
            iSurgeon.surgeon$dispatch("86140911", new Object[]{this, weakReference});
        } else {
            this.f4874r.f5143m = weakReference;
        }
    }

    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604677883")) {
            return (String) iSurgeon.surgeon$dispatch("-604677883", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.f4866j) && k() != null && t() != null) {
            this.f4866j = k().name + "_" + k().version + "_" + System.identityHashCode(X()) + "w:" + U() + "h:" + S();
        }
        return this.f4866j;
    }

    public final void o0(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018258626")) {
            iSurgeon.surgeon$dispatch("1018258626", new Object[]{this, aHETemplateItem});
        } else {
            this.f4875s = aHETemplateItem;
        }
    }

    public final AHEEngineConfig p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734929370")) {
            return (AHEEngineConfig) iSurgeon.surgeon$dispatch("-734929370", new Object[]{this});
        }
        if (v() == null) {
            return null;
        }
        return v().d();
    }

    public final void p0(i4.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289327438")) {
            iSurgeon.surgeon$dispatch("-1289327438", new Object[]{this, eVar});
            return;
        }
        g0 g0Var = this.f4874r;
        if (g0Var != null) {
            g0Var.f5141k = new WeakReference<>(eVar);
        }
    }

    public final Context q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111713598")) {
            return (Context) iSurgeon.surgeon$dispatch("-2111713598", new Object[]{this});
        }
        WeakReference<Context> weakReference = this.f4874r.f5141k;
        return (weakReference == null || weakReference.get() == null) ? AHEngine.p() : this.f4874r.f5141k.get();
    }

    public final void q0(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810792651")) {
            iSurgeon.surgeon$dispatch("-810792651", new Object[]{this, jSONObject});
        } else if (jSONObject != null) {
            this.f4858b = new WeakReference<>(jSONObject);
        }
    }

    public final void r0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485630440")) {
            iSurgeon.surgeon$dispatch("-1485630440", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4869m = z10;
        }
    }

    public final void s0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897406586")) {
            iSurgeon.surgeon$dispatch("1897406586", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4871o = z10;
        }
    }

    public final JSONObject t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897185991")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1897185991", new Object[]{this});
        }
        a aVar = this.f4861e;
        if (aVar != null) {
            return aVar.f4877b;
        }
        WeakReference<JSONObject> weakReference = this.f4858b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void t0(Map<String, s4.d> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626360147")) {
            iSurgeon.surgeon$dispatch("-626360147", new Object[]{this, map});
        } else {
            this.f4859c = map;
        }
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1651414220") ? ((Boolean) iSurgeon.surgeon$dispatch("-1651414220", new Object[]{this})).booleanValue() : this.f4869m;
    }

    public final void u0(com.ahe.android.hybridengine.eventchain.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356853326")) {
            iSurgeon.surgeon$dispatch("-1356853326", new Object[]{this, fVar});
        } else {
            this.f4873q = fVar;
        }
    }

    public final g v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063226620") ? (g) iSurgeon.surgeon$dispatch("2063226620", new Object[]{this}) : this.f4874r.f5145o;
    }

    public final void v0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367543506")) {
            iSurgeon.surgeon$dispatch("-367543506", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4870n = i10;
        }
    }

    public final Map<String, s4.d> w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1236731647") ? (Map) iSurgeon.surgeon$dispatch("-1236731647", new Object[]{this}) : this.f4859c;
    }

    public final void w0(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386617784")) {
            iSurgeon.surgeon$dispatch("-1386617784", new Object[]{this, map});
        } else {
            this.f4860d = map;
        }
    }

    public final com.ahe.android.hybridengine.eventchain.f x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1789093324") ? (com.ahe.android.hybridengine.eventchain.f) iSurgeon.surgeon$dispatch("-1789093324", new Object[]{this}) : this.f4873q;
    }

    public final void x0(int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590857676")) {
            iSurgeon.surgeon$dispatch("-590857676", new Object[]{this, obj, Integer.valueOf(i10)});
        } else {
            this.f4864h = obj;
            this.f4865i = i10;
        }
    }

    public final void y0(FalcoContainerSpan falcoContainerSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132601059")) {
            iSurgeon.surgeon$dispatch("-132601059", new Object[]{this, falcoContainerSpan});
        } else {
            this.f4874r.f5148r = falcoContainerSpan;
        }
    }

    public final AHELongSparseArray<String> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "840389655") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("840389655", new Object[]{this}) : this.f4874r.f5140j;
    }

    public final void z0(r rVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404384076")) {
            iSurgeon.surgeon$dispatch("-1404384076", new Object[]{this, rVar});
            return;
        }
        g0 g0Var = this.f4874r;
        if (g0Var != null) {
            g0Var.f5144n = new WeakReference<>(rVar);
        }
    }
}
