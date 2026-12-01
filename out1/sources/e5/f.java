package e5;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h5.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class f<K extends View, T extends h5.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public ViewGroup.LayoutParams a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030765960") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1030765960", new Object[]{this, aHEWidgetNode}) : new ViewGroup.LayoutParams(aHEWidgetNode.getLayoutWidth(), aHEWidgetNode.getLayoutHeight());
    }

    public abstract h b(c cVar);

    public abstract k c(c cVar);

    public abstract T d();

    public abstract K e(c cVar);

    public abstract void f(c cVar, p4.c cVar2);

    public abstract void g(c cVar, p4.c cVar2);

    public void h(c cVar, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227740129")) {
            iSurgeon.surgeon$dispatch("1227740129", new Object[]{this, cVar, aVar});
        }
    }

    public final void i(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296700928")) {
            iSurgeon.surgeon$dispatch("-1296700928", new Object[]{this, cVar});
        }
    }

    public boolean j(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813614762")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1813614762", new Object[]{this, cVar})).booleanValue();
        }
        return false;
    }

    public final boolean k(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954537324")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-954537324", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue();
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.width == aHEWidgetNode.getLayoutWidth() && marginLayoutParams.height == aHEWidgetNode.getLayoutHeight() && marginLayoutParams.leftMargin == aHEWidgetNode.getMarginLeft() && marginLayoutParams.rightMargin == aHEWidgetNode.getMarginRight() && marginLayoutParams.topMargin == aHEWidgetNode.getMarginTop() && marginLayoutParams.bottomMargin == aHEWidgetNode.getMarginBottom()) {
                return false;
            }
            marginLayoutParams.leftMargin = aHEWidgetNode.getMarginLeft();
            marginLayoutParams.rightMargin = aHEWidgetNode.getMarginRight();
            marginLayoutParams.topMargin = aHEWidgetNode.getMarginTop();
            marginLayoutParams.bottomMargin = aHEWidgetNode.getMarginBottom();
            marginLayoutParams.width = aHEWidgetNode.getLayoutWidth();
            marginLayoutParams.height = aHEWidgetNode.getLayoutHeight();
        }
        return true;
    }

    public abstract void l(c cVar, K k10, T t7, T t10);
}
