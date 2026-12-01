package com.ahe.android.hybridengine.animation;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f4921d;

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.animation.a$a, reason: collision with other inner class name */
    public class C0051a implements q0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHEWidgetNode f4922a;

        public C0051a(AHEWidgetNode aHEWidgetNode) {
            this.f4922a = aHEWidgetNode;
        }

        @Override // com.ahe.android.hybridengine.animation.q0
        public final void a(AHEAnimationStatus aHEAnimationStatus, r0 r0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1834222944")) {
                iSurgeon.surgeon$dispatch("1834222944", new Object[]{this, aHEAnimationStatus, r0Var});
            } else {
                if (aHEAnimationStatus != AHEAnimationStatus.SCROLL_END || r0Var == null) {
                    return;
                }
                a aVar = a.this;
                AHEWidgetNode aHEWidgetNode = this.f4922a;
                r0Var.c(aHEWidgetNode, aVar.e(aHEWidgetNode), true);
            }
        }
    }

    public class b implements q0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHEWidgetNode f4924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHERootView f4925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f4926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ y0 f4927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f4928e;

        public b(AHEWidgetNode aHEWidgetNode, AHERootView aHERootView, String str, y0 y0Var, AHERuntimeContext aHERuntimeContext) {
            this.f4924a = aHEWidgetNode;
            this.f4925b = aHERootView;
            this.f4926c = str;
            this.f4927d = y0Var;
            this.f4928e = aHERuntimeContext;
        }

        @Override // com.ahe.android.hybridengine.animation.q0
        public final void a(AHEAnimationStatus aHEAnimationStatus, r0 r0Var) {
            String str = this.f4926c;
            a aVar = a.this;
            AHEWidgetNode aHEWidgetNode = this.f4924a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-530513503")) {
                iSurgeon.surgeon$dispatch("-530513503", new Object[]{this, aHEAnimationStatus, r0Var});
                return;
            }
            try {
                if (aHEAnimationStatus == AHEAnimationStatus.END) {
                    r0Var.b();
                    r0Var.c(aHEWidgetNode, aVar.e(aHEWidgetNode), true);
                    aVar.m(this.f4925b, aHEWidgetNode, str);
                    this.f4927d.a(str);
                }
            } catch (Exception e10) {
                AHERuntimeContext aHERuntimeContext = this.f4928e;
                AHEAppMonitor.k(aHERuntimeContext.m(), aHERuntimeContext.k(), "AHE_W3C_Animation", "AHE_Animation_W3C_Crash", 121006, n4.a.a(e10));
            }
        }
    }

    public final void d(AHEWidgetNode aHEWidgetNode, AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2071364309")) {
            iSurgeon.surgeon$dispatch("2071364309", new Object[]{this, aHEWidgetNode, aHERootView});
            return;
        }
        Map<String, r0> aHEAnimationExecutingMap = aHEWidgetNode.getAHEAnimationExecutingMap();
        if (aHEAnimationExecutingMap != null) {
            for (r0 r0Var : aHEAnimationExecutingMap.values()) {
                q(aHERootView, aHEWidgetNode, r0Var, false);
                n(aHEWidgetNode, r0Var.a());
            }
            aHEAnimationExecutingMap.clear();
        }
        aHERootView.removeAHEAnimationWidget(aHEWidgetNode);
    }

    public final AHEWidgetNode e(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549338289")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-549338289", new Object[]{this, aHEWidgetNode});
        }
        return aHEWidgetNode.isFlatten() ? aHEWidgetNode : aHEWidgetNode.getReferenceNode();
    }

    public final void f(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390960550")) {
            iSurgeon.surgeon$dispatch("390960550", new Object[]{this, jSONObject});
            return;
        }
        c cVar = this.f4921d;
        if (cVar != null) {
            cVar.b(jSONObject);
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537832500")) {
            iSurgeon.surgeon$dispatch("537832500", new Object[]{this});
            return;
        }
        c cVar = this.f4921d;
        if (cVar != null) {
            cVar.c();
        }
    }

    public final void h(AHERootView aHERootView, @NonNull JSONObject jSONObject, y0 y0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632887957")) {
            iSurgeon.surgeon$dispatch("1632887957", new Object[]{this, aHERootView, jSONObject, y0Var});
            return;
        }
        try {
            i(aHERootView, jSONObject, y0Var);
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(b());
            hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "AHE_Animation_W3C_Crash", 121010, n4.a.a(th2)));
            AHEAppMonitor.h(hVar);
        }
    }

    public final void i(AHERootView aHERootView, @NonNull JSONObject jSONObject, y0 y0Var) {
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId;
        AHERuntimeContext aHERuntimeContext;
        AHEAnimationSpec aHEAnimationSpec;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735909353")) {
            iSurgeon.surgeon$dispatch("-1735909353", new Object[]{this, aHERootView, jSONObject, y0Var});
            return;
        }
        String string = jSONObject.getString(WVPluginManager.KEY_NAME);
        String string2 = jSONObject.getString("nodeId");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || aHERootView.getExpandWidgetNode() == null || (aHEWidgetNodeQueryWidgetNodeByUserId = aHERootView.getExpandWidgetNode().queryWidgetNodeByUserId(string2)) == null || (aHERuntimeContext = aHEWidgetNodeQueryWidgetNodeByUserId.getAHERuntimeContext()) == null || aHERuntimeContext.K() == null) {
            return;
        }
        View viewK = aHERuntimeContext.K();
        Map<String, r0> aHEAnimationExecutingMap = aHEWidgetNodeQueryWidgetNodeByUserId.getAHEAnimationExecutingMap();
        if (aHEAnimationExecutingMap == null) {
            aHEWidgetNodeQueryWidgetNodeByUserId.setAHEAnimationExecutingMap(new HashMap());
        } else if (aHEAnimationExecutingMap.get(string) != null) {
            return;
        }
        Map<String, AHEAnimationSpec> aHEAnimationParsedSpec = aHEWidgetNodeQueryWidgetNodeByUserId.getAHEAnimationParsedSpec();
        if (aHEAnimationParsedSpec == null) {
            aHEAnimationParsedSpec = new HashMap<>();
            aHEWidgetNodeQueryWidgetNodeByUserId.setAHEParsedAnimationSpec(aHEAnimationParsedSpec);
        }
        if (aHEAnimationParsedSpec.containsKey(string)) {
            aHEAnimationSpec = aHEAnimationParsedSpec.get(string);
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("keyframes");
            aHEAnimationSpec = jSONObject.getJSONObject("options") != null ? new AHEAnimationSpec(string2, string, jSONObject2, x0.f5031a.a(jSONObject.getJSONObject("options"))) : new AHEAnimationSpec(string2, string, jSONObject2, new AnimOption());
            aHEAnimationParsedSpec.put(string, aHEAnimationSpec);
        }
        e eVar = new e(viewK, aHEAnimationSpec, new b(aHEWidgetNodeQueryWidgetNodeByUserId, aHERootView, string, y0Var, aHERuntimeContext));
        eVar.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1944889287")) {
            iSurgeon2.surgeon$dispatch("1944889287", new Object[]{this, aHERootView, aHEWidgetNodeQueryWidgetNodeByUserId, string, eVar});
        } else {
            aHERootView.addAHEAnimationWidget(aHEWidgetNodeQueryWidgetNodeByUserId);
            aHEWidgetNodeQueryWidgetNodeByUserId.putAHEExecutingAnimation(string, eVar);
        }
    }

    public final void j(AHERootView aHERootView, @NonNull JSONObject jSONObject, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813290433")) {
            iSurgeon.surgeon$dispatch("813290433", new Object[]{this, aHERootView, str, jSONObject});
            return;
        }
        try {
            k(aHERootView, jSONObject, str);
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(b());
            hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "AHE_Animation_W3C_Crash", 121011, n4.a.a(th2)));
            AHEAppMonitor.h(hVar);
        }
    }

    public final void k(AHERootView aHERootView, @NonNull JSONObject jSONObject, @NonNull String str) {
        JSONArray jSONArray;
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId;
        AHERuntimeContext aHERuntimeContext;
        AHEAnimationSpec aHEAnimationSpec;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33243041")) {
            iSurgeon.surgeon$dispatch("-33243041", new Object[]{this, aHERootView, str, jSONObject});
            return;
        }
        String string = jSONObject.getString(WVPluginManager.KEY_NAME);
        String string2 = jSONObject.getString("nodeId");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || (jSONArray = jSONObject.getJSONArray("animations")) == null || aHERootView.getExpandWidgetNode() == null || (aHEWidgetNodeQueryWidgetNodeByUserId = aHERootView.getExpandWidgetNode().queryWidgetNodeByUserId(string2)) == null || (aHERuntimeContext = aHEWidgetNodeQueryWidgetNodeByUserId.getAHERuntimeContext()) == null || aHERuntimeContext.K() == null) {
            return;
        }
        Map<String, r0> aHEAnimationExecutingMap = aHEWidgetNodeQueryWidgetNodeByUserId.getAHEAnimationExecutingMap();
        if (aHEAnimationExecutingMap == null) {
            aHEWidgetNodeQueryWidgetNodeByUserId.setAHEAnimationExecutingMap(new HashMap());
        } else if (aHEAnimationExecutingMap.get(string) != null) {
            return;
        }
        Map<String, AHEAnimationSpec> aHEAnimationParsedSpec = aHEWidgetNodeQueryWidgetNodeByUserId.getAHEAnimationParsedSpec();
        if (aHEAnimationParsedSpec == null) {
            aHEAnimationParsedSpec = new HashMap<>();
            aHEWidgetNodeQueryWidgetNodeByUserId.setAHEParsedAnimationSpec(aHEAnimationParsedSpec);
        }
        Map<String, AHEAnimationSpec> map = aHEAnimationParsedSpec;
        if (map.containsKey(string)) {
            aHEAnimationSpec = map.get(string);
        } else {
            aHEAnimationSpec = jSONObject.get("options") != null ? new AHEAnimationSpec(string2, string, str, jSONArray, x0.f5031a.a(jSONObject.get("options"))) : new AHEAnimationSpec(string2, string, str, jSONArray, new AnimOption());
            map.put(string, aHEAnimationSpec);
        }
        e0 e0Var = new e0();
        e0Var.f4958a = aHEAnimationSpec;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1944889287")) {
            iSurgeon2.surgeon$dispatch("1944889287", new Object[]{this, aHERootView, aHEWidgetNodeQueryWidgetNodeByUserId, string, e0Var});
        } else {
            aHERootView.addAHEAnimationWidget(aHEWidgetNodeQueryWidgetNodeByUserId);
            aHEWidgetNodeQueryWidgetNodeByUserId.putAHEExecutingAnimation(string, e0Var);
        }
        c cVar = this.f4921d;
        if (cVar != null) {
            cVar.a(aHERootView, str, aHEWidgetNodeQueryWidgetNodeByUserId, e0Var, new C0051a(aHEWidgetNodeQueryWidgetNodeByUserId));
        }
    }

    public final void l(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664259651")) {
            iSurgeon.surgeon$dispatch("1664259651", new Object[]{this, recyclerView, "out_scroll"});
            return;
        }
        c cVar = this.f4921d;
        if (cVar != null) {
            cVar.d(recyclerView);
        }
    }

    public final void m(AHERootView aHERootView, AHEWidgetNode aHEWidgetNode, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897380205")) {
            iSurgeon.surgeon$dispatch("-897380205", new Object[]{this, aHERootView, aHEWidgetNode, str});
            return;
        }
        aHERootView.removeAHEAnimationWidget(aHEWidgetNode);
        aHEWidgetNode.removeExecutingAHEAnimation(str);
        n(aHEWidgetNode, str);
    }

    public final void n(AHEWidgetNode aHEWidgetNode, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065341468")) {
            iSurgeon.surgeon$dispatch("-2065341468", new Object[]{this, aHEWidgetNode, str});
            return;
        }
        c cVar = this.f4921d;
        if (cVar != null) {
            cVar.e(aHEWidgetNode, str);
        }
    }

    public final void o(AHERootView aHERootView) {
        List<AHEWidgetNode> aheAnimationWidgets;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799461252")) {
            iSurgeon.surgeon$dispatch("-1799461252", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView == null || (aheAnimationWidgets = aHERootView.getAheAnimationWidgets()) == null || aheAnimationWidgets.isEmpty()) {
            return;
        }
        for (AHEWidgetNode aHEWidgetNode : aheAnimationWidgets) {
            Map<String, r0> aHEAnimationExecutingMap = aHEWidgetNode.getAHEAnimationExecutingMap();
            if (aHEAnimationExecutingMap != null && aHEAnimationExecutingMap.size() > 0) {
                for (r0 r0Var : aHEAnimationExecutingMap.values()) {
                    q(aHERootView, aHEWidgetNode, r0Var, false);
                    n(aHEWidgetNode, r0Var.a());
                }
                aHEAnimationExecutingMap.clear();
            }
        }
        aHERootView.clearAHEAnimationWidget();
    }

    public final void p(AHERootView aHERootView, String str, String str2) {
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545776131")) {
            iSurgeon.surgeon$dispatch("-1545776131", new Object[]{this, aHERootView, str, str2});
            return;
        }
        try {
            if (aHERootView.getExpandWidgetNode() != null && (aHEWidgetNodeQueryWidgetNodeByUserId = aHERootView.getExpandWidgetNode().queryWidgetNodeByUserId(str)) != null) {
                if (TextUtils.isEmpty(str2)) {
                    d(aHEWidgetNodeQueryWidgetNodeByUserId, aHERootView);
                    return;
                }
                Map<String, r0> aHEAnimationExecutingMap = aHEWidgetNodeQueryWidgetNodeByUserId.getAHEAnimationExecutingMap();
                if (aHEAnimationExecutingMap == null || !aHEAnimationExecutingMap.containsKey(str2)) {
                    return;
                }
                q(aHERootView, aHEWidgetNodeQueryWidgetNodeByUserId, aHEAnimationExecutingMap.get(str2), true);
            }
        } catch (Exception e10) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(b());
            hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "AHE_Animation_W3C_Crash", 121009, n4.a.a(e10)));
            AHEAppMonitor.h(hVar);
        }
    }

    public final void q(AHERootView aHERootView, AHEWidgetNode aHEWidgetNode, r0 r0Var, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508467746")) {
            iSurgeon.surgeon$dispatch("-1508467746", new Object[]{this, aHERootView, aHEWidgetNode, r0Var, Boolean.valueOf(z10)});
            return;
        }
        try {
            r0Var.b();
            r0Var.c(aHEWidgetNode, e(aHEWidgetNode), false);
            if (!z10 || r0Var.a() == null) {
                return;
            }
            m(aHERootView, aHEWidgetNode, r0Var.a());
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(b());
            hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "AHE_Animation_W3C_Reset_Crash", 121008, n4.a.a(th2)));
            AHEAppMonitor.h(hVar);
        }
    }
}
