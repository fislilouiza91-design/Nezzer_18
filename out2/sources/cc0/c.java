package cc0;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHELoopViewLayoutWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends e5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = true;
    public int b = 0;
    public long c = 0;
    public long d = 0;

    public final void a(int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131237688")) {
            iSurgeon.surgeon$dispatch("2131237688", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_AUTOLOOP) {
            this.a = i != 0;
        } else if (j == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LAYERORDER) {
            this.b = i;
        } else {
            super.a(i, j);
        }
    }

    public final void d(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232034096")) {
            iSurgeon.surgeon$dispatch("-1232034096", new Object[]{this, Long.valueOf(j), jSONArray});
            return;
        }
        if (4399723831998020670L == j && jSONArray != null && jSONArray.size() == 2) {
            jSONArray.add(jSONArray.get(0));
            jSONArray.add(jSONArray.get(1));
        }
        super.d(j, jSONArray);
    }

    public final void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275431303")) {
            iSurgeon.surgeon$dispatch("-275431303", new Object[]{this, aVar});
            return;
        }
        super.e(aVar);
        c cVar = (c) aVar;
        this.c = cVar.c;
        this.b = cVar.b;
        this.d = cVar.d;
        this.a = cVar.a;
    }

    public final void g(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625502598")) {
            iSurgeon.surgeon$dispatch("-625502598", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (j == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LOOPBEGINTIME) {
            this.c = j2;
            if (j2 < 0) {
                this.c = 0L;
                return;
            }
            return;
        }
        if (j != AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LOOPINTERVAL) {
            super.g(j, j2);
            return;
        }
        this.d = j2;
        if (j2 < 0) {
            this.d = 0L;
        }
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1467276186") ? ((Integer) iSurgeon.surgeon$dispatch("-1467276186", new Object[]{this})).intValue() : this.b;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773874980") ? ((Long) iSurgeon.surgeon$dispatch("-1773874980", new Object[]{this})).longValue() : this.c;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376192795") ? ((Long) iSurgeon.surgeon$dispatch("376192795", new Object[]{this})).longValue() : this.d;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-487315093") ? ((Boolean) iSurgeon.surgeon$dispatch("-487315093", new Object[]{this})).booleanValue() : this.a;
    }
}
