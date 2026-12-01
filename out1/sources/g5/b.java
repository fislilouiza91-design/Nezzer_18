package g5;

import android.view.View;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // g5.c, com.ahe.android.hybridengine.widget.a0
    public final void a(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686741768")) {
            iSurgeon.surgeon$dispatch("-686741768", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        View nativeView = aHEWidgetNode.getNativeView();
        if (!(aHEWidgetNode instanceof AHELayout)) {
            aHEWidgetNode.measureWithOptimize(i10, i11);
            aHEWidgetNode.getNativeView().measure(View.MeasureSpec.makeMeasureSpec(aHEWidgetNode.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(aHEWidgetNode.getMeasuredHeight(), 1073741824));
        } else if (nativeView != null) {
            nativeView.measure(i10, i11);
        } else {
            aHEWidgetNode.measureWithOptimize(i10, i11);
        }
    }

    @Override // g5.c, com.ahe.android.hybridengine.widget.a0
    public final void b(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841926638")) {
            iSurgeon.surgeon$dispatch("-1841926638", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        View nativeView = aHEWidgetNode.getNativeView();
        if (nativeView != null) {
            nativeView.layout(i10, i11, i12, i13);
        } else {
            aHEWidgetNode.layoutWithOptimize(i10, i11, i12, i13);
        }
    }
}
