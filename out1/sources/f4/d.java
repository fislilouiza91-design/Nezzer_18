package f4;

import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.widget.AHEAnimatedViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEFlowLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEGridItemWidgetNode;
import com.ahe.android.hybridengine.widget.AHEGridLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEOverlayWidgetNode;
import com.ahe.android.hybridengine.widget.AHEPageIndicator;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.AHEScrollerIndicator;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.ahe.android.hybridengine.widget.AHESliderLayout;
import com.ahe.android.hybridengine.widget.AHEStackCardLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHETabHeaderLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHETextInputViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEViewPager;
import com.ahe.android.hybridengine.widget.flex.AHEFlexBoxWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEGroupSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f13287a;

    static {
        HashMap map = new HashMap();
        f13287a = map;
        map.put(Long.valueOf(AHETabHeaderLayoutWidgetNode.AHETABHEADERLAYOUT_TABHEADERLAYOUT), "com.ahe.android.hybridengine.widget.AHETabHeaderLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEScrollerIndicator.AHE_SCROLLER_INDICATOR), "com.ahe.android.hybridengine.widget.AHEScrollerIndicator$Builder");
        map.put(8095935013984139892L, "com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHETabItemWidgetNode.AHETABITEM_TABITEM), "com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode$Builder");
        map.put(-7401881896881775333L, "com.ahe.android.hybridengine.widget.AHEAdaptiveLinearLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEPageIndicator.AHE_PAGE_INDICATOR), "com.ahe.android.hybridengine.widget.AHEPageIndicator$Builder");
        map.put(2372426597927978788L, "com.ahe.android.hybridengine.widget.AHEListLayout$Builder");
        map.put(Long.valueOf(AHEAnimatedViewWidgetNode.AHE_WIDGET_ANIMATEDVIEW), "com.ahe.android.hybridengine.widget.AHEAnimatedViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEViewPager.AHEVIEWPAGER_VIEWPAGER), "com.ahe.android.hybridengine.widget.AHEViewPager$Builder");
        map.put(6637736565700605658L, "com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode$Builder");
        map.put(Long.valueOf(AHEFlowLayoutWidgetNode.AHE_FLOW_LAYOUT), "com.ahe.android.hybridengine.widget.AHEFlowLayoutWidgetNode$Builder");
        map.put(29525406863L, "com.ahe.android.hybridengine.widget.AHEWidgetNode$Builder");
        map.put(5971992526290704869L, "com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode$Builder");
        map.put(-7675176749284896753L, "com.ahe.android.hybridengine.widget.AHECheckBoxWidgetNode$Builder");
        map.put(8840950490744612256L, "com.ahe.android.hybridengine.widget.AHEImageWidgetNode$Builder");
        map.put(-3496644918488563383L, "com.ahe.android.hybridengine.widget.AHECountDownTimerWidgetNode$Builder");
        map.put(8090027633104832023L, "com.ahe.android.hybridengine.widget.AHESwitchWidgetNode$Builder");
        map.put(Long.valueOf(AHETextInputViewWidgetNode.AHETEXTINPUTVIEW_TEXTINPUTVIEW), "com.ahe.android.hybridengine.widget.AHETextInputViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEGridItemWidgetNode.AHEGRIDITEM_GRIDITEM), "com.ahe.android.hybridengine.widget.AHEGridItemWidgetNode$Builder");
        map.put(Long.valueOf(AHEGroupSpanWidgetNode.AHEGROUPSPAN_GROUPSPAN), "com.ahe.android.hybridengine.widget.richtext.AHEGroupSpanWidgetNode$Builder");
        map.put(4596163952226405054L, "com.ahe.android.hybridengine.widget.AHETextInputWidgetNode$Builder");
        map.put(Long.valueOf(AHEGridLayoutWidgetNode.AHE_GRID_LAYOUT), "com.ahe.android.hybridengine.widget.AHEGridLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEImageSpanWidgetNode.AHEIMAGESPAN_IMAGESPAN), "com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode");
        map.put(Long.valueOf(AHETextSpanWidgetNode.AHETEXTSPAN_TEXTSPAN), "com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode");
        map.put(Long.valueOf(AHEFlexBoxWidgetNode.AHE_WIDGET_FLEXLAYOUT), "com.ahe.android.hybridengine.widget.flex.AHEFlexBoxWidgetNode$Builder");
        map.put(7700670404894374791L, "com.ahe.android.hybridengine.widget.AHEImageWidgetNode$Builder");
        map.put(Long.valueOf(AHETemplateWidgetNode.AHETEMPLATE_TEMPLATE), "com.ahe.android.hybridengine.widget.AHETemplateWidgetNode$Builder");
        map.put(Long.valueOf(AHERecyclerLayout.AHERECYCLERLAYOUT_RECYCLERLAYOUT), "com.ahe.android.hybridengine.widget.AHERecyclerLayout$Builder");
        map.put(-2672364288628517304L, "com.ahe.android.hybridengine.widget.AHETextViewWidgetNode$Builder");
        map.put(Long.valueOf(AHESliderLayout.AHE_SLIDER_LAYOUT), "com.ahe.android.hybridengine.widget.AHESliderLayout$Builder");
        map.put(Long.valueOf(AHEStackCardLayoutWidgetNode.AHESTACKCARDLAYOUT_STACKCARDLAYOUT), "com.ahe.android.hybridengine.widget.AHEStackCardLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHESuspenseWidgetNode.AHE_SUSPENSE_LAYOUT), "com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode$Builder");
        map.put(Long.valueOf(AHEScrollerLayout.AHE_SCROLLER_LAYOUT), "com.ahe.android.hybridengine.widget.AHEScrollerLayout$Builder");
        map.put(Long.valueOf(AHECalendarViewWidgetNode.AHECALENDARVIEW_CALENDARVIEW), "com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEScrollableLayout.AHESCROLLABLELAYOUT_SCROLLABLELAYOUT), "com.ahe.android.hybridengine.widget.AHEScrollableLayout$Builder");
        map.put(Long.valueOf(AHERichTextWidgetNode.AHERICHTEXT_RICHTEXT), "com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode");
        map.put(Long.valueOf(AHEOverlayWidgetNode.AHEOVERLAY_OVERLAY), "com.ahe.android.hybridengine.widget.AHEOverlayWidgetNode$Builder");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231056338") ? (Map) iSurgeon.surgeon$dispatch("-231056338", new Object[0]) : f13287a;
    }
}
