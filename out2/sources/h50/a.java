package h50;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.aliexpress.android.search.util.ahe.AHEAeSearchDispatchEventHandler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ahe.event.AHEDetailAnimationCompleteEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.AHEDetailExpandPageFloorsEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.AHEDetailOpenUrlEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.AHEEvaluateGoSkuEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.AHELadderPriceClickEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.AHEToPopSimpleTextPageEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.event.DetailAHEEventHandler;
import com.aliexpress.android.moduleaidetail.ahe.parser.AHEDataParserGetTextLengthFromHtmlText;
import com.aliexpress.android.moduleaidetail.ahe.parser.AHEDataParserTriggerPdpAHEEvent;
import com.aliexpress.android.moduleaidetail.ahe.parser.AHEGetAENewReviewHeightDataParser;
import com.aliexpress.android.moduleaidetail.ahe.parser.AHEGetAEQALisHeightDataParser;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEAEDetailCollectCardLoadingViewWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEAEDetailCommentTagCloudViewWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEAEDetailFlexboxLayoutWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailDescVideoWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailGlobalClothSKUWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailKRClothSKUWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailKrSkuPicWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailMarketCountDownViewWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailRichTextWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHEDetailSkuPicWidgetNode;
import com.aliexpress.android.moduleaidetail.ahe.widget.AHERuRatingBarWidgetNode;
import com.aliexpress.android.moduleaidetail.ui.AIDetailAHEAdapterDelegate;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBottomBar$helper$1;
import com.aliexpress.android.moduleaidetail.ui.a0;
import com.aliexpress.android.moduleaidetail.ui.b;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.usecase.sku.c;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHEPDPFoldableTitleWidgetNode;
import com.aliexpress.component.searchframework.natviejs.AHEAeSearchPopPrivacyEventHandler;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q70.d;
import t60.f;
import w50.e;
import w50.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final AIDetailAHEAdapterDelegate a(@NotNull x0 x0Var, @NotNull j50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449360424")) {
            return (AIDetailAHEAdapterDelegate) iSurgeon.surgeon$dispatch("-449360424", new Object[]{this, x0Var, aVar});
        }
        i.f(aVar, "tracker");
        return new AIDetailAHEAdapterDelegate(x0Var, aVar);
    }

    @NotNull
    public final x0 b(@Nullable AIProductDetailFragment.AnonymousClass4 anonymousClass4, @Nullable AIProductDetailFragment.AnonymousClass5 anonymousClass5, @Nullable AIProductDetailFragment.AnonymousClass6 anonymousClass6, @Nullable AIProductDetailFragment.AnonymousClass7 anonymousClass7, @Nullable AIProductDetailFragment.AnonymousClass8 anonymousClass8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954920350")) {
            return (x0) iSurgeon.surgeon$dispatch("-954920350", new Object[]{this, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8});
        }
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("detail", true));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-417611218")) {
            iSurgeon2.surgeon$dispatch("-417611218", new Object[]{this, x0Var, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8});
            return x0Var;
        }
        x0Var.q(AHEAEDetailCommentTagCloudViewWidgetNode.AHEAEDETAILCOMMENTTAGCLOUDVIEW_AEDETAILCOMMENTTAGCLOUDVIEW, new AHEAEDetailCommentTagCloudViewWidgetNode.Builder());
        x0Var.q(2414721069469356428L, new AHEDetailRichTextWidgetNode.Builder());
        x0Var.q(3874461104183013388L, new AHEDetailMarketCountDownViewWidgetNode.Builder());
        x0Var.q(8196525659735021380L, new AHEAEDetailFlexboxLayoutWidgetNode.Builder());
        x0Var.q(AHEAEDetailCollectCardLoadingViewWidgetNode.DXAEDETAILCOLLECTCARDLOADINGVIEW_AEDETAILCOLLECTCARDLOADINGVIEW, new AHEAEDetailCollectCardLoadingViewWidgetNode.Builder());
        x0Var.q(4567828913854676044L, new AHERuRatingBarWidgetNode.Builder());
        x0Var.q(AHEDetailDescVideoWidgetNode.AHE_WIDGET_DETAILDESCVIDEO, new AHEDetailDescVideoWidgetNode.Builder());
        x0Var.q(AHEDetailGlobalClothSKUWidgetNode.AHE_WIDGET_DETAILGLOBALCLOTHSKU, new AHEDetailGlobalClothSKUWidgetNode.Builder());
        x0Var.q(AHEDetailKRClothSKUWidgetNode.AHE_WIDGET_DETAILKRCLOTHSKU, new AHEDetailKRClothSKUWidgetNode.Builder());
        x0Var.q(AHEDetailSkuPicWidgetNode.AHE_WIDGET_DETAILSKUPIC, new AHEDetailSkuPicWidgetNode.Builder());
        x0Var.q(AHEDetailKrSkuPicWidgetNode.AHE_WIDGET_DETAILKRSKUPIC, new AHEDetailKrSkuPicWidgetNode.Builder());
        x0Var.q(AISkuAHEPDPFoldableTitleWidgetNode.AHE_WIDGET_PDPFOLDABLETITLE, new AISkuAHEPDPFoldableTitleWidgetNode.Builder(anonymousClass8));
        x0Var.m(-20639958045186466L, new AHEGetAEQALisHeightDataParser());
        x0Var.m(609876646668066543L, new AHEGetAENewReviewHeightDataParser());
        x0Var.m(3699233786119044654L, new AHEDataParserGetTextLengthFromHtmlText());
        x0Var.m(AHEDataParserTriggerPdpAHEEvent.AHE_PARSER_TRIGGERPDPAHEEVENT, new AHEDataParserTriggerPdpAHEEvent(anonymousClass7));
        x0Var.n(-5499884008839241725L, new DetailAHEEventHandler());
        x0Var.n(-7097622261779691963L, new AHEDetailOpenUrlEventHandler());
        x0Var.n(AHEAeSearchPopPrivacyEventHandler.AHE_EVENT_AESEARCHPOPPRIVACY, new AHEAeSearchPopPrivacyEventHandler());
        x0Var.n(-821941596715202724L, new AHEAeSearchDispatchEventHandler());
        x0Var.n(7314591836234541457L, new AHEToPopSimpleTextPageEventHandler(false));
        x0Var.n(-5086369707555396043L, new AHELadderPriceClickEventHandler());
        x0Var.n(5460732575838410169L, new AHEEvaluateGoSkuEventHandler());
        AHEDetailAnimationCompleteEventHandler aHEDetailAnimationCompleteEventHandler = new AHEDetailAnimationCompleteEventHandler();
        aHEDetailAnimationCompleteEventHandler.setOnAnimationComplete(anonymousClass4);
        l lVar = l.a;
        x0Var.n(AHEDetailAnimationCompleteEventHandler.AHE_EVENT_DETAILANIMATIONCOMPLETE, aHEDetailAnimationCompleteEventHandler);
        x0Var.n(AHEDetailExpandPageFloorsEventHandler.EVENT_KEY, new AHEDetailExpandPageFloorsEventHandler(anonymousClass5, anonymousClass6));
        return x0Var;
    }

    @NotNull
    public final b c(@NotNull AIDetailPageSource aIDetailPageSource) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1492810025") ? (b) iSurgeon.surgeon$dispatch("1492810025", new Object[]{this, aIDetailPageSource}) : new b(aIDetailPageSource);
    }

    @NotNull
    public final AIDetailBottomBarHelper d(@Nullable FragmentActivity fragmentActivity, @NotNull View view, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull AIProductDetailFragment$initBottomBar$helper$1 aIProductDetailFragment$initBottomBar$helper$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762285234")) {
            return (AIDetailBottomBarHelper) iSurgeon.surgeon$dispatch("1762285234", new Object[]{this, fragmentActivity, view, aIProductDetailViewModel, aIProductDetailFragment$initBottomBar$helper$1});
        }
        i.f(aIProductDetailViewModel, "viewModel");
        return new AIDetailBottomBarHelper(fragmentActivity, view, aIProductDetailViewModel, aIProductDetailFragment$initBottomBar$helper$1);
    }

    @NotNull
    public final a0 e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "791350145") ? (a0) iSurgeon.surgeon$dispatch("791350145", new Object[]{this}) : new a0();
    }

    @NotNull
    public final AIDetailPageSource f(@NotNull Context context, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull AIProductDetailFragment.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371977065")) {
            return (AIDetailPageSource) iSurgeon.surgeon$dispatch("-1371977065", new Object[]{this, context, aIProductDetailViewModel, anonymousClass1});
        }
        i.f(aIProductDetailViewModel, "detailVm");
        return new AIDetailPageSource(context, aIProductDetailViewModel, anonymousClass1);
    }

    @NotNull
    public final d70.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "50902590") ? (d70.a) iSurgeon.surgeon$dispatch("50902590", new Object[]{this}) : new d70.a(f50.a.a.a());
    }

    @NotNull
    public final AIProductDetailViewModel h() {
        c cVar;
        t60.a aVar;
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c cVar2;
        BuyNowExecutor buyNowExecutor;
        SkuStateManager skuStateManager;
        char c;
        c70.b bVar;
        f fVar;
        t60.c cVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983230522")) {
            return (AIProductDetailViewModel) iSurgeon.surgeon$dispatch("983230522", new Object[]{this});
        }
        q60.f fVar2 = new q60.f(new e());
        ISurgeon iSurgeon2 = $surgeonFlag;
        g lVar = InstrumentAPI.support(iSurgeon2, "19823257") ? (g) iSurgeon2.surgeon$dispatch("19823257", new Object[]{this}) : new w50.l();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1986446445")) {
            cVar = (c) iSurgeon3.surgeon$dispatch("1986446445", new Object[]{this, lVar});
        } else {
            i.f(lVar, "repo");
            cVar = new c(lVar);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        w50.f aVar2 = InstrumentAPI.support(iSurgeon4, "87812273") ? (w50.f) iSurgeon4.surgeon$dispatch("87812273", new Object[]{this}) : new w50.a();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-2026159614")) {
            aVar = (t60.a) iSurgeon5.surgeon$dispatch("-2026159614", new Object[]{this, aVar2});
        } else {
            i.f(aVar2, "repo");
            aVar = new t60.a(aVar2);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "838585771")) {
            cVar2 = (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c) iSurgeon6.surgeon$dispatch("838585771", new Object[]{this, aVar});
        } else {
            i.f(aVar, "useCase");
            cVar2 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c(aVar);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        t50.b bVar2 = InstrumentAPI.support(iSurgeon7, "1615008324") ? (t50.b) iSurgeon7.surgeon$dispatch("1615008324", new Object[]{this}) : new t50.b(new s50.a());
        ISurgeon iSurgeon8 = $surgeonFlag;
        d dVar = InstrumentAPI.support(iSurgeon8, "-1987916895") ? (d) iSurgeon8.surgeon$dispatch("-1987916895", new Object[]{this}) : new d();
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-70056726")) {
            buyNowExecutor = (BuyNowExecutor) iSurgeon9.surgeon$dispatch("-70056726", new Object[]{this, dVar, bVar2});
        } else {
            i.f(dVar, "buyNowUseCase");
            i.f(bVar2, "autoGetCouponsUseCase");
            buyNowExecutor = new BuyNowExecutor(dVar, bVar2);
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        q60.b bVar3 = InstrumentAPI.support(iSurgeon10, "16747873") ? (q60.b) iSurgeon10.surgeon$dispatch("16747873", new Object[]{this}) : new q60.b();
        ISurgeon iSurgeon11 = $surgeonFlag;
        q60.a aVar3 = InstrumentAPI.support(iSurgeon11, "-1480193423") ? (q60.a) iSurgeon11.surgeon$dispatch("-1480193423", new Object[]{this}) : new q60.a();
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "834857460")) {
            skuStateManager = (SkuStateManager) iSurgeon12.surgeon$dispatch("834857460", new Object[]{this});
            c = 0;
        } else {
            c = 0;
            skuStateManager = new SkuStateManager(new com.aliexpress.android.moduleaidetail.usecase.sku.d(), new com.aliexpress.android.moduleaidetail.usecase.sku.f(), new com.aliexpress.android.moduleaidetail.usecase.sku.e(), new com.aliexpress.android.moduleaidetail.usecase.sku.g());
        }
        ISurgeon iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "565620243")) {
            Object[] objArr = new Object[1];
            objArr[c] = this;
            bVar = (c70.b) iSurgeon13.surgeon$dispatch("565620243", objArr);
        } else {
            bVar = new c70.b(new CommonRecommendService());
        }
        c70.b bVar4 = bVar;
        ISurgeon iSurgeon14 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon14, "520099738")) {
            Object[] objArr2 = new Object[2];
            objArr2[c] = this;
            objArr2[1] = aVar2;
            fVar = (f) iSurgeon14.surgeon$dispatch("520099738", objArr2);
        } else {
            i.f(aVar2, "repo");
            fVar = new f(aVar2);
        }
        f fVar3 = fVar;
        ISurgeon iSurgeon15 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon15, "685558018")) {
            Object[] objArr3 = new Object[2];
            objArr3[c] = this;
            objArr3[1] = aVar2;
            cVar3 = (t60.c) iSurgeon15.surgeon$dispatch("685558018", objArr3);
        } else {
            i.f(aVar2, "repo");
            cVar3 = new t60.c(aVar2);
        }
        return new AIProductDetailViewModel(fVar2, bVar3, aVar3, skuStateManager, cVar, bVar4, buyNowExecutor, cVar2, bVar2, fVar3, cVar3);
    }
}
