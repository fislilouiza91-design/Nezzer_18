package com.alibaba.global.payment.ui.widgets;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.payment.ui.pojo.BottomSectionModel;
import com.alibaba.global.payment.ui.pojo.OrderAgreements;
import com.alibaba.global.payment.ui.pojo.OrderInfo;
import com.alibaba.global.payment.ui.pojo.OrderSummaryButton;
import com.alibaba.global.payment.ui.pojo.OrderSummaryItem;
import com.alibaba.global.payment.ui.pojo.OrderSummaryTotal;
import com.alibaba.global.payment.ui.widgets.j0.a;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.status.AdcErrorView;
import com.aliexpress.android.aeaicart.ui.dialog.TaxInfoDialog;
import com.aliexpress.android.aeaicart.ui.floor.CartHeaderComponent;
import com.aliexpress.android.aehome.page.HomeBenefitSheetFragment;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.android.home.base.ShipToConflictDialog;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.VehicleProvider;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSnsFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment;
import com.facebook.internal.WebDialog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0019B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/BottomSectionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/widgets/BottomSectionView$a;", "bottomSectionViewListener", "Lkotlin/l;", "setBottomSectionListener", "(Lcom/alibaba/global/payment/ui/widgets/BottomSectionView$a;)V", CodeInputView.EMPTY_TEXT, "referPageName", "setReferPageName", "(Ljava/lang/String;)V", "Lcom/alibaba/global/payment/ui/pojo/BottomSectionModel;", "bottomSectionModel", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/BottomSectionModel;)V", "PayBtnStyle", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomSectionView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String GOOGLE_PAY = "CARD_GOOGLE_PAY";

    @NotNull
    public static final String NORMAL = "OTHERS";

    @NotNull
    public static final String PAYPAL = "paypal";

    @NotNull
    public static final String VENMO = "VENMO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TextView f11945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ImageView f11946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final GooglePayLayout f11949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final View f11950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final View f11951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public j0 f11952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public a f11953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public BottomSectionModel f11954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f11955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final ImageView f11956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final View f11957m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final RadioButton f11958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final TextView f11959o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Boolean f11960p;

    public interface a {
        void j();

        void o();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomSectionView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(attributeSet, "attrs");
    }

    public static void a(BottomSectionView bottomSectionView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30898079")) {
            iSurgeon.surgeon$dispatch("-30898079", new Object[]{bottomSectionView});
        } else {
            bottomSectionView.f11946b.setImageResource(2131232022);
        }
    }

    public static void b(BottomSectionView bottomSectionView, View view) {
        OrderInfo orderSummary;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246971436")) {
            iSurgeon.surgeon$dispatch("-1246971436", new Object[]{bottomSectionView, view});
            return;
        }
        j0 j0Var = bottomSectionView.f11952h;
        if (j0Var == null || !j0Var.c()) {
            BottomSectionModel bottomSectionModel = bottomSectionView.f11954j;
            if ((bottomSectionModel != null ? bottomSectionModel.getOrderSummary() : null) != null) {
                BottomSectionModel bottomSectionModel2 = bottomSectionView.f11954j;
                List<OrderSummaryItem> list = (bottomSectionModel2 == null || (orderSummary = bottomSectionModel2.getOrderSummary()) == null) ? null : orderSummary.summaryList;
                if (list != null && !list.isEmpty()) {
                    if (bottomSectionView.f11952h == null) {
                        Context context = bottomSectionView.getContext();
                        j0 j0Var2 = new j0();
                        j0Var2.f12364h = j0Var2.new a();
                        j0Var2.f12357a = context;
                        j0Var2.f12358b = bottomSectionView;
                        View viewInflate = LayoutInflater.from(context).inflate(2131560393, (ViewGroup) null);
                        j0Var2.f12359c = viewInflate;
                        viewInflate.setOnClickListener(new i0(j0Var2));
                        j0Var2.f12360d = (FrameLayout) viewInflate.findViewById(2131363487);
                        bottomSectionView.f11952h = j0Var2;
                        j0Var2.e(new u(bottomSectionView));
                    }
                    SummaryInfoLayout summaryInfoLayout = new SummaryInfoLayout(bottomSectionView.getContext());
                    BottomSectionModel bottomSectionModel3 = bottomSectionView.f11954j;
                    summaryInfoLayout.setData(bottomSectionModel3 != null ? bottomSectionModel3.getOrderSummary() : null);
                    summaryInfoLayout.setOnCloseClickListener(new v(bottomSectionView));
                    j0 j0Var3 = bottomSectionView.f11952h;
                    if (j0Var3 != null) {
                        j0Var3.d(summaryInfoLayout);
                    }
                    j0 j0Var4 = bottomSectionView.f11952h;
                    if (j0Var4 != null) {
                        j0Var4.f();
                    }
                    bottomSectionView.f11946b.setImageResource(2131232023);
                    a aVar = bottomSectionView.f11953i;
                    if (aVar != null) {
                        aVar.o();
                        return;
                    }
                    return;
                }
            }
        }
        j0 j0Var5 = bottomSectionView.f11952h;
        if (j0Var5 != null) {
            j0Var5.b();
        }
    }

    public static void c(BottomSectionView bottomSectionView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905493394")) {
            iSurgeon.surgeon$dispatch("1905493394", new Object[]{bottomSectionView, view});
            return;
        }
        a aVar = bottomSectionView.f11953i;
        if (aVar != null) {
            aVar.j();
        }
    }

    public static void d(BottomSectionView bottomSectionView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197594398")) {
            iSurgeon.surgeon$dispatch("-1197594398", new Object[]{bottomSectionView});
            return;
        }
        j0 j0Var = bottomSectionView.f11952h;
        if (j0Var != null) {
            j0Var.b();
        }
    }

    public static void e(BottomSectionView bottomSectionView, OrderAgreements orderAgreements, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653616874")) {
            iSurgeon.surgeon$dispatch("-1653616874", new Object[]{bottomSectionView, orderAgreements, view});
            return;
        }
        bottomSectionView.f11960p = Boolean.valueOf(!bottomSectionView.h());
        bottomSectionView.f11958n.setChecked(bottomSectionView.h());
        bottomSectionView.i();
        com.alibaba.global.payment.sdk.util.q.c(orderAgreements.ut, null, kotlin.collections.i0.k(new Pair[]{new Pair("ischeck", bottomSectionView.h() ? "1" : SplashScreen.track.spmD)}));
    }

    public static void f(BottomSectionView bottomSectionView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334242161")) {
            iSurgeon.surgeon$dispatch("1334242161", new Object[]{bottomSectionView, view});
            return;
        }
        String str = bottomSectionView.f11955k;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.util.p.b(str, "gp2BuyWithGpClk", null);
        a aVar = bottomSectionView.f11953i;
        if (aVar != null) {
            aVar.j();
        }
    }

    public static void g(BottomSectionView bottomSectionView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818222669")) {
            iSurgeon.surgeon$dispatch("-1818222669", new Object[]{bottomSectionView, view});
            return;
        }
        a aVar = bottomSectionView.f11953i;
        if (aVar != null) {
            aVar.j();
        }
    }

    public final void bindData(@NotNull BottomSectionModel bottomSectionModel) {
        String str;
        List<OrderSummaryItem> list;
        OrderSummaryTotal orderSummaryTotal;
        OrderSummaryTotal orderSummaryTotal2;
        OrderSummaryTotal orderSummaryTotal3;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41356779")) {
            iSurgeon.surgeon$dispatch("41356779", new Object[]{this, bottomSectionModel});
            return;
        }
        kotlin.jvm.internal.i.f(bottomSectionModel, "bottomSectionModel");
        this.f11954j = bottomSectionModel;
        OrderInfo orderSummary = bottomSectionModel.getOrderSummary();
        String str2 = CodeInputView.EMPTY_TEXT;
        if (orderSummary == null || (orderSummaryTotal3 = orderSummary.total) == null || (str = orderSummaryTotal3.value) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        this.f11945a.setText(str);
        OrderInfo orderSummary2 = bottomSectionModel.getOrderSummary();
        OrderSummaryTotal orderSummaryTotal4 = orderSummary2 != null ? orderSummary2.approx : null;
        TextView textView = this.f11947c;
        if (orderSummaryTotal4 != null) {
            OrderInfo orderSummary3 = bottomSectionModel.getOrderSummary();
            String str3 = (orderSummary3 == null || (orderSummaryTotal2 = orderSummary3.approx) == null) ? null : orderSummaryTotal2.title;
            if (str3 == null) {
                str3 = CodeInputView.EMPTY_TEXT;
            }
            OrderInfo orderSummary4 = bottomSectionModel.getOrderSummary();
            String str4 = (orderSummary4 == null || (orderSummaryTotal = orderSummary4.approx) == null) ? null : orderSummaryTotal.value;
            if (str4 != null) {
                str2 = str4;
            }
            textView.setText(String.format("%s %s", Arrays.copyOf(new Object[]{str3, str2}, 2)));
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        OrderAgreements agreements = bottomSectionModel.getAgreements();
        View view = this.f11957m;
        if (agreements != null) {
            view.setVisibility(0);
            final OrderAgreements agreements2 = bottomSectionModel.getAgreements();
            kotlin.jvm.internal.i.c(agreements2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "532316064")) {
                iSurgeon2.surgeon$dispatch("532316064", new Object[]{this, agreements2});
            } else {
                String str5 = agreements2.content;
                TextView textView2 = this.f11959o;
                textView2.setText(str5 != null ? com.aliexpress.htmlspannable.a.a(textView2, str5) : null);
                com.alibaba.global.payment.ui.utils.e.b(textView2);
                boolean zH = h();
                RadioButton radioButton = this.f11958n;
                radioButton.setChecked(zH);
                radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i10) {
                            case 0:
                                BottomSectionView.e((BottomSectionView) this, (OrderAgreements) agreements2, view2);
                                break;
                            case 1:
                                CartHeaderComponent.VH.c0(view2, (CartHeaderComponent.VH) this, (com.aliexpress.android.aeaicart.viewmodel.floor.b) agreements2);
                                break;
                            default:
                                VehicleProvider.VehicleHolder.Z((VehicleProvider.VehicleHolder) this, (b70.b) agreements2, view2);
                                break;
                        }
                    }
                });
            }
        } else {
            view.setVisibility(8);
        }
        i();
        OrderInfo orderSummary5 = bottomSectionModel.getOrderSummary();
        this.f11946b.setVisibility((orderSummary5 == null || (list = orderSummary5.summaryList) == null || !(list.isEmpty() ^ true)) ? 8 : 0);
    }

    public final boolean h() {
        OrderAgreements agreements;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600463610")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1600463610", new Object[]{this})).booleanValue();
        }
        Boolean bool = Boolean.TRUE;
        Boolean boolValueOf = this.f11960p;
        if (boolValueOf == null) {
            BottomSectionModel bottomSectionModel = this.f11954j;
            boolValueOf = (bottomSectionModel == null || (agreements = bottomSectionModel.getAgreements()) == null) ? null : Boolean.valueOf(agreements.defaultSelected);
        }
        return bool.equals(boolValueOf);
    }

    public final void i() {
        OrderSummaryButton button;
        OrderSummaryButton button2;
        String str;
        OrderSummaryButton button3;
        OrderSummaryButton button4;
        OrderSummaryButton button5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172812333")) {
            iSurgeon.surgeon$dispatch("172812333", new Object[]{this});
            return;
        }
        BottomSectionModel bottomSectionModel = this.f11954j;
        String str2 = null;
        OrderSummaryButton button6 = bottomSectionModel != null ? bottomSectionModel.getButton() : null;
        TextView textView = this.f11948d;
        GooglePayLayout googlePayLayout = this.f11949e;
        if (button6 == null) {
            textView.setVisibility(8);
            googlePayLayout.setVisibility(8);
            return;
        }
        BottomSectionModel bottomSectionModel2 = this.f11954j;
        String str3 = (bottomSectionModel2 == null || (button5 = bottomSectionModel2.getButton()) == null) ? null : button5.style;
        String str4 = CodeInputView.EMPTY_TEXT;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1899774360")) {
            iSurgeon2.surgeon$dispatch("-1899774360", new Object[]{this, str3});
            return;
        }
        BottomSectionModel bottomSectionModel3 = this.f11954j;
        String str5 = (bottomSectionModel3 == null || (button4 = bottomSectionModel3.getButton()) == null) ? null : button4.customizedImg;
        ImageView imageView = this.f11956l;
        if (str5 != null && str5.length() != 0) {
            googlePayLayout.setVisibility(8);
            textView.setVisibility(8);
            imageView.setVisibility(0);
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                fVar.b(imageView, str5);
                return;
            }
            return;
        }
        if (GOOGLE_PAY.equalsIgnoreCase(str3)) {
            googlePayLayout.setVisibility(0);
            imageView.setVisibility(8);
            textView.setVisibility(8);
            String str6 = this.f11955k;
            if (str6 != null) {
                str4 = str6;
            }
            com.alibaba.global.payment.sdk.util.p.g(str4, "gp2BuyWithGp", null);
            return;
        }
        if (str3.equals(PAYPAL)) {
            imageView.setImageResource(2131232060);
            googlePayLayout.setVisibility(8);
            imageView.setVisibility(0);
            textView.setVisibility(8);
            return;
        }
        if (str3.equals(VENMO)) {
            imageView.setImageResource(2131232074);
            googlePayLayout.setVisibility(8);
            imageView.setVisibility(0);
            textView.setVisibility(8);
            return;
        }
        googlePayLayout.setVisibility(8);
        imageView.setVisibility(8);
        textView.setVisibility(0);
        BottomSectionModel bottomSectionModel4 = this.f11954j;
        boolean z10 = (bottomSectionModel4 == null || (button3 = bottomSectionModel4.getButton()) == null) ? false : button3.disable;
        BottomSectionModel bottomSectionModel5 = this.f11954j;
        if ((bottomSectionModel5 != null ? bottomSectionModel5.getAgreements() : null) == null || h()) {
            textView.setEnabled(!z10);
        } else {
            textView.setEnabled(false);
        }
        BottomSectionModel bottomSectionModel6 = this.f11954j;
        if (bottomSectionModel6 != null && (button2 = bottomSectionModel6.getButton()) != null && (str = button2.text) != null) {
            str4 = str;
        }
        textView.setText(str4);
        BottomSectionModel bottomSectionModel7 = this.f11954j;
        if (bottomSectionModel7 != null && (button = bottomSectionModel7.getButton()) != null) {
            str2 = button.bgColor;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            int[][] iArr = {new int[]{R.attr.state_enabled}, new int[]{-16842910}};
            BottomSectionModel bottomSectionModel8 = this.f11954j;
            kotlin.jvm.internal.i.c(bottomSectionModel8);
            OrderSummaryButton button7 = bottomSectionModel8.getButton();
            kotlin.jvm.internal.i.c(button7);
            ViewCompat.r(textView, new ColorStateList(iArr, new int[]{Color.parseColor(button7.bgColor), Color.parseColor("#FFB5BB")}));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void setBottomSectionListener(@NotNull a bottomSectionViewListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726470204")) {
            iSurgeon.surgeon$dispatch("1726470204", new Object[]{this, bottomSectionViewListener});
        } else {
            kotlin.jvm.internal.i.f(bottomSectionViewListener, "bottomSectionViewListener");
            this.f11953i = bottomSectionViewListener;
        }
    }

    public final void setReferPageName(@Nullable String referPageName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089326276")) {
            iSurgeon.surgeon$dispatch("-2089326276", new Object[]{this, referPageName});
        } else {
            this.f11955k = referPageName;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomSectionView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        final int i11 = 0;
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(attributeSet, "attrs");
        LayoutInflater.from(context).inflate(2131560331, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364771);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_pay…ry_footer_left_container)");
        this.f11951g = viewFindViewById;
        View viewFindViewById2 = findViewById(2131367689);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_pay_summary_total_amount)");
        this.f11945a = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131364098);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.iv_arrow)");
        this.f11946b = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367690);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.tv_pay…ary_total_preview_amount)");
        this.f11947c = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362432);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.bt_pay_summary_footer_pay_now)");
        TextView textView = (TextView) viewFindViewById5;
        this.f11948d = textView;
        View viewFindViewById6 = findViewById(2131362419);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.bt_google_pay)");
        GooglePayLayout googlePayLayout = (GooglePayLayout) viewFindViewById6;
        this.f11949e = googlePayLayout;
        View viewFindViewById7 = findViewById(2131362530);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.btn_payment_paynow)");
        this.f11950f = viewFindViewById7;
        View viewFindViewById8 = findViewById(2131362521);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.btn_img_pay)");
        ImageView imageView = (ImageView) viewFindViewById8;
        this.f11956l = imageView;
        View viewFindViewById9 = findViewById(2131362529);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.btn_payment_check)");
        this.f11957m = viewFindViewById9;
        View viewFindViewById10 = findViewById(2131365572);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.protocol_check_switch)");
        this.f11958n = (RadioButton) viewFindViewById10;
        View viewFindViewById11 = findViewById(2131365575);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.protocol_title)");
        this.f11959o = (TextView) viewFindViewById11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540108762")) {
            iSurgeon.surgeon$dispatch("-1540108762", new Object[]{this});
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        BottomSectionView.b((BottomSectionView) this, view);
                        break;
                    case 1:
                        TaxInfoDialog.F2((TaxInfoDialog) this, view);
                        break;
                    case 2:
                        HomeBenefitSheetFragment.E2((HomeBenefitSheetFragment) this, view);
                        break;
                    case 3:
                        AISkuPanelFragment.J2((AISkuPanelFragment) this, view);
                        break;
                    case 4:
                        TrackingFragment.K2((TrackingFragment) this, view);
                        break;
                    case 5:
                        ForgetPasswordV2Fragment.F2((ForgetPasswordV2Fragment) this, view);
                        break;
                    case 6:
                        SaasComplianceDialog.E2((SaasComplianceDialog) this, view);
                        break;
                    default:
                        me1.c.S((OpenSetAddressFragment.adapter.2) this, view);
                        break;
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        BottomSectionView.g((BottomSectionView) this, view);
                        break;
                    case 1:
                        TaxInfoDialog.E2((TaxInfoDialog) this, view);
                        break;
                    case 2:
                        com.aliexpress.android.aehome.page.c.a(view, (FragmentActivity) this);
                        break;
                    case 3:
                        ForgetPasswordV2Fragment.E2((ForgetPasswordV2Fragment) this, view);
                        break;
                    case 4:
                        ShipToConflictDialog.F2((ShipToConflictDialog) this, view);
                        break;
                    default:
                        AdcErrorView.a((AdcErrorView) this, view);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        BottomSectionView.c((BottomSectionView) this, view);
                        break;
                    case 1:
                        AISkuPanelFragment.Y2((AISkuPanelFragment) this, view);
                        break;
                    case 2:
                        OrderSearchActivity.n((OrderSearchActivity) this, view);
                        break;
                    case 3:
                        ForgetPasswordV2Fragment.H2((ForgetPasswordV2Fragment) this, view);
                        break;
                    case 4:
                        OpenWalletCPFFragment.o3((OpenWalletCPFFragment) this, view);
                        break;
                    case 5:
                        WebDialog webDialog = (WebDialog) this;
                        kotlin.jvm.internal.i.f(webDialog, "this$0");
                        webDialog.cancel();
                        break;
                    case 6:
                        ShipToConflictDialog.E2((ShipToConflictDialog) this, view);
                        break;
                    default:
                        SkyReloginFrameFragment skyReloginFrameFragment = (SkyReloginFrameFragment) this;
                        if (skyReloginFrameFragment.i != null) {
                            SkyReloginSnsFragment skyReloginSnsFragment = skyReloginFrameFragment.h;
                            if (skyReloginSnsFragment != null) {
                                skyReloginSnsFragment.R2();
                            }
                            skyReloginFrameFragment.i.onSwitchToLogin();
                            com.aliexpress.sky.user.util.c0.n(skyReloginFrameFragment.getPage(), "Relogin_Switch_Account_Click", ke.i.j(skyReloginFrameFragment, skyReloginFrameFragment.getSPM_B(), "switchbtn", CodeInputView.EMPTY_TEXT), new HashMap());
                        }
                        break;
                }
            }
        });
        googlePayLayout.setPayClickListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.m(this, 1));
    }

    public /* synthetic */ BottomSectionView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
