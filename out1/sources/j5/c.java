package j5;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHERootView f14205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k0 f14206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f14207c;

    public final void a(AHESuspenseWidgetNode aHESuspenseWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299033520")) {
            iSurgeon.surgeon$dispatch("-1299033520", new Object[]{this, aHESuspenseWidgetNode});
            return;
        }
        o oVar = new o(5288671110273408574L);
        oVar.f(0);
        aHESuspenseWidgetNode.sendBroadcastEvent(oVar);
    }

    @Override // j5.d
    public final void run() {
        String str;
        AHERuntimeContext aHERuntimeContextA;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099688092")) {
            iSurgeon.surgeon$dispatch("1099688092", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2105563084")) {
            iSurgeon2.surgeon$dispatch("-2105563084", new Object[]{this});
            return;
        }
        AHERootView aHERootView = this.f14205a;
        r rVar = this.f14207c;
        if (rVar != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1173364017")) {
                iSurgeon3.surgeon$dispatch("1173364017", new Object[]{this});
                return;
            }
            if (aHERootView.getLazyComponents() == null) {
                return;
            }
            AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
            try {
                Iterator<Map.Entry<Integer, a>> it = aHERootView.getLazyComponents().entrySet().iterator();
                String strM = null;
                while (it.hasNext()) {
                    try {
                        a value = it.next().getValue();
                        AHESuspenseWidgetNode aHESuspenseWidgetNode = (AHESuspenseWidgetNode) value.b();
                        if (aHESuspenseWidgetNode.getReferenceNode() != null) {
                            if (strM == null) {
                                strM = aHESuspenseWidgetNode.getAHERuntimeContext().m();
                            }
                            View nativeView = aHESuspenseWidgetNode.getNativeView();
                            if (nativeView != null) {
                                aHESuspenseWidgetNode.updateLazyComponentState(1);
                                List<AHEWidgetNode> listA = value.a();
                                AHEWidgetNode aHEWidgetNode = !listA.isEmpty() ? listA.get(0) : null;
                                if (aHEWidgetNode != null) {
                                    rVar.o(aHESuspenseWidgetNode, aHEWidgetNode, (ViewGroup) nativeView);
                                    aHESuspenseWidgetNode.updateLazyComponentState(2);
                                    a(aHESuspenseWidgetNode);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = strM;
                        AHEAppMonitor.k(str2, aHETemplateItem, "Engine", "Engine_Render", 90007, n4.a.a(th));
                        return;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = null;
            }
        } else {
            if (this.f14206b == null) {
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1898767675")) {
                iSurgeon4.surgeon$dispatch("1898767675", new Object[]{this});
                return;
            }
            if (aHERootView.getLazyComponents() == null) {
                return;
            }
            AHETemplateItem aHETemplateItem2 = aHERootView.getAHETemplateItem();
            try {
                Iterator<Map.Entry<Integer, a>> it2 = aHERootView.getLazyComponents().entrySet().iterator();
                String strM2 = null;
                while (it2.hasNext()) {
                    try {
                        a value2 = it2.next().getValue();
                        AHESuspenseWidgetNode aHESuspenseWidgetNode2 = (AHESuspenseWidgetNode) value2.b();
                        if (aHESuspenseWidgetNode2.getReferenceNode() != null) {
                            AHEWidgetNode referenceNode = aHESuspenseWidgetNode2.getReferenceNode();
                            if (strM2 == null) {
                                strM2 = aHESuspenseWidgetNode2.getAHERuntimeContext().m();
                            }
                            View nativeView2 = referenceNode.getNativeView();
                            if (nativeView2 != null) {
                                aHESuspenseWidgetNode2.updateLazyComponentState(1);
                                List<AHEWidgetNode> listA2 = value2.a();
                                AHEWidgetNode aHEWidgetNode2 = !listA2.isEmpty() ? listA2.get(0) : null;
                                if (aHEWidgetNode2 != null) {
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon5, "1652226398")) {
                                        aHERuntimeContextA = (AHERuntimeContext) iSurgeon5.surgeon$dispatch("1652226398", new Object[]{this, aHEWidgetNode2});
                                    } else {
                                        aHERuntimeContextA = aHEWidgetNode2.getAHERuntimeContext().a(aHEWidgetNode2);
                                        h hVar = new h(aHERuntimeContextA.m());
                                        hVar.f5155b = aHERuntimeContextA.k();
                                        aHERuntimeContextA.m0(hVar);
                                    }
                                    this.f14206b.g(aHEWidgetNode2, aHESuspenseWidgetNode2, nativeView2, aHERuntimeContextA, aHESuspenseWidgetNode2.getOldWidthMeasureSpec(), aHESuspenseWidgetNode2.getOldHeightMeasureSpec(), 0);
                                    aHESuspenseWidgetNode2.updateLazyComponentState(2);
                                    a(aHESuspenseWidgetNode2);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str = strM2;
                        AHEAppMonitor.k(str, aHETemplateItem2, "Engine", "Engine_Render", 90007, n4.a.a(th));
                        return;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str = null;
            }
        }
    }
}
