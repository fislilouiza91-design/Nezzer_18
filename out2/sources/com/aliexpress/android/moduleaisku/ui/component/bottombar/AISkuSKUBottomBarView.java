package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.global.payment.ui.widgets.r0;
import com.alibaba.global.payment.ui.widgets.w0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.u0;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.htmlspannable.HtmlSpannable;
import com.aliexpress.module.placeorder.biz.ui.AmountSummaryDialogFragment;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import com.aliexpress.w.library.page.cpf.fragment.CPFFragment;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\b\u0007*\u0002\u0083\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\"\u0010#JE\u0010)\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b+\u0010\u001dJ+\u0010/\u001a\u00020\u00102\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u00132\b\u00102\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0010¢\u0006\u0004\b9\u0010\u001aJ\u0019\u0010<\u001a\u00020\u00102\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010CR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010R\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010V\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010M\u001a\u0004\bT\u0010O\"\u0004\bU\u0010QR*\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010b\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010M\u001a\u0004\b`\u0010O\"\u0004\ba\u0010QR$\u0010f\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010M\u001a\u0004\bd\u0010O\"\u0004\be\u0010QR$\u0010j\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010M\u001a\u0004\bh\u0010O\"\u0004\bi\u0010QR$\u0010n\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010M\u001a\u0004\bl\u0010O\"\u0004\bm\u0010QR$\u0010r\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010M\u001a\u0004\bp\u0010O\"\u0004\bq\u0010QR$\u0010v\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010M\u001a\u0004\bt\u0010O\"\u0004\bu\u0010QR$\u0010z\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010M\u001a\u0004\bx\u0010O\"\u0004\by\u0010QR$\u0010~\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010M\u001a\u0004\b|\u0010O\"\u0004\b}\u0010QR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010M\u001a\u0005\b\u0080\u0001\u0010O\"\u0005\b\u0081\u0001\u0010QR!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0089\u0001"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/AISkuSKUBottomBarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/e;", "uiState", "Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail;", "productDetail", "Lkotlin/l;", "setState", "(Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/e;Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail;)V", InitSecurityBridge.BLANK_STRING, "buttonArrangement", InitSecurityBridge.BLANK_STRING, "fusionStyle", "setStateV2", "(Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/e;Ljava/lang/String;Z)V", "sendExpose", "()V", "show", "setPlusAndMinusBtnVisibility", "(Z)V", "count", "updateAddedCountText", "(ILcom/aliexpress/module/product/service/pojo/ProductUltronDetail;)V", "addToCartText", "updateAddedCountTextV2", "(ILjava/lang/String;)V", "addCartText", "skuName", "subTitleText", "subTitleColor", "skuNameIcon", "setAddCartBtnText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "setAddCartLoadingViewVisibility", InitSecurityBridge.BLANK_STRING, "textList", "bgColor", "setupBottomTipsFlipper", "(Ljava/util/List;Ljava/lang/String;)V", "normalPrice", "groupBuyPrice", "updatePrice4GroupBuyBtn", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", "setTracker", "(Lcom/aliexpress/android/moduleaisku/util/w;)V", "refreshFusionView", "Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/a;", "buyNowBtnItem", "setBuyNowTips", "(Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/a;)V", "setBuyNowBtnMargin", "(Lcom/aliexpress/module/product/service/pojo/ProductUltronDetail;)V", "setBuyNowBtnMarginV2", "(Ljava/lang/String;)V", "setupRibbonView", "(Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/e;)V", "setupCoinView", "Landroidx/appcompat/widget/AppCompatTextView;", "V", "Landroidx/appcompat/widget/AppCompatTextView;", "getMTvStockInfo", "()Landroidx/appcompat/widget/AppCompatTextView;", "mTvStockInfo", "Landroid/view/View$OnClickListener;", "C0", "Landroid/view/View$OnClickListener;", "getAddToCartClick", "()Landroid/view/View$OnClickListener;", "setAddToCartClick", "(Landroid/view/View$OnClickListener;)V", "addToCartClick", "R0", "getBuyNowClick", "setBuyNowClick", "buyNowClick", "Lkotlin/Function0;", "S0", "Lkv1/a;", "getFindSimilarBtnClickFunc", "()Lkv1/a;", "setFindSimilarBtnClickFunc", "(Lkv1/a;)V", "findSimilarBtnClickFunc", "T0", "getRemindMeClick", "setRemindMeClick", "remindMeClick", "U0", "getStoreClick", "setStoreClick", "storeClick", "V0", "getMessageClick", "setMessageClick", "messageClick", "W0", "getRibbonClick", "setRibbonClick", "ribbonClick", "X0", "getPlusQuantityClick", "setPlusQuantityClick", "plusQuantityClick", "Y0", "getMinusQuantityClick", "setMinusQuantityClick", "minusQuantityClick", "Z0", "getGroupBuyNormalClick", "setGroupBuyNormalClick", "groupBuyNormalClick", "a1", "getGroupBuyClick", "setGroupBuyClick", "groupBuyClick", "b1", "getGroupBuyShareClick", "setGroupBuyShareClick", "groupBuyShareClick", "com/aliexpress/android/moduleaisku/ui/component/bottombar/AISkuSKUBottomBarView$fusionCallback$2$a", "d1", "Lkotlin/e;", "getFusionCallback", "()Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/AISkuSKUBottomBarView$fusionCallback$2$a;", "fusionCallback", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuSKUBottomBarView extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AppCompatTextView A;

    @NotNull
    public final AppCompatTextView B;

    @NotNull
    public final FrameLayout C;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener addToCartClick;

    @NotNull
    public final AppCompatTextView D;

    @NotNull
    public final FrameLayout E;

    @NotNull
    public final FrameLayout F;

    @NotNull
    public final AppCompatTextView G;

    @NotNull
    public final AppCompatTextView H;

    @NotNull
    public final AppCompatTextView I;

    @NotNull
    public final AppCompatTextView J;

    @NotNull
    public final FrameLayout K;

    @NotNull
    public final AppCompatTextView L;

    @NotNull
    public final RemoteImageView M;

    @NotNull
    public final FrameLayout N;

    @NotNull
    public final AppCompatTextView O;

    @NotNull
    public final AppCompatTextView P;

    @NotNull
    public final AppCompatImageView Q;

    @NotNull
    public final TextView R;

    /* JADX INFO: renamed from: R0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener buyNowClick;

    @NotNull
    public final ViewFlipper S;

    /* JADX INFO: renamed from: S0, reason: from kotlin metadata */
    @Nullable
    public kv1.a<kotlin.l> findSimilarBtnClickFunc;

    @NotNull
    public final FrameLayout T;

    /* JADX INFO: renamed from: T0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener remindMeClick;

    /* JADX INFO: renamed from: U0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener storeClick;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final AppCompatTextView mTvStockInfo;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener messageClick;

    @NotNull
    public final LinearLayout W;

    /* JADX INFO: renamed from: W0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener ribbonClick;

    /* JADX INFO: renamed from: X0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener plusQuantityClick;

    /* JADX INFO: renamed from: Y0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener minusQuantityClick;

    /* JADX INFO: renamed from: Z0, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener groupBuyNormalClick;

    /* JADX INFO: renamed from: a1, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener groupBuyClick;

    /* JADX INFO: renamed from: b1, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener groupBuyShareClick;

    @NotNull
    public final AppCompatTextView c0;

    @NotNull
    public final e0<Boolean> c1;

    /* JADX INFO: renamed from: d1, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e fusionCallback;

    @Nullable
    public w m;

    @NotNull
    public final View n;

    @NotNull
    public final View o;

    @NotNull
    public final LinearLayout p;

    @NotNull
    public final FrameLayout q;

    @NotNull
    public final AppCompatTextView r;

    @NotNull
    public final AppCompatTextView s;

    @NotNull
    public final View t;

    @NotNull
    public final AppCompatTextView u;

    @NotNull
    public final RemoteImageView v;

    @NotNull
    public final AEIconFontView w;

    @NotNull
    public final AEIconFontView x;

    @NotNull
    public final ProgressBar y;

    @NotNull
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuSKUBottomBarView(@NotNull Context context) {
        Object obj;
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.c1 = new e0<>();
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        LayoutInflater.from(getContext()).inflate(2131558713, (ViewGroup) this, true);
        setBackgroundColor(-1);
        View viewFindViewById = findViewById(2131364572);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_add_to_cart_content)");
        this.p = (LinearLayout) viewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131366991);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_addToCart)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367944);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_sku_name)");
        this.s = appCompatTextViewFindViewById2;
        View viewFindViewById2 = findViewById(2131364876);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.ll_sub_title)");
        this.t = viewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById3 = findViewById(2131366578);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById3, "findViewById(R.id.sub_title)");
        this.u = appCompatTextViewFindViewById3;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131366579);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.sub_title_icon)");
        this.v = remoteImageViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131363846);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "findViewById(R.id.ic_plus_quantity)");
        this.w = aEIconFontViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById2 = findViewById(2131363844);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById2, "findViewById(R.id.ic_minus_quantity)");
        this.x = aEIconFontViewFindViewById2;
        View viewFindViewById3 = findViewById(2131365341);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.pb_add_cart_loading)");
        this.y = (ProgressBar) viewFindViewById3;
        AppCompatTextView appCompatTextViewFindViewById4 = findViewById(2131367139);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById4, "findViewById(R.id.tv_buynow)");
        this.A = appCompatTextViewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById5 = findViewById(2131367140);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById5, "findViewById(R.id.tv_buynow_subtitle)");
        this.B = appCompatTextViewFindViewById5;
        AppCompatTextView appCompatTextViewFindViewById6 = findViewById(2131367830);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById6, "findViewById(R.id.tv_remindme)");
        this.O = appCompatTextViewFindViewById6;
        View viewFindViewById4 = findViewById(2131362587);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.buy_now_tips)");
        this.R = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById7 = findViewById(2131367849);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById7, "findViewById(R.id.tv_robin)");
        this.P = appCompatTextViewFindViewById7;
        AppCompatImageView appCompatImageViewFindViewById = findViewById(2131364404);
        kotlin.jvm.internal.i.e(appCompatImageViewFindViewById, "findViewById(R.id.iv_shopcart_coin)");
        AppCompatImageView appCompatImageView = appCompatImageViewFindViewById;
        this.Q = appCompatImageView;
        try {
            appCompatImageView.setImageResource(2131231028);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            this.Q.setImageResource(2131231744);
        }
        View viewFindViewById5 = findViewById(2131363558);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.fl_tip_dx_container)");
        AppCompatTextView appCompatTextViewFindViewById8 = findViewById(2131368009);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById8, "findViewById(R.id.tv_stock_info)");
        this.mTvStockInfo = appCompatTextViewFindViewById8;
        View viewFindViewById6 = findViewById(2131368282);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.vf_segment_container)");
        this.S = (ViewFlipper) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131365204);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.new_fusion_container)");
        this.T = (FrameLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131368298);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.view_add_to_cart)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById8;
        this.q = frameLayout;
        View viewFindViewById9 = findViewById(2131368323);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.view_buynow)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById9;
        this.z = linearLayout;
        View viewFindViewById10 = findViewById(2131368447);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.view_remindMe)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById10;
        this.N = frameLayout2;
        View viewFindViewById11 = findViewById(2131368371);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.view_group_buy_normal)");
        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById11;
        this.E = frameLayout3;
        View viewFindViewById12 = findViewById(2131368370);
        kotlin.jvm.internal.i.e(viewFindViewById12, "findViewById(R.id.view_group_buy)");
        FrameLayout frameLayout4 = (FrameLayout) viewFindViewById12;
        this.F = frameLayout4;
        AppCompatTextView appCompatTextViewFindViewById9 = findViewById(2131367428);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById9, "findViewById(R.id.tv_gb_normal_price)");
        this.G = appCompatTextViewFindViewById9;
        AppCompatTextView appCompatTextViewFindViewById10 = findViewById(2131367431);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById10, "findViewById(R.id.tv_gb_normal_tips)");
        this.H = appCompatTextViewFindViewById10;
        AppCompatTextView appCompatTextViewFindViewById11 = findViewById(2131367445);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById11, "findViewById(R.id.tv_group_buy_price)");
        this.I = appCompatTextViewFindViewById11;
        AppCompatTextView appCompatTextViewFindViewById12 = findViewById(2131367446);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById12, "findViewById(R.id.tv_group_buy_tips)");
        this.J = appCompatTextViewFindViewById12;
        View viewFindViewById13 = findViewById(2131368459);
        kotlin.jvm.internal.i.e(viewFindViewById13, "findViewById(R.id.view_share)");
        FrameLayout frameLayout5 = (FrameLayout) viewFindViewById13;
        this.K = frameLayout5;
        AppCompatTextView appCompatTextViewFindViewById13 = findViewById(2131367902);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById13, "findViewById(R.id.tv_share)");
        this.L = appCompatTextViewFindViewById13;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364396);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_share_icon)");
        this.M = remoteImageViewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById14 = findViewById(2131367511);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById14, "findViewById(R.id.tv_jump_url)");
        this.D = appCompatTextViewFindViewById14;
        View viewFindViewById14 = findViewById(2131363566);
        kotlin.jvm.internal.i.e(viewFindViewById14, "findViewById(R.id.fl_view_jump_url)");
        this.C = (FrameLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(2131366562);
        kotlin.jvm.internal.i.e(viewFindViewById15, "findViewById(R.id.store_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131366564), "findViewById(R.id.store_text)");
        View viewFindViewById16 = findViewById(2131364873);
        kotlin.jvm.internal.i.e(viewFindViewById16, "findViewById(R.id.ll_store_1)");
        this.n = viewFindViewById16;
        View viewFindViewById17 = findViewById(2131365043);
        kotlin.jvm.internal.i.e(viewFindViewById17, "findViewById(R.id.message_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131365047), "findViewById(R.id.message_text)");
        View viewFindViewById18 = findViewById(2131364741);
        kotlin.jvm.internal.i.e(viewFindViewById18, "findViewById(R.id.ll_message)");
        this.o = viewFindViewById18;
        View viewFindViewById19 = findViewById(2131363565);
        kotlin.jvm.internal.i.e(viewFindViewById19, "findViewById(R.id.fl_view_find_similar)");
        this.W = (LinearLayout) viewFindViewById19;
        AppCompatTextView appCompatTextViewFindViewById15 = findViewById(2131367384);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById15, "findViewById(R.id.tv_find_similar)");
        this.c0 = appCompatTextViewFindViewById15;
        frameLayout.setOnClickListener(new f(this, 0));
        linearLayout.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 2));
        frameLayout2.setOnClickListener(new w0(this, 1));
        int i = 0;
        viewFindViewById16.setOnClickListener(new j(this, i));
        viewFindViewById18.setOnClickListener(new k(this, i));
        final int i2 = 0;
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        AISkuSKUBottomBarView.k((AISkuSKUBottomBarView) this, view);
                        break;
                    case 1:
                        AmountSummaryDialogFragment.I2((AmountSummaryDialogFragment) this, view);
                        break;
                    default:
                        SkyPasskeyBindActivity.m((SkyPasskeyBindActivity) this, view);
                        break;
                }
            }
        });
        this.w.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.waterfall.a(this, 1));
        final int i3 = 0;
        this.x.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj2 = this;
                switch (i3) {
                    case 0:
                        AISkuSKUBottomBarView.i((AISkuSKUBottomBarView) obj2, view);
                        break;
                    case 1:
                        int i4 = QRCodeImageSearchActivity.ARSCAN_INDEX;
                        QRCodeImageSearchActivity qRCodeImageSearchActivity = (QRCodeImageSearchActivity) obj2;
                        qRCodeImageSearchActivity.onBackPressed();
                        HashMap map = new HashMap();
                        map.put("deviceId", ne.a.c(qRCodeImageSearchActivity.getApplicationContext()));
                        if (qRCodeImageSearchActivity.z == 1) {
                            map.put("cp_st", qRCodeImageSearchActivity.x.g() + InitSecurityBridge.BLANK_STRING);
                        }
                        ge0.b.d(qRCodeImageSearchActivity.getPage(), "QR_CODE_BACK", map);
                        break;
                    default:
                        CPFFragment.J2((CPFFragment) obj2, view);
                        break;
                }
            }
        });
        final int i4 = 0;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        AISkuSKUBottomBarView.f((AISkuSKUBottomBarView) this, view);
                        break;
                    default:
                        SkyLoginOrRegisterFragment.d3((SkyLoginOrRegisterFragment) this, view);
                        break;
                }
            }
        });
        frameLayout4.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.a(this, 2));
        frameLayout5.setOnClickListener(new r0(this, 1));
        e0<Boolean> e0Var = this.c1;
        x context2 = getContext();
        kotlin.jvm.internal.i.d(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        e0Var.f(context2, new u0(this, 1));
        this.fusionCallback = kotlin.f.b(new kv1.a<AISkuSKUBottomBarView$fusionCallback$2.a>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$fusionCallback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements IShopCartService.IAddonViewListener {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AISkuSKUBottomBarView a;

                public a(AISkuSKUBottomBarView aISkuSKUBottomBarView) {
                    this.a = aISkuSKUBottomBarView;
                }

                public final void onAddView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1375782606")) {
                        iSurgeon.surgeon$dispatch("-1375782606", new Object[]{this, view});
                    } else if (view != null) {
                        AISkuSKUBottomBarView aISkuSKUBottomBarView = this.a;
                        aISkuSKUBottomBarView.T.removeAllViews();
                        aISkuSKUBottomBarView.T.addView(view);
                    }
                }

                public final void onRemoveView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "792210903")) {
                        iSurgeon.surgeon$dispatch("792210903", new Object[]{this, view});
                    } else if (view != null) {
                        this.a.T.removeView(view);
                    }
                }
            }

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m802invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1054665771") ? (a) iSurgeon.surgeon$dispatch("1054665771", new Object[]{this}) : new a(this.this$0);
            }
        });
    }

    public static void c(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370467967")) {
            iSurgeon.surgeon$dispatch("-1370467967", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.groupBuyShareClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void d(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527441345")) {
            iSurgeon.surgeon$dispatch("527441345", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.storeClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void e(AISkuSKUBottomBarView aISkuSKUBottomBarView, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "645945786")) {
            iSurgeon.surgeon$dispatch("645945786", new Object[]{aISkuSKUBottomBarView, bool});
            return;
        }
        try {
            kotlin.jvm.internal.i.e(bool, "value");
            boolean zBooleanValue = bool.booleanValue();
            ViewFlipper viewFlipper = aISkuSKUBottomBarView.S;
            FrameLayout frameLayout = aISkuSKUBottomBarView.T;
            if (zBooleanValue) {
                frameLayout.setVisibility(0);
                viewFlipper.setVisibility(8);
                if (frameLayout.getChildCount() <= 0) {
                    aISkuSKUBottomBarView.s();
                }
            } else {
                viewFlipper.setVisibility(0);
                frameLayout.setVisibility(8);
                frameLayout.removeAllViews();
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void f(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535205315")) {
            iSurgeon.surgeon$dispatch("1535205315", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.groupBuyNormalClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void g(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683584930")) {
            iSurgeon.surgeon$dispatch("-1683584930", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.plusQuantityClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final AISkuSKUBottomBarView$fusionCallback$2.a getFusionCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-644327947") ? (AISkuSKUBottomBarView$fusionCallback$2.a) iSurgeon.surgeon$dispatch("-644327947", new Object[]{this}) : (AISkuSKUBottomBarView$fusionCallback$2.a) this.fusionCallback.getValue();
    }

    public static void h(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264140641")) {
            iSurgeon.surgeon$dispatch("264140641", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        kv1.a<kotlin.l> aVar = aISkuSKUBottomBarView.findSimilarBtnClickFunc;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static void i(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988937923")) {
            iSurgeon.surgeon$dispatch("-988937923", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.minusQuantityClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1, kv1.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void j(final e eVar, final AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185622979")) {
            iSurgeon.surgeon$dispatch("185622979", new Object[]{eVar, aISkuSKUBottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuSKUBottomBarView, "this$0");
        AISkuBottomBarButtons.ExtraMap extraMapG = eVar.f().g();
        if (extraMapG == null || !extraMapG.needLogIn) {
            Nav.d(aISkuSKUBottomBarView.getContext()).z(eVar.f().a());
            return;
        }
        ?? r8 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$bindJumpUrlBtnClick$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m801invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m801invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1719232289")) {
                    iSurgeon2.surgeon$dispatch("-1719232289", new Object[]{this});
                } else {
                    Nav.d(this.this$0.getContext()).z(eVar.f().a());
                }
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1760213206")) {
            iSurgeon2.surgeon$dispatch("1760213206", new Object[]{aISkuSKUBottomBarView, r8});
            return;
        }
        if (j61.a.b().k()) {
            try {
                Result.constructor-impl(r8.invoke());
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        AppCompatActivity context = aISkuSKUBottomBarView.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
        if (appCompatActivity == null) {
            return;
        }
        bg0.a.c(appCompatActivity, androidx.appcompat.widget.k.b("scene", "detail_buy_now"), new n(appCompatActivity, r8));
    }

    public static void k(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916735359")) {
            iSurgeon.surgeon$dispatch("1916735359", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.ribbonClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void l(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065114974")) {
            iSurgeon.surgeon$dispatch("-2065114974", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.groupBuyClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void m(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861852669")) {
            iSurgeon.surgeon$dispatch("-861852669", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.buyNowClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void o(final AISkuSKUBottomBarView aISkuSKUBottomBarView, final View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441104230")) {
            iSurgeon.surgeon$dispatch("-1441104230", new Object[]{aISkuSKUBottomBarView, view});
        } else {
            com.aliexpress.android.moduleaisku.util.f.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$setPlusAndMinusBtnVisibility$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m803invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m803invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-676703653")) {
                        iSurgeon2.surgeon$dispatch("-676703653", new Object[]{this});
                        return;
                    }
                    View.OnClickListener addToCartClick = this.this$0.getAddToCartClick();
                    if (addToCartClick != null) {
                        addToCartClick.onClick(view);
                    }
                }
            });
        }
    }

    public static void p(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167205662")) {
            iSurgeon.surgeon$dispatch("-167205662", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.remindMeClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static void q(final AISkuSKUBottomBarView aISkuSKUBottomBarView, final View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1556499676")) {
            iSurgeon.surgeon$dispatch("-1556499676", new Object[]{aISkuSKUBottomBarView, view});
        } else {
            com.aliexpress.android.moduleaisku.util.f.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$3$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m800invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m800invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1105681015")) {
                        iSurgeon2.surgeon$dispatch("-1105681015", new Object[]{this});
                        return;
                    }
                    View.OnClickListener addToCartClick = this.this$0.getAddToCartClick();
                    if (addToCartClick != null) {
                        addToCartClick.onClick(view);
                    }
                }
            });
        }
    }

    public static void r(AISkuSKUBottomBarView aISkuSKUBottomBarView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222088352")) {
            iSurgeon.surgeon$dispatch("1222088352", new Object[]{aISkuSKUBottomBarView, view});
            return;
        }
        View.OnClickListener onClickListener = aISkuSKUBottomBarView.messageClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static /* synthetic */ void setAddCartBtnText$default(AISkuSKUBottomBarView aISkuSKUBottomBarView, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = CommonSearchBar.FOREGROUND_LIGHT;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        aISkuSKUBottomBarView.setAddCartBtnText(str, str2, str3, str4, str5);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setBuyNowBtnMargin(ProductUltronDetail productDetail) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969405123")) {
            iSurgeon.surgeon$dispatch("-969405123", new Object[]{this, productDetail});
            return;
        }
        com.aliexpress.android.moduleaisku.util.n nVar = com.aliexpress.android.moduleaisku.util.n.a;
        if (!nVar.a(productDetail) && !nVar.e(productDetail)) {
            z = false;
        }
        boolean zD = nVar.d(productDetail);
        LinearLayout linearLayout = this.z;
        if (zD || nVar.c(productDetail) || nVar.b(productDetail) || z) {
            ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = linearLayout != null ? linearLayout.getLayoutParams() : null;
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
            }
        }
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setBuyNowBtnMarginV2(String buttonArrangement) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925071091")) {
            iSurgeon.surgeon$dispatch("1925071091", new Object[]{this, buttonArrangement});
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(buttonArrangement, "splited");
        FrameLayout frameLayout = this.C;
        FrameLayout frameLayout2 = this.F;
        LinearLayout linearLayout = this.z;
        if (!zA || z.a.d()) {
            ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
            }
            ViewGroup.LayoutParams layoutParams2 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
            }
            ViewGroup.LayoutParams layoutParams3 = frameLayout != null ? frameLayout.getLayoutParams() : null;
            marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
            }
        } else {
            ViewGroup.LayoutParams layoutParams4 = linearLayout != null ? linearLayout.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            }
            ViewGroup.LayoutParams layoutParams5 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            }
            ViewGroup.LayoutParams layoutParams6 = frameLayout != null ? frameLayout.getLayoutParams() : null;
            marginLayoutParams = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            }
        }
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
        if (frameLayout2 != null) {
            frameLayout2.requestLayout();
        }
        if (frameLayout != null) {
            frameLayout.requestLayout();
        }
    }

    private final void setBuyNowTips(a buyNowBtnItem) {
        AISkuBottomBarButtons.ExtraMap extraMapG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599757883")) {
            iSurgeon.surgeon$dispatch("1599757883", new Object[]{this, buyNowBtnItem});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-104729802");
        TextView textView = this.R;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-104729802", new Object[]{this});
        } else {
            textView.setVisibility(8);
            textView.setSelected(false);
        }
        String str = (buyNowBtnItem == null || (extraMapG = buyNowBtnItem.g()) == null) ? null : extraMapG.slideText;
        if (str != null) {
            textView.setText(HtmlSpannable.a.d(textView, str));
            textView.setVisibility(0);
            textView.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPlusAndMinusBtnVisibility$lambda-20, reason: not valid java name */
    public static final void m799setPlusAndMinusBtnVisibility$lambda20(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983337426")) {
            iSurgeon.surgeon$dispatch("-983337426", new Object[]{view});
        }
    }

    public static /* synthetic */ void setupBottomTipsFlipper$default(AISkuSKUBottomBarView aISkuSKUBottomBarView, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        aISkuSKUBottomBarView.setupBottomTipsFlipper(list, str);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f9 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:49:0x00ec, B:51:0x00f2, B:55:0x00fd, B:54:0x00f9), top: B:114:0x00ec }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void setupBtn$default(AISkuSKUBottomBarView aISkuSKUBottomBarView, a aVar, AppCompatTextView appCompatTextView, View view, AppCompatTextView appCompatTextView2, RemoteImageView remoteImageView, int i, Object obj) {
        String str;
        String str2;
        kotlin.l lVar;
        int iJ;
        kotlin.l lVar2 = null;
        if ((i & 8) != 0) {
            appCompatTextView2 = null;
        }
        if ((i & 16) != 0) {
            remoteImageView = null;
        }
        aISkuSKUBottomBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816264592")) {
            iSurgeon.surgeon$dispatch("1816264592", new Object[]{aISkuSKUBottomBarView, aVar, appCompatTextView, view, appCompatTextView2, remoteImageView});
            return;
        }
        aISkuSKUBottomBarView.x(view, aVar.h());
        view.setEnabled(aVar.f());
        if (aVar.e() != null) {
            try {
                view.setBackground(aVar.e());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        } else if (aVar.b() != -1) {
            try {
                view.setBackgroundResource(aVar.b());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            String strC = aVar.c();
            if (strC != null && (!kotlin.text.w.E(strC))) {
                try {
                    Drawable background = view.getBackground();
                    if (background != null) {
                        p1.a.b.g(p1.a.d(background), Color.parseColor(aVar.c()));
                        view.setBackground(background);
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
        }
        String strK = aVar.k();
        if (strK == null || strK.length() <= 0) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setEnabled(aVar.f());
            if (aVar.d()) {
                if (aVar.f()) {
                    view.setAlpha(1.0f);
                } else {
                    view.setAlpha(0.3f);
                }
            }
            appCompatTextView.setText(aVar.k());
            if (aVar.l() != Integer.MAX_VALUE) {
                if (appCompatTextView2 != null) {
                    try {
                        if (aVar.j() != Integer.MAX_VALUE) {
                            iJ = aVar.j();
                        } else {
                            iJ = aVar.l();
                        }
                        appCompatTextView.setTextColor(iJ);
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th4) {
                        Result.constructor-impl(kotlin.g.a(th4));
                    }
                } else {
                    iJ = aVar.l();
                    appCompatTextView.setTextColor(iJ);
                    Result.constructor-impl(kotlin.l.a);
                }
            }
            try {
                v7.a.a aVar2 = v7.a.c;
                Context context = aISkuSKUBottomBarView.getContext();
                kotlin.jvm.internal.i.e(context, "context");
                aVar2.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB != null) {
                    appCompatTextView.setTypeface(typefaceB);
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th5) {
                Result.constructor-impl(kotlin.g.a(th5));
            }
            appCompatTextView.setVisibility(0);
        }
        AISkuBottomBarButtons.ExtraMap extraMapG = aVar.g();
        if (extraMapG != null && (str2 = extraMapG.displayPrice) != null && str2.length() > 0) {
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(aVar.g().displayPrice);
            }
            if (aVar.l() != Integer.MAX_VALUE) {
                if (appCompatTextView2 != null) {
                    try {
                        appCompatTextView2.setTextColor(aVar.l());
                        lVar2 = kotlin.l.a;
                    } catch (Throwable th6) {
                        Result.constructor-impl(kotlin.g.a(th6));
                    }
                }
                Result.constructor-impl(lVar2);
            }
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(0);
            }
        } else if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(8);
        }
        AISkuBottomBarButtons.ExtraMap extraMapG2 = aVar.g();
        if (extraMapG2 == null || (str = extraMapG2.shareIcon) == null || str.length() <= 0) {
            if (remoteImageView == null) {
                return;
            }
            remoteImageView.setVisibility(8);
        } else {
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            if (remoteImageView != null) {
                remoteImageView.load(aVar.g().shareIcon);
            }
        }
    }

    private final void setupCoinView(e uiState) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165804296")) {
            iSurgeon.surgeon$dispatch("165804296", new Object[]{this, uiState});
            return;
        }
        try {
            boolean zK = uiState.k();
            AppCompatImageView appCompatImageView = this.Q;
            if (zK) {
                appCompatImageView.setVisibility(0);
                AnimationDrawable animationDrawable = (AnimationDrawable) appCompatImageView.getDrawable();
                if (animationDrawable != null) {
                    animationDrawable.stop();
                }
                if (animationDrawable != null) {
                    animationDrawable.start();
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
            } else {
                appCompatImageView.setVisibility(8);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupRibbonView(e uiState) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784607155")) {
            iSurgeon.surgeon$dispatch("-784607155", new Object[]{this, uiState});
            return;
        }
        ProductUltronDetail.RibbonInfo ribbonInfoI = uiState.i();
        AppCompatTextView appCompatTextView = this.P;
        if (ribbonInfoI == null || (str = ribbonInfoI.text) == null || !(!kotlin.text.w.E(str)) || this.mTvStockInfo.getVisibility() == 0) {
            appCompatTextView.setVisibility(8);
            return;
        }
        ProductUltronDetail.RibbonInfo ribbonInfoI2 = uiState.i();
        appCompatTextView.setVisibility(0);
        appCompatTextView.setText(ribbonInfoI2.text);
        try {
            appCompatTextView.setTextColor(Color.parseColor(ribbonInfoI2.textColor));
            appCompatTextView.setBackgroundColor(Color.parseColor(ribbonInfoI2.backgroundColor));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        if (TextUtils.isEmpty(ribbonInfoI2.url)) {
            return;
        }
        Resources resources = getResources();
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.a.a;
        Drawable drawableA = androidx.core.content.res.a.a.a(resources, 2131231045, theme);
        if (drawableA != null) {
            drawableA.setBounds(0, 0, getResources().getDimensionPixelSize(2131166604), getResources().getDimensionPixelSize(2131166616));
        }
        appCompatTextView.setCompoundDrawables((Drawable) null, (Drawable) null, drawableA, (Drawable) null);
    }

    @Nullable
    public final View.OnClickListener getAddToCartClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "973772628") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("973772628", new Object[]{this}) : this.addToCartClick;
    }

    @Nullable
    public final View.OnClickListener getBuyNowClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1141811708") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("-1141811708", new Object[]{this}) : this.buyNowClick;
    }

    @Nullable
    public final kv1.a<kotlin.l> getFindSimilarBtnClickFunc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2102376332") ? (kv1.a) iSurgeon.surgeon$dispatch("2102376332", new Object[]{this}) : this.findSimilarBtnClickFunc;
    }

    @Nullable
    public final View.OnClickListener getGroupBuyClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284773595") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("1284773595", new Object[]{this}) : this.groupBuyClick;
    }

    @Nullable
    public final View.OnClickListener getGroupBuyNormalClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831785118") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("-831785118", new Object[]{this}) : this.groupBuyNormalClick;
    }

    @Nullable
    public final View.OnClickListener getGroupBuyShareClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "181445552") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("181445552", new Object[]{this}) : this.groupBuyShareClick;
    }

    @NotNull
    public final AppCompatTextView getMTvStockInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1100362519") ? (AppCompatTextView) iSurgeon.surgeon$dispatch("1100362519", new Object[]{this}) : this.mTvStockInfo;
    }

    @Nullable
    public final View.OnClickListener getMessageClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1865648607") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("1865648607", new Object[]{this}) : this.messageClick;
    }

    @Nullable
    public final View.OnClickListener getMinusQuantityClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822662771") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("1822662771", new Object[]{this}) : this.minusQuantityClick;
    }

    @Nullable
    public final View.OnClickListener getPlusQuantityClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-812860647") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("-812860647", new Object[]{this}) : this.plusQuantityClick;
    }

    @Nullable
    public final View.OnClickListener getRemindMeClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2012214609") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("2012214609", new Object[]{this}) : this.remindMeClick;
    }

    @Nullable
    public final View.OnClickListener getRibbonClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845561066") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("845561066", new Object[]{this}) : this.ribbonClick;
    }

    @Nullable
    public final View.OnClickListener getStoreClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833371463") ? (View.OnClickListener) iSurgeon.surgeon$dispatch("-833371463", new Object[]{this}) : this.storeClick;
    }

    public final void refreshFusionView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580665609")) {
            iSurgeon.surgeon$dispatch("580665609", new Object[]{this});
        } else if (this.T.getChildCount() <= 0) {
            s();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625621251")) {
            iSurgeon.surgeon$dispatch("625621251", new Object[]{this});
            return;
        }
        if (kotlin.jvm.internal.i.a(this.c1.d(), Boolean.FALSE)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("scene", "fusionBar");
            map.put("hostPage", "sku");
            map.put("style", "large");
            ((IShopCartService) com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class)).setAddonProgress(getContext(), map, getFusionCallback());
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void sendExpose() {
        w wVar;
        w wVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821342351")) {
            iSurgeon.surgeon$dispatch("-821342351", new Object[]{this});
            return;
        }
        try {
            if (this.q.getVisibility() == 0 && (wVar2 = this.m) != null) {
                w.a(wVar2, "Page_SKUSelecting_BDG_SKU_AddToCart_Exposure", "skuboard", "addtocart", null, false, 56);
            }
            if (this.z.getVisibility() == 0 && (wVar = this.m) != null) {
                w.a(wVar, "Page_SKUSelecting_BDG_SKU_BuyNow_Exposure", "skuboard", "buynow", null, false, 56);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void setAddCartBtnText(@Nullable String addCartText, @Nullable String skuName, @Nullable String subTitleText, @Nullable String subTitleColor, @Nullable String skuNameIcon) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323358581")) {
            iSurgeon.surgeon$dispatch("323358581", new Object[]{this, addCartText, skuName, subTitleText, subTitleColor, skuNameIcon});
            return;
        }
        if (!TextUtils.isEmpty(addCartText)) {
            this.r.setText(addCartText);
        }
        boolean zIsEmpty = TextUtils.isEmpty(skuName);
        AppCompatTextView appCompatTextView = this.s;
        if (zIsEmpty) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setText(skuName);
            appCompatTextView.setVisibility(0);
        }
        RemoteImageView remoteImageView = this.v;
        remoteImageView.setVisibility(8);
        View view = this.t;
        view.setVisibility(8);
        if (TextUtils.isEmpty(subTitleText) || appCompatTextView.getVisibility() != 8) {
            return;
        }
        view.setVisibility(0);
        AppCompatTextView appCompatTextView2 = this.u;
        appCompatTextView2.setVisibility(0);
        appCompatTextView2.setText(subTitleText);
        try {
            appCompatTextView2.setTextColor(Color.parseColor(subTitleColor));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            appCompatTextView2.setTextColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
        }
        if (TextUtils.isEmpty(skuNameIcon)) {
            return;
        }
        remoteImageView.setVisibility(0);
        remoteImageView.load(skuNameIcon);
    }

    public final void setAddCartLoadingViewVisibility(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421738629")) {
            iSurgeon.surgeon$dispatch("-421738629", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        FrameLayout frameLayout = this.q;
        LinearLayout linearLayout = this.p;
        ProgressBar progressBar = this.y;
        try {
            if (show) {
                progressBar.getIndeterminateDrawable().setColorFilter(this.r.getCurrentTextColor(), PorterDuff.Mode.SRC_IN);
                progressBar.setVisibility(0);
                linearLayout.setVisibility(8);
                frameLayout.setClickable(false);
            } else {
                progressBar.setVisibility(8);
                linearLayout.setVisibility(0);
                frameLayout.setClickable(true);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void setAddToCartClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322211514")) {
            iSurgeon.surgeon$dispatch("1322211514", new Object[]{this, onClickListener});
        } else {
            this.addToCartClick = onClickListener;
        }
    }

    public final void setBuyNowClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072934258")) {
            iSurgeon.surgeon$dispatch("1072934258", new Object[]{this, onClickListener});
        } else {
            this.buyNowClick = onClickListener;
        }
    }

    public final void setFindSimilarBtnClickFunc(@Nullable kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617694716")) {
            iSurgeon.surgeon$dispatch("-1617694716", new Object[]{this, aVar});
        } else {
            this.findSimilarBtnClickFunc = aVar;
        }
    }

    public final void setGroupBuyClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691291525")) {
            iSurgeon.surgeon$dispatch("-691291525", new Object[]{this, onClickListener});
        } else {
            this.groupBuyClick = onClickListener;
        }
    }

    public final void setGroupBuyNormalClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630305324")) {
            iSurgeon.surgeon$dispatch("-1630305324", new Object[]{this, onClickListener});
        } else {
            this.groupBuyNormalClick = onClickListener;
        }
    }

    public final void setGroupBuyShareClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868329438")) {
            iSurgeon.surgeon$dispatch("1868329438", new Object[]{this, onClickListener});
        } else {
            this.groupBuyShareClick = onClickListener;
        }
    }

    public final void setMessageClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838221967")) {
            iSurgeon.surgeon$dispatch("1838221967", new Object[]{this, onClickListener});
        } else {
            this.messageClick = onClickListener;
        }
    }

    public final void setMinusQuantityClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206455675")) {
            iSurgeon.surgeon$dispatch("1206455675", new Object[]{this, onClickListener});
        } else {
            this.minusQuantityClick = onClickListener;
        }
    }

    public final void setPlusAndMinusBtnVisibility(boolean show) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762889744")) {
            iSurgeon.surgeon$dispatch("762889744", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        FrameLayout frameLayout = this.q;
        AEIconFontView aEIconFontView = this.x;
        AEIconFontView aEIconFontView2 = this.w;
        if (show) {
            aEIconFontView2.setVisibility(0);
            aEIconFontView.setVisibility(0);
            frameLayout.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.b(i));
        } else {
            aEIconFontView2.setVisibility(8);
            aEIconFontView.setVisibility(8);
            frameLayout.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.c(this, i));
        }
    }

    public final void setPlusQuantityClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347784189")) {
            iSurgeon.surgeon$dispatch("347784189", new Object[]{this, onClickListener});
        } else {
            this.plusQuantityClick = onClickListener;
        }
    }

    public final void setRemindMeClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384543429")) {
            iSurgeon.surgeon$dispatch("384543429", new Object[]{this, onClickListener});
        } else {
            this.remindMeClick = onClickListener;
        }
    }

    public final void setRibbonClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743019188")) {
            iSurgeon.surgeon$dispatch("-1743019188", new Object[]{this, onClickListener});
        } else {
            this.ribbonClick = onClickListener;
        }
    }

    public final void setState(@NotNull e uiState, @Nullable ProductUltronDetail productDetail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898929716")) {
            iSurgeon.surgeon$dispatch("-898929716", new Object[]{this, uiState, productDetail});
            return;
        }
        kotlin.jvm.internal.i.f(uiState, "uiState");
        x(this.o, uiState.g().h());
        x(this.n, uiState.l().h());
        setupBtn$default(this, uiState.a(), this.r, this.q, null, null, 24, null);
        setupBtn$default(this, uiState.b(), this.A, this.z, null, null, 24, null);
        t(uiState.b());
        setBuyNowBtnMargin(productDetail);
        setupBtn$default(this, uiState.h(), this.O, this.N, null, null, 24, null);
        setupBtn$default(this, uiState.f(), this.D, this.C, null, null, 24, null);
        u(uiState);
        setupRibbonView(uiState);
        setupCoinView(uiState);
        sendExpose();
    }

    public final void setStateV2(@NotNull e uiState, @Nullable String buttonArrangement, boolean fusionStyle) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062365786")) {
            iSurgeon.surgeon$dispatch("2062365786", new Object[]{this, uiState, buttonArrangement, Boolean.valueOf(fusionStyle)});
            return;
        }
        kotlin.jvm.internal.i.f(uiState, "uiState");
        this.c1.m(Boolean.valueOf(fusionStyle));
        x(this.o, uiState.g().h());
        x(this.n, uiState.l().h());
        setupBtn$default(this, uiState.a(), this.r, this.q, null, null, 24, null);
        setupBtn$default(this, uiState.b(), this.A, this.z, null, null, 24, null);
        t(uiState.b());
        setBuyNowTips(uiState.b());
        setBuyNowBtnMarginV2(buttonArrangement);
        setupBtn$default(this, uiState.h(), this.O, this.N, null, null, 24, null);
        setupBtn$default(this, uiState.e(), this.H, this.E, this.G, null, 16, null);
        setupBtn$default(this, uiState.d(), this.J, this.F, this.I, null, 16, null);
        setupBtn$default(this, uiState.j(), this.L, this.K, null, this.M, 8, null);
        setupBtn$default(this, uiState.f(), this.D, this.C, null, null, 24, null);
        u(uiState);
        setupBtn$default(this, uiState.c(), this.c0, this.W, null, null, 24, null);
        this.W.setOnClickListener(new h(this, i));
        setupRibbonView(uiState);
        setupCoinView(uiState);
        sendExpose();
    }

    public final void setStoreClick(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117926901")) {
            iSurgeon.surgeon$dispatch("2117926901", new Object[]{this, onClickListener});
        } else {
            this.storeClick = onClickListener;
        }
    }

    public final void setTracker(@Nullable w skuTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1298572165")) {
            iSurgeon.surgeon$dispatch("-1298572165", new Object[]{this, skuTracker});
        } else {
            this.m = skuTracker;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setupBottomTipsFlipper(@Nullable List<String> textList, @Nullable String bgColor) {
        ViewFlipper viewFlipper = this.S;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69803144")) {
            iSurgeon.surgeon$dispatch("69803144", new Object[]{this, textList, bgColor});
            return;
        }
        if (kotlin.jvm.internal.i.a(this.c1.d(), Boolean.TRUE)) {
            return;
        }
        try {
            Drawable background = viewFlipper.getBackground();
            LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
            Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(2131366359) : null;
            GradientDrawable gradientDrawable = drawableFindDrawableByLayerId instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId : null;
            if (bgColor == null || bgColor.length() <= 0) {
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(-1);
                }
            } else if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(bgColor));
            }
            if (textList == null || !(!textList.isEmpty())) {
                viewFlipper.setVisibility(8);
            } else {
                viewFlipper.removeAllViews();
                for (String str : textList) {
                    if (!TextUtils.isEmpty(str)) {
                        View viewInflate = LayoutInflater.from(getContext()).inflate(2131558745, (ViewGroup) viewFlipper, false);
                        DraweeTextView draweeTextView = (DraweeTextView) viewInflate.findViewById(2131367844);
                        kotlin.jvm.internal.i.e(draweeTextView, "richText");
                        draweeTextView.setText(v(str, draweeTextView));
                        viewFlipper.addView(viewInflate);
                    }
                }
                viewFlipper.setAutoStart(false);
                if (viewFlipper.getChildCount() > 1) {
                    viewFlipper.setFlipInterval(SecExceptionCode.SEC_ERROR_ORANGE);
                    viewFlipper.startFlipping();
                } else {
                    viewFlipper.stopFlipping();
                }
                viewFlipper.setVisibility(0);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void t(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102619600")) {
            iSurgeon.surgeon$dispatch("-2102619600", new Object[]{this, aVar});
            return;
        }
        String strI = aVar.i();
        int i = (!aVar.h() || strI == null || strI.length() == 0) ? 8 : 0;
        AppCompatTextView appCompatTextView = this.B;
        appCompatTextView.setVisibility(i);
        appCompatTextView.setText(strI);
        if (aVar.j() != Integer.MAX_VALUE) {
            appCompatTextView.setTextColor(aVar.j());
        } else if (aVar.l() != Integer.MAX_VALUE) {
            appCompatTextView.setTextColor(aVar.l());
        } else {
            appCompatTextView.setTextColor(-1);
        }
    }

    public final void u(final e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764940133")) {
            iSurgeon.surgeon$dispatch("764940133", new Object[]{this, eVar});
        } else {
            if (kotlin.jvm.internal.i.a(eVar.f(), o.a.f())) {
                return;
            }
            this.C.setOnClickListener(new View.OnClickListener(this) { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.i
                public final /* synthetic */ AISkuSKUBottomBarView b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AISkuSKUBottomBarView.j(eVar, this.b, view);
                }
            });
        }
    }

    public final void updateAddedCountText(int count, @Nullable ProductUltronDetail productDetail) {
        String str;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090971037")) {
            iSurgeon.surgeon$dispatch("-1090971037", new Object[]{this, Integer.valueOf(count), productDetail});
            return;
        }
        if (productDetail == null || (map = productDetail.i18n) == null || (str = (String) map.get("Added@Add_to_cart")) == null) {
            str = "Added";
        }
        this.r.setText(str + " (" + count + ')');
    }

    public final void updateAddedCountTextV2(int count, @Nullable String addToCartText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510187503")) {
            iSurgeon.surgeon$dispatch("-510187503", new Object[]{this, Integer.valueOf(count), addToCartText});
            return;
        }
        if (addToCartText == null) {
            addToCartText = "Added";
        }
        this.r.setText(addToCartText + " (" + count + ')');
    }

    public final void updatePrice4GroupBuyBtn(@Nullable String normalPrice, @Nullable String groupBuyPrice) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453505920")) {
            iSurgeon.surgeon$dispatch("-453505920", new Object[]{this, normalPrice, groupBuyPrice});
            return;
        }
        if (!TextUtils.isEmpty(normalPrice)) {
            this.G.setText(normalPrice);
        }
        if (TextUtils.isEmpty(groupBuyPrice)) {
            return;
        }
        this.I.setText(groupBuyPrice);
    }

    public final SpannableStringBuilder v(String str, DraweeTextView draweeTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199263185")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-1199263185", new Object[]{this, str, draweeTextView});
        }
        try {
            if (str == null) {
                return new SpannableStringBuilder();
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str));
            ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
            kotlin.jvm.internal.i.e(imageSpanArr, "images");
            for (ImageSpan imageSpan : imageSpanArr) {
                kotlin.jvm.internal.i.c(imageSpan);
                w(spannableStringBuilder, imageSpan, draweeTextView.getLineHeight(), draweeTextView.getLineHeight());
            }
            return spannableStringBuilder;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return new SpannableStringBuilder();
        }
    }

    public final void w(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322796903")) {
            iSurgeon.surgeon$dispatch("322796903", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            spannableStringBuilder.setSpan(new com.aliexpress.android.moduleaisku.ui.component.b(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
            spannableStringBuilder.removeSpan(imageSpan);
        }
    }

    public final void x(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711955463")) {
            iSurgeon.surgeon$dispatch("-711955463", new Object[]{this, Boolean.valueOf(z), view});
        } else {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuSKUBottomBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Object obj;
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.c1 = new e0<>();
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        LayoutInflater.from(getContext()).inflate(2131558713, (ViewGroup) this, true);
        setBackgroundColor(-1);
        View viewFindViewById = findViewById(2131364572);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_add_to_cart_content)");
        this.p = (LinearLayout) viewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131366991);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_addToCart)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367944);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_sku_name)");
        this.s = appCompatTextViewFindViewById2;
        View viewFindViewById2 = findViewById(2131364876);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.ll_sub_title)");
        this.t = viewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById3 = findViewById(2131366578);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById3, "findViewById(R.id.sub_title)");
        this.u = appCompatTextViewFindViewById3;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131366579);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.sub_title_icon)");
        this.v = remoteImageViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131363846);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "findViewById(R.id.ic_plus_quantity)");
        this.w = aEIconFontViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById2 = findViewById(2131363844);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById2, "findViewById(R.id.ic_minus_quantity)");
        this.x = aEIconFontViewFindViewById2;
        View viewFindViewById3 = findViewById(2131365341);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.pb_add_cart_loading)");
        this.y = (ProgressBar) viewFindViewById3;
        AppCompatTextView appCompatTextViewFindViewById4 = findViewById(2131367139);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById4, "findViewById(R.id.tv_buynow)");
        this.A = appCompatTextViewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById5 = findViewById(2131367140);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById5, "findViewById(R.id.tv_buynow_subtitle)");
        this.B = appCompatTextViewFindViewById5;
        AppCompatTextView appCompatTextViewFindViewById6 = findViewById(2131367830);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById6, "findViewById(R.id.tv_remindme)");
        this.O = appCompatTextViewFindViewById6;
        View viewFindViewById4 = findViewById(2131362587);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.buy_now_tips)");
        this.R = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById7 = findViewById(2131367849);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById7, "findViewById(R.id.tv_robin)");
        this.P = appCompatTextViewFindViewById7;
        AppCompatImageView appCompatImageViewFindViewById = findViewById(2131364404);
        kotlin.jvm.internal.i.e(appCompatImageViewFindViewById, "findViewById(R.id.iv_shopcart_coin)");
        AppCompatImageView appCompatImageView = appCompatImageViewFindViewById;
        this.Q = appCompatImageView;
        try {
            appCompatImageView.setImageResource(2131231028);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            this.Q.setImageResource(2131231744);
        }
        View viewFindViewById5 = findViewById(2131363558);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.fl_tip_dx_container)");
        AppCompatTextView appCompatTextViewFindViewById8 = findViewById(2131368009);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById8, "findViewById(R.id.tv_stock_info)");
        this.mTvStockInfo = appCompatTextViewFindViewById8;
        View viewFindViewById6 = findViewById(2131368282);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.vf_segment_container)");
        this.S = (ViewFlipper) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131365204);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.new_fusion_container)");
        this.T = (FrameLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131368298);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.view_add_to_cart)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById8;
        this.q = frameLayout;
        View viewFindViewById9 = findViewById(2131368323);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.view_buynow)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById9;
        this.z = linearLayout;
        View viewFindViewById10 = findViewById(2131368447);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.view_remindMe)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById10;
        this.N = frameLayout2;
        View viewFindViewById11 = findViewById(2131368371);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.view_group_buy_normal)");
        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById11;
        this.E = frameLayout3;
        View viewFindViewById12 = findViewById(2131368370);
        kotlin.jvm.internal.i.e(viewFindViewById12, "findViewById(R.id.view_group_buy)");
        FrameLayout frameLayout4 = (FrameLayout) viewFindViewById12;
        this.F = frameLayout4;
        AppCompatTextView appCompatTextViewFindViewById9 = findViewById(2131367428);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById9, "findViewById(R.id.tv_gb_normal_price)");
        this.G = appCompatTextViewFindViewById9;
        AppCompatTextView appCompatTextViewFindViewById10 = findViewById(2131367431);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById10, "findViewById(R.id.tv_gb_normal_tips)");
        this.H = appCompatTextViewFindViewById10;
        AppCompatTextView appCompatTextViewFindViewById11 = findViewById(2131367445);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById11, "findViewById(R.id.tv_group_buy_price)");
        this.I = appCompatTextViewFindViewById11;
        AppCompatTextView appCompatTextViewFindViewById12 = findViewById(2131367446);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById12, "findViewById(R.id.tv_group_buy_tips)");
        this.J = appCompatTextViewFindViewById12;
        View viewFindViewById13 = findViewById(2131368459);
        kotlin.jvm.internal.i.e(viewFindViewById13, "findViewById(R.id.view_share)");
        FrameLayout frameLayout5 = (FrameLayout) viewFindViewById13;
        this.K = frameLayout5;
        AppCompatTextView appCompatTextViewFindViewById13 = findViewById(2131367902);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById13, "findViewById(R.id.tv_share)");
        this.L = appCompatTextViewFindViewById13;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364396);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_share_icon)");
        this.M = remoteImageViewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById14 = findViewById(2131367511);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById14, "findViewById(R.id.tv_jump_url)");
        this.D = appCompatTextViewFindViewById14;
        View viewFindViewById14 = findViewById(2131363566);
        kotlin.jvm.internal.i.e(viewFindViewById14, "findViewById(R.id.fl_view_jump_url)");
        this.C = (FrameLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(2131366562);
        kotlin.jvm.internal.i.e(viewFindViewById15, "findViewById(R.id.store_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131366564), "findViewById(R.id.store_text)");
        View viewFindViewById16 = findViewById(2131364873);
        kotlin.jvm.internal.i.e(viewFindViewById16, "findViewById(R.id.ll_store_1)");
        this.n = viewFindViewById16;
        View viewFindViewById17 = findViewById(2131365043);
        kotlin.jvm.internal.i.e(viewFindViewById17, "findViewById(R.id.message_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131365047), "findViewById(R.id.message_text)");
        View viewFindViewById18 = findViewById(2131364741);
        kotlin.jvm.internal.i.e(viewFindViewById18, "findViewById(R.id.ll_message)");
        this.o = viewFindViewById18;
        View viewFindViewById19 = findViewById(2131363565);
        kotlin.jvm.internal.i.e(viewFindViewById19, "findViewById(R.id.fl_view_find_similar)");
        this.W = (LinearLayout) viewFindViewById19;
        AppCompatTextView appCompatTextViewFindViewById15 = findViewById(2131367384);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById15, "findViewById(R.id.tv_find_similar)");
        this.c0 = appCompatTextViewFindViewById15;
        frameLayout.setOnClickListener(new f(this, 0));
        linearLayout.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 2));
        frameLayout2.setOnClickListener(new w0(this, 1));
        int i = 0;
        viewFindViewById16.setOnClickListener(new j(this, i));
        viewFindViewById18.setOnClickListener(new k(this, i));
        final int i2 = 0;
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        AISkuSKUBottomBarView.k((AISkuSKUBottomBarView) this, view);
                        break;
                    case 1:
                        AmountSummaryDialogFragment.I2((AmountSummaryDialogFragment) this, view);
                        break;
                    default:
                        SkyPasskeyBindActivity.m((SkyPasskeyBindActivity) this, view);
                        break;
                }
            }
        });
        this.w.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.waterfall.a(this, 1));
        final int i3 = 0;
        this.x.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj2 = this;
                switch (i3) {
                    case 0:
                        AISkuSKUBottomBarView.i((AISkuSKUBottomBarView) obj2, view);
                        break;
                    case 1:
                        int i4 = QRCodeImageSearchActivity.ARSCAN_INDEX;
                        QRCodeImageSearchActivity qRCodeImageSearchActivity = (QRCodeImageSearchActivity) obj2;
                        qRCodeImageSearchActivity.onBackPressed();
                        HashMap map = new HashMap();
                        map.put("deviceId", ne.a.c(qRCodeImageSearchActivity.getApplicationContext()));
                        if (qRCodeImageSearchActivity.z == 1) {
                            map.put("cp_st", qRCodeImageSearchActivity.x.g() + InitSecurityBridge.BLANK_STRING);
                        }
                        ge0.b.d(qRCodeImageSearchActivity.getPage(), "QR_CODE_BACK", map);
                        break;
                    default:
                        CPFFragment.J2((CPFFragment) obj2, view);
                        break;
                }
            }
        });
        final int i4 = 0;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        AISkuSKUBottomBarView.f((AISkuSKUBottomBarView) this, view);
                        break;
                    default:
                        SkyLoginOrRegisterFragment.d3((SkyLoginOrRegisterFragment) this, view);
                        break;
                }
            }
        });
        frameLayout4.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.a(this, 2));
        frameLayout5.setOnClickListener(new r0(this, 1));
        e0<Boolean> e0Var = this.c1;
        x context2 = getContext();
        kotlin.jvm.internal.i.d(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        e0Var.f(context2, new u0(this, 1));
        this.fusionCallback = kotlin.f.b(new kv1.a<AISkuSKUBottomBarView$fusionCallback$2.a>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$fusionCallback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements IShopCartService.IAddonViewListener {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AISkuSKUBottomBarView a;

                public a(AISkuSKUBottomBarView aISkuSKUBottomBarView) {
                    this.a = aISkuSKUBottomBarView;
                }

                public final void onAddView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1375782606")) {
                        iSurgeon.surgeon$dispatch("-1375782606", new Object[]{this, view});
                    } else if (view != null) {
                        AISkuSKUBottomBarView aISkuSKUBottomBarView = this.a;
                        aISkuSKUBottomBarView.T.removeAllViews();
                        aISkuSKUBottomBarView.T.addView(view);
                    }
                }

                public final void onRemoveView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "792210903")) {
                        iSurgeon.surgeon$dispatch("792210903", new Object[]{this, view});
                    } else if (view != null) {
                        this.a.T.removeView(view);
                    }
                }
            }

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m802invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1054665771") ? (a) iSurgeon.surgeon$dispatch("1054665771", new Object[]{this}) : new a(this.this$0);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuSKUBottomBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Object obj;
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.c1 = new e0<>();
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        LayoutInflater.from(getContext()).inflate(2131558713, (ViewGroup) this, true);
        setBackgroundColor(-1);
        View viewFindViewById = findViewById(2131364572);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_add_to_cart_content)");
        this.p = (LinearLayout) viewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131366991);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_addToCart)");
        this.r = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367944);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_sku_name)");
        this.s = appCompatTextViewFindViewById2;
        View viewFindViewById2 = findViewById(2131364876);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.ll_sub_title)");
        this.t = viewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById3 = findViewById(2131366578);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById3, "findViewById(R.id.sub_title)");
        this.u = appCompatTextViewFindViewById3;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131366579);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.sub_title_icon)");
        this.v = remoteImageViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131363846);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "findViewById(R.id.ic_plus_quantity)");
        this.w = aEIconFontViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById2 = findViewById(2131363844);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById2, "findViewById(R.id.ic_minus_quantity)");
        this.x = aEIconFontViewFindViewById2;
        View viewFindViewById3 = findViewById(2131365341);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.pb_add_cart_loading)");
        this.y = (ProgressBar) viewFindViewById3;
        AppCompatTextView appCompatTextViewFindViewById4 = findViewById(2131367139);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById4, "findViewById(R.id.tv_buynow)");
        this.A = appCompatTextViewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById5 = findViewById(2131367140);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById5, "findViewById(R.id.tv_buynow_subtitle)");
        this.B = appCompatTextViewFindViewById5;
        AppCompatTextView appCompatTextViewFindViewById6 = findViewById(2131367830);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById6, "findViewById(R.id.tv_remindme)");
        this.O = appCompatTextViewFindViewById6;
        View viewFindViewById4 = findViewById(2131362587);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.buy_now_tips)");
        this.R = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById7 = findViewById(2131367849);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById7, "findViewById(R.id.tv_robin)");
        this.P = appCompatTextViewFindViewById7;
        AppCompatImageView appCompatImageViewFindViewById = findViewById(2131364404);
        kotlin.jvm.internal.i.e(appCompatImageViewFindViewById, "findViewById(R.id.iv_shopcart_coin)");
        AppCompatImageView appCompatImageView = appCompatImageViewFindViewById;
        this.Q = appCompatImageView;
        try {
            appCompatImageView.setImageResource(2131231028);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            this.Q.setImageResource(2131231744);
        }
        View viewFindViewById5 = findViewById(2131363558);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.fl_tip_dx_container)");
        AppCompatTextView appCompatTextViewFindViewById8 = findViewById(2131368009);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById8, "findViewById(R.id.tv_stock_info)");
        this.mTvStockInfo = appCompatTextViewFindViewById8;
        View viewFindViewById6 = findViewById(2131368282);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.vf_segment_container)");
        this.S = (ViewFlipper) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131365204);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.new_fusion_container)");
        this.T = (FrameLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131368298);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.view_add_to_cart)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById8;
        this.q = frameLayout;
        View viewFindViewById9 = findViewById(2131368323);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.view_buynow)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById9;
        this.z = linearLayout;
        View viewFindViewById10 = findViewById(2131368447);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.view_remindMe)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById10;
        this.N = frameLayout2;
        View viewFindViewById11 = findViewById(2131368371);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.view_group_buy_normal)");
        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById11;
        this.E = frameLayout3;
        View viewFindViewById12 = findViewById(2131368370);
        kotlin.jvm.internal.i.e(viewFindViewById12, "findViewById(R.id.view_group_buy)");
        FrameLayout frameLayout4 = (FrameLayout) viewFindViewById12;
        this.F = frameLayout4;
        AppCompatTextView appCompatTextViewFindViewById9 = findViewById(2131367428);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById9, "findViewById(R.id.tv_gb_normal_price)");
        this.G = appCompatTextViewFindViewById9;
        AppCompatTextView appCompatTextViewFindViewById10 = findViewById(2131367431);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById10, "findViewById(R.id.tv_gb_normal_tips)");
        this.H = appCompatTextViewFindViewById10;
        AppCompatTextView appCompatTextViewFindViewById11 = findViewById(2131367445);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById11, "findViewById(R.id.tv_group_buy_price)");
        this.I = appCompatTextViewFindViewById11;
        AppCompatTextView appCompatTextViewFindViewById12 = findViewById(2131367446);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById12, "findViewById(R.id.tv_group_buy_tips)");
        this.J = appCompatTextViewFindViewById12;
        View viewFindViewById13 = findViewById(2131368459);
        kotlin.jvm.internal.i.e(viewFindViewById13, "findViewById(R.id.view_share)");
        FrameLayout frameLayout5 = (FrameLayout) viewFindViewById13;
        this.K = frameLayout5;
        AppCompatTextView appCompatTextViewFindViewById13 = findViewById(2131367902);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById13, "findViewById(R.id.tv_share)");
        this.L = appCompatTextViewFindViewById13;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364396);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_share_icon)");
        this.M = remoteImageViewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById14 = findViewById(2131367511);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById14, "findViewById(R.id.tv_jump_url)");
        this.D = appCompatTextViewFindViewById14;
        View viewFindViewById14 = findViewById(2131363566);
        kotlin.jvm.internal.i.e(viewFindViewById14, "findViewById(R.id.fl_view_jump_url)");
        this.C = (FrameLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(2131366562);
        kotlin.jvm.internal.i.e(viewFindViewById15, "findViewById(R.id.store_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131366564), "findViewById(R.id.store_text)");
        View viewFindViewById16 = findViewById(2131364873);
        kotlin.jvm.internal.i.e(viewFindViewById16, "findViewById(R.id.ll_store_1)");
        this.n = viewFindViewById16;
        View viewFindViewById17 = findViewById(2131365043);
        kotlin.jvm.internal.i.e(viewFindViewById17, "findViewById(R.id.message_icon)");
        kotlin.jvm.internal.i.e(findViewById(2131365047), "findViewById(R.id.message_text)");
        View viewFindViewById18 = findViewById(2131364741);
        kotlin.jvm.internal.i.e(viewFindViewById18, "findViewById(R.id.ll_message)");
        this.o = viewFindViewById18;
        View viewFindViewById19 = findViewById(2131363565);
        kotlin.jvm.internal.i.e(viewFindViewById19, "findViewById(R.id.fl_view_find_similar)");
        this.W = (LinearLayout) viewFindViewById19;
        AppCompatTextView appCompatTextViewFindViewById15 = findViewById(2131367384);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById15, "findViewById(R.id.tv_find_similar)");
        this.c0 = appCompatTextViewFindViewById15;
        frameLayout.setOnClickListener(new f(this, 0));
        linearLayout.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 2));
        frameLayout2.setOnClickListener(new w0(this, 1));
        int i2 = 0;
        viewFindViewById16.setOnClickListener(new j(this, i2));
        viewFindViewById18.setOnClickListener(new k(this, i2));
        final int i3 = 0;
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        AISkuSKUBottomBarView.k((AISkuSKUBottomBarView) this, view);
                        break;
                    case 1:
                        AmountSummaryDialogFragment.I2((AmountSummaryDialogFragment) this, view);
                        break;
                    default:
                        SkyPasskeyBindActivity.m((SkyPasskeyBindActivity) this, view);
                        break;
                }
            }
        });
        this.w.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.waterfall.a(this, 1));
        final int i4 = 0;
        this.x.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj2 = this;
                switch (i4) {
                    case 0:
                        AISkuSKUBottomBarView.i((AISkuSKUBottomBarView) obj2, view);
                        break;
                    case 1:
                        int i5 = QRCodeImageSearchActivity.ARSCAN_INDEX;
                        QRCodeImageSearchActivity qRCodeImageSearchActivity = (QRCodeImageSearchActivity) obj2;
                        qRCodeImageSearchActivity.onBackPressed();
                        HashMap map = new HashMap();
                        map.put("deviceId", ne.a.c(qRCodeImageSearchActivity.getApplicationContext()));
                        if (qRCodeImageSearchActivity.z == 1) {
                            map.put("cp_st", qRCodeImageSearchActivity.x.g() + InitSecurityBridge.BLANK_STRING);
                        }
                        ge0.b.d(qRCodeImageSearchActivity.getPage(), "QR_CODE_BACK", map);
                        break;
                    default:
                        CPFFragment.J2((CPFFragment) obj2, view);
                        break;
                }
            }
        });
        final int i5 = 0;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i5) {
                    case 0:
                        AISkuSKUBottomBarView.f((AISkuSKUBottomBarView) this, view);
                        break;
                    default:
                        SkyLoginOrRegisterFragment.d3((SkyLoginOrRegisterFragment) this, view);
                        break;
                }
            }
        });
        frameLayout4.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.a(this, 2));
        frameLayout5.setOnClickListener(new r0(this, 1));
        e0<Boolean> e0Var = this.c1;
        x context2 = getContext();
        kotlin.jvm.internal.i.d(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        e0Var.f(context2, new u0(this, 1));
        this.fusionCallback = kotlin.f.b(new kv1.a<AISkuSKUBottomBarView$fusionCallback$2.a>() { // from class: com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView$fusionCallback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements IShopCartService.IAddonViewListener {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AISkuSKUBottomBarView a;

                public a(AISkuSKUBottomBarView aISkuSKUBottomBarView) {
                    this.a = aISkuSKUBottomBarView;
                }

                public final void onAddView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1375782606")) {
                        iSurgeon.surgeon$dispatch("-1375782606", new Object[]{this, view});
                    } else if (view != null) {
                        AISkuSKUBottomBarView aISkuSKUBottomBarView = this.a;
                        aISkuSKUBottomBarView.T.removeAllViews();
                        aISkuSKUBottomBarView.T.addView(view);
                    }
                }

                public final void onRemoveView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "792210903")) {
                        iSurgeon.surgeon$dispatch("792210903", new Object[]{this, view});
                    } else if (view != null) {
                        this.a.T.removeView(view);
                    }
                }
            }

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m802invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1054665771") ? (a) iSurgeon.surgeon$dispatch("1054665771", new Object[]{this}) : new a(this.this$0);
            }
        });
    }
}
