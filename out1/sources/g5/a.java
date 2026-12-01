package g5;

import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.optimize.node.AHEWrapperBuilder;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.widget.AHEAdaptiveLinearLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEAnimatedViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHECountDownTimerWidgetNode;
import com.ahe.android.hybridengine.widget.AHEFlowLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEGridLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEOptimizeCheckBoxWidget;
import com.ahe.android.hybridengine.widget.AHEOptimizeFastTextWidgetNode;
import com.ahe.android.hybridengine.widget.AHEOptimizeSwitchWidget;
import com.ahe.android.hybridengine.widget.AHEOptimizeTextWidgetNode;
import com.ahe.android.hybridengine.widget.AHETextInputViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHETextInputWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.flex.AHEFlexBoxWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEGroupSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEOptimizeRichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHELongSparseArray<u> f13447a;

    /* JADX INFO: renamed from: g5.a$a, reason: collision with other inner class name */
    public static class C0122a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13448a = new a();
    }

    public a() {
        AHELongSparseArray<u> aHELongSparseArray = new AHELongSparseArray<>(20);
        this.f13447a = aHELongSparseArray;
        c cVar = new c();
        aHELongSparseArray.put(-2672364288628517304L, new AHEWrapperBuilder(new AHEOptimizeTextWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(6637736565700605658L, new AHEWrapperBuilder(new AHEOptimizeFastTextWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(-7675176749284896753L, new AHEWrapperBuilder(new AHEOptimizeCheckBoxWidget.Builder(), cVar));
        aHELongSparseArray.put(8090027633104832023L, new AHEWrapperBuilder(new AHEOptimizeSwitchWidget.Builder(), cVar));
        aHELongSparseArray.put(AHERichTextWidgetNode.AHERICHTEXT_RICHTEXT, new AHEWrapperBuilder(new AHEOptimizeRichTextWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHETextSpanWidgetNode.AHETEXTSPAN_TEXTSPAN, new AHEWrapperBuilder(new AHETextSpanWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHEImageSpanWidgetNode.AHEIMAGESPAN_IMAGESPAN, new AHEWrapperBuilder(new AHEImageSpanWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHEGroupSpanWidgetNode.AHEGROUPSPAN_GROUPSPAN, new AHEWrapperBuilder(new AHEGroupSpanWidgetNode.Builder(), cVar));
        b bVar = new b();
        aHELongSparseArray.put(29525406863L, new AHEWrapperBuilder(new AHEWidgetNode.Builder(), bVar));
        aHELongSparseArray.put(4596163952226405054L, new AHEWrapperBuilder(new AHETextInputWidgetNode.Builder(), bVar));
        aHELongSparseArray.put(-3496644918488563383L, new AHEWrapperBuilder(new AHECountDownTimerWidgetNode.Builder(), bVar));
        aHELongSparseArray.put(AHEFlowLayoutWidgetNode.AHE_FLOW_LAYOUT, new AHEWrapperBuilder(new AHEFlowLayoutWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHEFlexBoxWidgetNode.AHE_WIDGET_FLEXLAYOUT, new AHEWrapperBuilder(new AHEFlexBoxWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHESuspenseWidgetNode.AHE_SUSPENSE_LAYOUT, new AHEWrapperBuilder(new AHESuspenseWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(8095935013984139892L, new AHEWrapperBuilder(new AHEFrameLayoutWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(5971992526290704869L, new AHEWrapperBuilder(new AHELinearLayoutWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHEGridLayoutWidgetNode.AHE_GRID_LAYOUT, new AHEWrapperBuilder(new AHEGridLayoutWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(-7401881896881775333L, new AHEWrapperBuilder(new AHEAdaptiveLinearLayoutWidgetNode.Builder(), cVar));
        aHELongSparseArray.put(AHEAnimatedViewWidgetNode.AHE_WIDGET_ANIMATEDVIEW, new AHEWrapperBuilder(new AHEAnimatedViewWidgetNode.Builder(), bVar));
        aHELongSparseArray.put(AHETextInputViewWidgetNode.AHETEXTINPUTVIEW_TEXTINPUTVIEW, new AHEWrapperBuilder(new AHETextInputViewWidgetNode.Builder(), bVar));
        aHELongSparseArray.put(AHECalendarViewWidgetNode.AHECALENDARVIEW_CALENDARVIEW, new AHEWrapperBuilder(new AHECalendarViewWidgetNode.Builder(), bVar));
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809737522") ? (a) iSurgeon.surgeon$dispatch("-1809737522", new Object[0]) : C0122a.f13448a;
    }

    public final AHELongSparseArray<u> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2082907910") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("2082907910", new Object[]{this}) : this.f13447a;
    }
}
