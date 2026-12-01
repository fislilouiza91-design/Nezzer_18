package com.ahe.android.hybridengine.monitor;

import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends s5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f5262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f5263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f5265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5266g;

    public a(String str, AHETemplateItem aHETemplateItem, Map map, String str2, String str3, double d10, boolean z10) {
        this.f5260a = str;
        this.f5261b = aHETemplateItem;
        this.f5262c = map;
        this.f5263d = str2;
        this.f5264e = str3;
        this.f5265f = d10;
        this.f5266g = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559573801")) {
            iSurgeon.surgeon$dispatch("-559573801", new Object[]{this});
            return;
        }
        String str2 = this.f5260a;
        AHETemplateItem aHETemplateItem = this.f5261b;
        if (aHETemplateItem == null) {
            str = CodeInputView.EMPTY_TEXT;
        } else {
            str = aHETemplateItem.name + "_:" + aHETemplateItem.version;
        }
        boolean zEquals = "Detail_RenderWidget_CreateView_Once".equals(str2);
        String str3 = this.f5263d;
        Map map = this.f5262c;
        double d10 = this.f5265f;
        String str4 = this.f5264e;
        if (!zEquals && !"Detail_RenderWidget_RenderView_Once".equals(str2)) {
            StringBuilder sbC = ag0.i.c("[", str4, "]：", str3, "性能埋点: ");
            sbC.append(str2);
            sbC.append(": ");
            sbC.append(d10 / 1000000.0d);
            sbC.append("ms templateinfo: ");
            sbC.append(str);
            b5.a.o(str3, sbC.toString());
        } else if (map != null && map.containsKey("ViewSimpleName")) {
            StringBuilder sbC2 = ag0.i.c("[", str4, "]：", str3, "性能埋点: ");
            sbC2.append(str2);
            sbC2.append(": [");
            sbC2.append((String) map.get("ViewSimpleName"));
            sbC2.append("]:");
            sbC2.append(d10 / 1000000.0d);
            sbC2.append("ms templateinfo: ");
            sbC2.append(str);
            b5.a.o(str3, sbC2.toString());
        }
        if (AHEAppMonitor.f5258a == null) {
            return;
        }
        if (!this.f5266g ? !(!AHEAppMonitor.d() || AHEngine.y()) : !AHEngine.y()) {
            JSONObject jSONObjectA = AHEAppMonitor.a(str4, str3, str2, aHETemplateItem, map);
            AHEAppMonitor.f5258a.a(jSONObjectA.toString());
            if (d10 > 0.0d) {
                AHEAppMonitor.f5258a.b(jSONObjectA.toString(), d10 / 1000000.0d);
            }
        }
        b5.b.d(AHEAppMonitor.b(str4, str2, aHETemplateItem, map));
    }
}
