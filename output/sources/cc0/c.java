package cc0;

import com.ahe.android.hybridengine.expression.parser.AHEListDataDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHELoopViewLayoutWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends e5.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6628a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6629b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6630c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6631d = 0;

    @Override // e5.b, h5.a
    public final void a(int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131237688")) {
            iSurgeon.surgeon$dispatch("2131237688", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
            return;
        }
        if (j12 == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_AUTOLOOP) {
            this.f6628a = i12 != 0;
        } else if (j12 == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LAYERORDER) {
            this.f6629b = i12;
        } else {
            super.a(i12, j12);
        }
    }

    @Override // e5.b, h5.a
    public final void d(long j12, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232034096")) {
            iSurgeon.surgeon$dispatch("-1232034096", new Object[]{this, Long.valueOf(j12), jSONArray});
            return;
        }
        if (AHEListDataDataParser.AHE_PARSER_LISTDATA == j12 && jSONArray != null && jSONArray.size() == 2) {
            jSONArray.add(jSONArray.get(0));
            jSONArray.add(jSONArray.get(1));
        }
        super.d(j12, jSONArray);
    }

    @Override // e5.b, h5.a
    public final void e(h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275431303")) {
            iSurgeon.surgeon$dispatch("-275431303", new Object[]{this, aVar});
            return;
        }
        super.e(aVar);
        c cVar = (c) aVar;
        this.f6630c = cVar.f6630c;
        this.f6629b = cVar.f6629b;
        this.f6631d = cVar.f6631d;
        this.f6628a = cVar.f6628a;
    }

    @Override // e5.b, h5.a
    public final void g(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625502598")) {
            iSurgeon.surgeon$dispatch("-625502598", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)});
            return;
        }
        if (j12 == AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LOOPBEGINTIME) {
            this.f6630c = j13;
            if (j13 < 0) {
                this.f6630c = 0L;
                return;
            }
            return;
        }
        if (j12 != AHELoopViewLayoutWidgetNode.AHEAELOOPVIEWLAYOUTV2_LOOPINTERVAL) {
            super.g(j12, j13);
            return;
        }
        this.f6631d = j13;
        if (j13 < 0) {
            this.f6631d = 0L;
        }
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1467276186") ? ((Integer) iSurgeon.surgeon$dispatch("-1467276186", new Object[]{this})).intValue() : this.f6629b;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773874980") ? ((Long) iSurgeon.surgeon$dispatch("-1773874980", new Object[]{this})).longValue() : this.f6630c;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376192795") ? ((Long) iSurgeon.surgeon$dispatch("376192795", new Object[]{this})).longValue() : this.f6631d;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-487315093") ? ((Boolean) iSurgeon.surgeon$dispatch("-487315093", new Object[]{this})).booleanValue() : this.f6628a;
    }
}
