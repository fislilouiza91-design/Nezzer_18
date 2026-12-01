package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativePageIndicator;
import com.ahe.android.hybridengine.widget.AHEPageIndicator;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEMEPageIndicatorWidgetNode extends AHEPageIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEMEPAGEINDICATOR_AEMEPAGEINDICATOR = -2326443397657842621L;

    @WidgetNode(id = AHEAEMEPageIndicatorWidgetNode.DXAEMEPAGEINDICATOR_AEMEPAGEINDICATOR)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2100199734") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2100199734", new Object[]{this, obj}) : new AHEAEMEPageIndicatorWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1321859999") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1321859999", new Object[]{this, obj}) : new AHEAEMEPageIndicatorWidgetNode();
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174982187")) {
            return (View) iSurgeon.surgeon$dispatch("1174982187", new Object[]{this, context});
        }
        View viewOnCreateView = super.onCreateView(context);
        return viewOnCreateView instanceof AHENativePageIndicator ? new AEAHENativePageIndicator(context) : viewOnCreateView;
    }
}
