package com.ahe.android.hybridengine.progressive;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.view.i;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import j5.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.b;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHESuspenseWidgetNode extends AHELayout implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_SUSPENSE_LAYOUT = -2948533478862085794L;
    public static final int LAZY_COMPONENT_STATE_FINISH = 2;
    public static final int LAZY_COMPONENT_STATE_INIT = 0;
    public static final int LAZY_COMPONENT_STATE_LOADING = 1;
    private ArrayList<AHEWidgetNode> childWidget;
    private int lazyComponentState = 0;
    private List<AHEWidgetNode> path;

    @WidgetNode(id = AHESuspenseWidgetNode.AHE_SUSPENSE_LAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-814467080") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-814467080", new Object[]{this, obj}) : new AHESuspenseWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1270115231") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1270115231", new Object[]{this, obj}) : new AHESuspenseWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.v
    public void cloneChildNode(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942184568")) {
            iSurgeon.surgeon$dispatch("-1942184568", new Object[]{this, aHERuntimeContext});
            return;
        }
        super.cloneChildNode(aHERuntimeContext);
        if (getChildren() == null) {
            return;
        }
        this.childWidget = new ArrayList<>(getChildren());
        AHERootView aHERootViewT = getAHERuntimeContext().T();
        if (this.childWidget != null) {
            aHERootViewT.addLazyComponent(Integer.valueOf(getAutoId()), new a(this, this.childWidget));
        }
    }

    public boolean dispatchEvent(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530613322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("530613322", new Object[]{this, cVar})).booleanValue();
        }
        ArrayList<AHEWidgetNode> arrayList = this.childWidget;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        this.childWidget.get(0).sendBroadcastEvent(cVar);
        return true;
    }

    public int getLazyComponentState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "125107074") ? ((Integer) iSurgeon.surgeon$dispatch("125107074", new Object[]{this})).intValue() : this.lazyComponentState;
    }

    @Override // n5.b
    public List<AHEWidgetNode> getPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1298520043") ? (List) iSurgeon.surgeon$dispatch("-1298520043", new Object[]{this}) : this.path;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381138949")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-381138949", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947718402")) {
            iSurgeon.surgeon$dispatch("1947718402", new Object[]{this});
            return;
        }
        super.onBeforeBindChildData();
        ArrayList<AHEWidgetNode> arrayList = new ArrayList<>();
        if (getChildren() == null) {
            return;
        }
        Iterator<AHEWidgetNode> it = getChildren().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.childWidget = arrayList;
        AHERootView aHERootViewT = getAHERuntimeContext().T();
        if (this.childWidget != null) {
            aHERootViewT.addLazyComponent(Integer.valueOf(getAutoId()), new a(this, this.childWidget));
        }
        removeAllChild();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814286253")) {
            iSurgeon.surgeon$dispatch("1814286253", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHESuspenseWidgetNode) {
            AHESuspenseWidgetNode aHESuspenseWidgetNode = (AHESuspenseWidgetNode) aHEWidgetNode;
            this.childWidget = aHESuspenseWidgetNode.childWidget;
            this.lazyComponentState = aHESuspenseWidgetNode.lazyComponentState;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1667003245") ? (View) iSurgeon.surgeon$dispatch("1667003245", new Object[]{this, context}) : new AHESuspenseView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701035951")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1701035951", new Object[]{this, cVar})).booleanValue();
        }
        long jB = cVar.b();
        if (5288671110273408574L == jB) {
            if (this.lazyComponentState == 2) {
                return dispatchEvent(cVar);
            }
        } else if (5388973340095122049L == jB && this.lazyComponentState == 2) {
            return dispatchEvent(cVar);
        }
        return super.onEvent(cVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726591200")) {
            iSurgeon.surgeon$dispatch("-726591200", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938290066")) {
            iSurgeon.surgeon$dispatch("-1938290066", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            setMeasuredDimension(AHEWidgetNode.AHEMeasureSpec.b(i10), AHEWidgetNode.AHEMeasureSpec.b(i11));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120187949")) {
            iSurgeon.surgeon$dispatch("2120187949", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
            this.lazyComponentState = 0;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122613003")) {
            iSurgeon.surgeon$dispatch("-122613003", new Object[]{this, cVar});
        } else if (this.lazyComponentState == 2) {
            super.sendBroadcastEvent(cVar);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277488523")) {
            iSurgeon.surgeon$dispatch("-1277488523", new Object[]{this, view});
            return;
        }
        if (!(view instanceof AHESuspenseView)) {
            view2 = view;
        } else if (hasCornerRadius()) {
            AHESuspenseView aHESuspenseView = (AHESuspenseView) view;
            i iVar = new i();
            int cornerRadius = getCornerRadius();
            if (cornerRadius > 0) {
                iVar.e(view, cornerRadius);
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            aHESuspenseView.setClipRadiusHandler(iVar);
        } else {
            view2 = view;
            i cLipRadiusHandler = ((AHESuspenseView) view2).getCLipRadiusHandler();
            if (cLipRadiusHandler != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    @Override // n5.b
    public void setPath(List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1852516777")) {
            iSurgeon.surgeon$dispatch("-1852516777", new Object[]{this, list});
        } else {
            this.path = list;
        }
    }

    public void updateLazyComponentState(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792167561")) {
            iSurgeon.surgeon$dispatch("-1792167561", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.lazyComponentState = i10;
        }
    }
}
