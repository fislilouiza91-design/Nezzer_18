package p5;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o5.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f15278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f5.a f15279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f15280c;

    public final AHEWidgetNode a(AHETemplateItem aHETemplateItem, AHERuntimeContext aHERuntimeContext, Context context) {
        g gVarV;
        AHEEngineConfig aHEEngineConfigD;
        ArrayList arrayList;
        AHEWidgetNode aHEWidgetNodeC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346322086")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("346322086", new Object[]{this, aHETemplateItem, aHERuntimeContext, context});
        }
        h hVar = aHETemplateItem.packageInfo;
        String str = hVar.f15033a;
        HashMap map = hVar.f15034b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "655607427")) {
            return (AHEWidgetNode) iSurgeon2.surgeon$dispatch("655607427", new Object[]{this, aHETemplateItem, str, map, aHERuntimeContext, context});
        }
        if (TextUtils.isEmpty(str) || aHERuntimeContext == null || (gVarV = aHERuntimeContext.v()) == null || (aHEEngineConfigD = gVarV.d()) == null) {
            return null;
        }
        byte[] bArrF = b.d().f(str, aHERuntimeContext);
        if (bArrF == null || bArrF.length == 0) {
            if (aHERuntimeContext.f() != null && (arrayList = aHERuntimeContext.f().f5156c) != null) {
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Template", "Template_Read", 60022);
                if (bArrF == null) {
                    aVar.f5163e = "AHEPackageManager load  bytes == null";
                } else {
                    aVar.f5163e = "AHEPackageManager load  bytes.len == 0";
                }
                arrayList.add(aVar);
            }
            m5.g.h().q(aHETemplateItem, aHERuntimeContext.m());
            return null;
        }
        if (!m4.a.q(aHERuntimeContext.m(), aHEEngineConfigD.j(), aHETemplateItem) || aHERuntimeContext.f0()) {
            aHEWidgetNodeC = this.f15278a.c(bArrF, aHERuntimeContext, context);
        } else {
            if (this.f15279b == null) {
                this.f15279b = new f5.a();
            }
            aHEWidgetNodeC = this.f15279b.c(bArrF, aHERuntimeContext, context);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                HashMap map2 = this.f15280c;
                if (map2.containsKey(entry.getKey())) {
                    d dVar = (d) map2.get(entry.getKey());
                    b.d();
                    dVar.load();
                }
            }
        }
        return aHEWidgetNodeC;
    }
}
