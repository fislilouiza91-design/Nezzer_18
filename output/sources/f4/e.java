package f4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHEAEAnimationViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEAutoScrollerLayoutWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEChoiceRichTextViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAECombineOrders2024WidgetNode;
import com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEDetailCountDownViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEDetailImageTextBannerWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEDetailRichTextBannerWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEFastTextViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEHalfBgRichViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEIMMessageViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEIconFontViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAELiveStatusWidgetNode;
import com.aliexpress.component.ahe.view.AHEAELocalPriceTextWidgetNode;
import com.aliexpress.component.ahe.view.AHEAELoginContainerViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEMEPageIndicatorWidgetNode;
import com.aliexpress.component.ahe.view.AHEAENewCountDownViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEPopCountdownViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEProgressViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAERichTextViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEScrollerIndicatorWidgetNode;
import com.aliexpress.component.ahe.view.AHEAESearchRedPacketWidgetNode;
import com.aliexpress.component.ahe.view.AHEAETextInputViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAeDraweeTextViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAutoBreakLinearLayoutWidgetNode;
import com.aliexpress.component.ahe.view.AHECountDownRichTextWidgetNode;
import com.aliexpress.component.ahe.view.AHEGlobalIconFontViewWidgetNode;
import com.aliexpress.component.ahe.view.AHERatingBarWidgetNode;
import com.aliexpress.component.ahe.view.AHEShopCounterViewWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAICountDownWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAIIconWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAITextWidgetNode;
import com.aliexpress.component.ahe.view.ai.LottiePlayerWidgetNode;
import com.aliexpress.component.ahe.view.ai.multitext.MultiTextFragmentNode;
import com.aliexpress.component.ahe.view.ai.multitext.MultiTextNode;
import com.aliexpress.component.ahe.view.ai.multitext.VirtualIconNode;
import com.aliexpress.component.ahe.view.ai.multitext.VirtualImageNode;
import com.aliexpress.component.ahe.view.ai.multitext.VirtualTextNode;
import com.aliexpress.component.ahe.view.snap.AHESnapScrollerLayoutWidgetNode;
import com.aliexpress.component.ahe.view.tablayout.AHEAEFadeTitleTabLayoutWidgetNode;
import com.aliexpress.component.ahe.view.video.AHEAEVideoPlayerViewWidgetNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f52638a;

    static {
        HashMap map = new HashMap();
        f52638a = map;
        map.put(Long.valueOf(AHEAEHalfBgRichViewWidgetNode.AHEAEHALFBGRICHVIEW_AEHALFBGRICHVIEW), "com.aliexpress.component.ahe.view.AHEAEHalfBgRichViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAIIconWidgetNode.AHE_AI_ICON_NODE), "com.aliexpress.component.ahe.view.ai.AHEAIIconWidgetNode$Builder");
        map.put(8095935013984139892L, "com.aliexpress.component.ahe.view.AHEAeFrameLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEShopCounterViewWidgetNode.AHE_WIDGET_SHOPCOUNTERVIEW), "com.aliexpress.component.ahe.view.AHEShopCounterViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEProgressViewWidgetNode.DXAEPROGRESSVIEW_AEPROGRESSVIEW), "com.aliexpress.component.ahe.view.AHEAEProgressViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEDetailImageTextBannerWidgetNode.DXAEDETAILIMAGETEXTBANNER_AEDETAILIMAGETEXTBANNER), "com.aliexpress.component.ahe.view.AHEAEDetailImageTextBannerWidgetNode$Builder");
        map.put(Long.valueOf(AHEAICountDownWidgetNode.AHE_COUNT_DOWN_WIDGET_NODE), "com.aliexpress.component.ahe.view.ai.AHEAICountDownWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEDetailCountDownViewWidgetNode.DXAEDETAILCOUNTDOWNVIEW_AEDETAILCOUNTDOWNVIEW), "com.aliexpress.component.ahe.view.AHEAEDetailCountDownViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_AEPOPCOUNTDOWNVIEW), "com.aliexpress.component.ahe.view.AHEAEPopCountdownViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAETextInputViewWidgetNode.AHE_AETEXTINPUTVIEW), "com.aliexpress.component.ahe.view.AHEAETextInputViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAITextWidgetNode.AHE_AI_TEXT_NODE), "com.aliexpress.component.ahe.view.ai.AHEAITextWidgetNode$Builder");
        map.put(Long.valueOf(MultiTextFragmentNode.AHE_FRAGMENT_TEXT_NODE), "com.aliexpress.component.ahe.view.ai.multitext.MultiTextFragmentNode$Builder");
        map.put(Long.valueOf(AHEAIRatingWidgetNode.AHE_AI_RATING_NODE), "com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode$Builder");
        map.put(Long.valueOf(VirtualTextNode.AHE_VIRTUAL_TEXT_NODE), "com.aliexpress.component.ahe.view.ai.multitext.VirtualTextNode$Builder");
        map.put(7700670404894374791L, "com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAELocalPriceTextWidgetNode.DXAELOCALPRICETEXT_AELOCALPRICETEXT), "com.aliexpress.component.ahe.view.AHEAELocalPriceTextWidgetNode$Companion$Builder");
        map.put(-2672364288628517304L, "com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAESearchRedPacketWidgetNode.AHE_WIDGET_AESEARCHREDPACKET), "com.aliexpress.component.ahe.view.AHEAESearchRedPacketWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEChoiceRichTextViewWidgetNode.DXAECHOICERICHTEXTVIEW_AECHOICERICHTEXTVIEW), "com.aliexpress.component.ahe.view.AHEAEChoiceRichTextViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEFadeTitleTabLayoutWidgetNode.AHEAEFADETITLETABLAYOUT_AEFADETITLETABLAYOUT), "com.aliexpress.component.ahe.view.tablayout.AHEAEFadeTitleTabLayoutWidgetNode$Builder");
        map.put(2939492780234449872L, "com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode$Builder");
        map.put(-3875347475239391573L, "com.aliexpress.component.ahe.view.AHEAECategoryPriceLabelWidgetNode$Builder");
        map.put(Long.valueOf(AHEGlobalIconFontViewWidgetNode.DXGLOBALICONFONTVIEW_GLOBALICONFONTVIEW), "com.aliexpress.component.ahe.view.AHEGlobalIconFontViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEIconFontViewWidgetNode.DXAEICONFONTVIEW_AEICONFONTVIEW), "com.aliexpress.component.ahe.view.AHEAEIconFontViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAENewCountDownViewWidgetNode.DXAENEWCOUNTDOWNVIEW_AENEWCOUNTDOWNVIEW), "com.aliexpress.component.ahe.view.AHEAENewCountDownViewWidgetNode$Builder");
        map.put(Long.valueOf(VirtualIconNode.AHE_VIRTUAL_ICON_NODE), "com.aliexpress.component.ahe.view.ai.multitext.VirtualIconNode$Builder");
        map.put(Long.valueOf(AHEAEDetailRichTextBannerWidgetNode.DXAEDETAILRICHTEXTBANNER_AEDETAILRICHTEXTBANNER), "com.aliexpress.component.ahe.view.AHEAEDetailRichTextBannerWidgetNode$Builder");
        map.put(Long.valueOf(MultiTextNode.AHE_MULTI_TEXT_NODE), "com.aliexpress.component.ahe.view.ai.multitext.MultiTextNode$Builder");
        map.put(Long.valueOf(AHECountDownRichTextWidgetNode.AHE_WIDGET_COUNTDOWN_RICH_TEXT), "com.aliexpress.component.ahe.view.AHECountDownRichTextWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEFastTextViewWidgetNode.DXAEFASTTEXTVIEW_AEFASTTEXTVIEW), "com.aliexpress.component.ahe.view.AHEAEFastTextViewWidgetNode$Builder");
        map.put(Long.valueOf(AHERatingBarWidgetNode.DX_RATINGBAR), "com.aliexpress.component.ahe.view.AHERatingBarWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEScrollerIndicatorWidgetNode.DXAESCROLLERINDICATOR_AESCROLLERINDICATOR), "com.aliexpress.component.ahe.view.AHEAEScrollerIndicatorWidgetNode$Builder");
        map.put(Long.valueOf(AHEAutoBreakLinearLayoutWidgetNode.DX_AUTOBREAKLINEARLAYOUT), "com.aliexpress.component.ahe.view.AHEAutoBreakLinearLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEAECombineOrders2024WidgetNode.AHEAECOMBINEORDERS2024_AECOMBINEORDERS2024), "com.aliexpress.component.ahe.view.AHEAECombineOrders2024WidgetNode$Builder");
        map.put(Long.valueOf(AHEAECountDownViewWidgetNode.DXAECOUNTDOWNVIEW_AECOUNTDOWNVIEW), "com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode$Builder");
        map.put(6089962812297733630L, "com.aliexpress.component.ahe.view.AHEAddOnRichTextWidgetNode$Builder");
        map.put(Long.valueOf(AHEAeDraweeTextViewWidgetNode.DX_DRAWEETEXTVIEW), "com.aliexpress.component.ahe.view.AHEAeDraweeTextViewWidgetNode$Builder");
        map.put(6637736565700605658L, "com.aliexpress.component.ahe.view.AHEAEFastTextViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAERichTextViewWidgetNode.DXAERICHTEXTVIEW_AERICHTEXTVIEW), "com.aliexpress.component.ahe.view.AHEAERichTextViewWidgetNode$Builder");
        map.put(5971992526290704869L, "com.aliexpress.component.ahe.view.AHEAeLinearLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEAutoScrollerLayoutWidgetNode.DXAEAUTOSCROLLERLAYOUT_AEAUTOSCROLLERLAYOUT), "com.aliexpress.component.ahe.view.AHEAEAutoScrollerLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEVideoPlayerViewWidgetNode.DXAEVIDEOPLAYERVIEW_AEVIDEOPLAYERVIEW), "com.aliexpress.component.ahe.view.video.AHEAEVideoPlayerViewWidgetNode$Builder");
        map.put(Long.valueOf(LottiePlayerWidgetNode.LOTTIE_PLAYER_WIDGET_NODE), "com.aliexpress.component.ahe.view.ai.LottiePlayerWidgetNode$Builder");
        map.put(13432930274280L, "com.aliexpress.component.ahe.view.ai.AHEAIImageNode$Builder");
        map.put(741305028109891027L, "com.aliexpress.component.ahe.view.AHELoopViewLayoutWidgetNode$Builder");
        map.put(Long.valueOf(VirtualImageNode.AHE_AI_VIRTUAL_IMAGE_NODE), "com.aliexpress.component.ahe.view.ai.multitext.VirtualImageNode$Builder");
        map.put(6256647637976761615L, "com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2$Builder");
        map.put(Long.valueOf(AHEAELoginContainerViewWidgetNode.DXAELOGINCONTAINERVIEW_AELOGINCONTAINERVIEW), "com.aliexpress.component.ahe.view.AHEAELoginContainerViewWidgetNode$Builder");
        map.put(Long.valueOf(AHEAELiveStatusWidgetNode.DXAELIVESTATUS_AELIVESTATUS), "com.aliexpress.component.ahe.view.AHEAELiveStatusWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEMEPageIndicatorWidgetNode.DXAEMEPAGEINDICATOR_AEMEPAGEINDICATOR), "com.aliexpress.component.ahe.view.AHEAEMEPageIndicatorWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEAnimationViewWidgetNode.DXAEANIMATIONVIEW_AEANIMATIONVIEW), "com.aliexpress.component.ahe.view.AHEAEAnimationViewWidgetNode$Builder");
        map.put(Long.valueOf(AHESnapScrollerLayoutWidgetNode.AHEAEPAGESCROLLLAYOUT_AEPAGESCROLLLAYOUT), "com.aliexpress.component.ahe.view.snap.AHESnapScrollerLayoutWidgetNode$Builder");
        map.put(Long.valueOf(AHEAEIMMessageViewWidgetNode.DXAEIMMESSAGEVIEW_AEIMMESSAGEVIEW), "com.aliexpress.component.ahe.view.AHEAEIMMessageViewWidgetNode$Builder");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594369104") ? (Map) iSurgeon.surgeon$dispatch("-594369104", new Object[0]) : f52638a;
    }
}
