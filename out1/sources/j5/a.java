package j5;

import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHESuspenseWidgetNode f14197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<AHEWidgetNode> f14198b;

    public a(AHESuspenseWidgetNode aHESuspenseWidgetNode, List list) {
        this.f14197a = aHESuspenseWidgetNode;
        this.f14198b = list;
    }

    public final List<AHEWidgetNode> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "250167121") ? (List) iSurgeon.surgeon$dispatch("250167121", new Object[]{this}) : this.f14198b;
    }

    public final AHEWidgetNode b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1682797112") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1682797112", new Object[]{this}) : this.f14197a;
    }
}
