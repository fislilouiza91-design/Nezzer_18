package m5;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f14672b;

    public final AHETemplateItem a(String str, long j10, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1726659519") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("1726659519", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem}) : g.h().j(str, j10, aHETemplateItem);
    }

    public final AHETemplateItem b(String str, long j10, AHETemplateItem aHETemplateItem) {
        AHETemplateItem aHETemplateItemC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373710946")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-373710946", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
        }
        if (DebugUtil.isDebuggable() && (aHETemplateItemC = a.b().c(aHETemplateItem.name)) != null) {
            return aHETemplateItemC;
        }
        if (this.f14671a == 1) {
            return g.h().k(str, j10, aHETemplateItem);
        }
        Integer num = (Integer) this.f14672b.get(aHETemplateItem.name);
        return (num != null ? num.intValue() : 0) >= this.f14671a ? g.h().k(str, j10, aHETemplateItem) : g.h().g(str, j10, aHETemplateItem);
    }

    public final void c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097533616")) {
            iSurgeon.surgeon$dispatch("-1097533616", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f14671a = i10;
        }
    }

    public final void d(String str, long j10, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077482753")) {
            iSurgeon.surgeon$dispatch("2077482753", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
            return;
        }
        HashMap map = this.f14672b;
        Integer num = (Integer) map.get(aHETemplateItem.name);
        int iIntValue = num != null ? num.intValue() : 0;
        int iC = g.h().c(str, j10, aHETemplateItem);
        if (iC == 1) {
            map.put(aHETemplateItem.name, Integer.valueOf(iIntValue + 1));
        } else {
            if (iC != 2) {
                return;
            }
            map.put(aHETemplateItem.name, Integer.valueOf(this.f14671a));
        }
    }
}
