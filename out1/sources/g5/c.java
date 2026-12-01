package g5;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c implements a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.widget.a0
    public void a(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280159287")) {
            iSurgeon.surgeon$dispatch("-1280159287", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            aHEWidgetNode.measureWithOptimize(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.a0
    public void b(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236966753")) {
            iSurgeon.surgeon$dispatch("1236966753", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            aHEWidgetNode.layoutWithOptimize(i10, i11, i12, i13);
        }
    }

    public final void c(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782771253")) {
            iSurgeon.surgeon$dispatch("782771253", new Object[]{this, aHEWidgetNode});
        } else {
            aHEWidgetNode.beforeBindChildDataWithOptimize();
        }
    }

    public final void d(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155092159")) {
            iSurgeon.surgeon$dispatch("-1155092159", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
        } else {
            aHEWidgetNode.beginParserWithOptimize(z10);
        }
    }

    public final void e(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524941775")) {
            iSurgeon.surgeon$dispatch("1524941775", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
        } else {
            aHEWidgetNode.endParserWithOptimize(z10);
        }
    }
}
