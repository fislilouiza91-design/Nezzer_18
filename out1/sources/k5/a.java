package k5;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract void a(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2);

    public final void b(WeakReference<View> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565603076")) {
            iSurgeon.surgeon$dispatch("-1565603076", new Object[]{this, weakReference});
        } else {
            if (weakReference == null) {
                return;
            }
            View view = weakReference.get();
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            }
        }
    }

    public final void c(WeakReference<View> weakReference) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680747372")) {
            iSurgeon.surgeon$dispatch("1680747372", new Object[]{this, weakReference});
        } else {
            if (weakReference == null || (view = weakReference.get()) == null || view.getParent() == null) {
                return;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }
}
