package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.ui.pojo.PaymentMethodItemData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.flexbox.FlexboxLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/PaymentMethodItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/PaymentMethodItemData;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/PaymentMethodItemData;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentMethodItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodItemView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentMethodItemView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1864#2,3:167\n*S KotlinDebug\n*F\n+ 1 PaymentMethodItemView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentMethodItemView\n*L\n86#1:167,3\n*E\n"})
public final class PaymentMethodItemView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageView f12148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ImageView f12149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f12150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final FlexboxLayout f12151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final View f12152e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentMethodItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.alibaba.global.payment.ui.widgets.PaymentMethodItemView$addFoldCard$1$1$1] */
    public static void a(final List list, PaymentMethodItemView paymentMethodItemView, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136538861")) {
            iSurgeon.surgeon$dispatch("-136538861", new Object[]{list, paymentMethodItemView, str, view});
            return;
        }
        kotlin.jvm.internal.i.f(paymentMethodItemView, "this$0");
        kotlin.jvm.internal.i.f(str, "$foldHintTitle");
        if (list == null) {
            return;
        }
        Context context = paymentMethodItemView.getContext();
        kotlin.jvm.internal.i.e(context, "context");
        final kk.b bVar = new kk.b(context, 2131952595);
        bVar.f14473a = CodeInputView.EMPTY_TEXT;
        bVar.f14474b = -2;
        bVar.d(str);
        Context context2 = bVar.getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        bVar.c((int) (((double) com.alibaba.global.payment.sdk.util.h.b(context2)) * 0.6d));
        bVar.b(new kv1.a<List<? extends View>>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentMethodItemView$addFoldCard$1$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final List<View> invoke() {
                View viewFindViewById;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1910930986")) {
                    return (List) iSurgeon2.surgeon$dispatch("1910930986", new Object[]{this});
                }
                List<PaymentMethodItemData.FoldLogo> list2 = list;
                List<PaymentMethodItemData.FoldLogo> list3 = list2;
                kk.b bVar2 = bVar;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list3));
                int i10 = 0;
                for (Object obj : list3) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    PaymentMethodItemData.FoldLogo foldLogo = (PaymentMethodItemData.FoldLogo) obj;
                    View viewInflate = LayoutInflater.from(bVar2.getContext()).inflate(2131560350, (ViewGroup) null, false);
                    ImageView imageView = (ImageView) viewInflate.findViewById(2131364147);
                    dp0.f fVar = yj.a.f17348b;
                    if (fVar != null) {
                        kotlin.jvm.internal.i.e(imageView, "ivCardBrand");
                        fVar.b(imageView, foldLogo.getIcon());
                    }
                    if (!TextUtils.isEmpty(foldLogo.getPromotionIcon())) {
                        ImageView imageView2 = (ImageView) viewInflate.findViewById(2131364347);
                        imageView2.setVisibility(0);
                        dp0.f fVar2 = yj.a.f17348b;
                        if (fVar2 != null) {
                            fVar2.b(imageView2, foldLogo.getPromotionIcon());
                        }
                    }
                    ((TextView) viewInflate.findViewById(2131367147)).setText(foldLogo.getName());
                    if (!TextUtils.isEmpty(foldLogo.getPromotionText())) {
                        TextView textView = (TextView) viewInflate.findViewById(2131367767);
                        textView.setVisibility(0);
                        textView.setText(foldLogo.getPromotionText());
                    }
                    if (kotlin.jvm.internal.i.a(kotlin.collections.y.Q(list2), foldLogo) && (viewFindViewById = viewInflate.findViewById(2131368314)) != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    arrayList.add(viewInflate);
                    i10 = i11;
                }
                return arrayList;
            }
        });
        bVar.setCancelable(true);
        bVar.setCanceledOnTouchOutside(true);
        bVar.show();
        com.alibaba.global.payment.sdk.util.p.b("PaymentMethodItemView", "foldHintView_click", kotlin.collections.i0.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addFoldCard$default(PaymentMethodItemView paymentMethodItemView, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        paymentMethodItemView.b(str, list);
    }

    public static /* synthetic */ void showIconList$default(PaymentMethodItemView paymentMethodItemView, List list, String str, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        paymentMethodItemView.c(str, list, list2);
    }

    public final void b(final String str, final List<PaymentMethodItemData.FoldLogo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161712073")) {
            iSurgeon.surgeon$dispatch("161712073", new Object[]{this, str, list});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560379, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(2131367402)).setText(str);
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, com.alibaba.global.payment.sdk.util.h.a(context, 20.0f));
        Context context2 = getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        layoutParams.setMarginStart(com.alibaba.global.payment.sdk.util.h.a(context2, 6.0f));
        Context context3 = getContext();
        kotlin.jvm.internal.i.e(context3, "context");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = com.alibaba.global.payment.sdk.util.h.a(context3, 6.0f);
        this.f12151d.addView(viewInflate, layoutParams);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodItemView.a(list, this, str, view);
            }
        });
    }

    public final void bindData(@NotNull PaymentMethodItemData data) {
        String title;
        String rightIcon;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096337166")) {
            iSurgeon.surgeon$dispatch("-1096337166", new Object[]{this, data});
            return;
        }
        kotlin.jvm.internal.i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        boolean zIsEmpty = TextUtils.isEmpty(data.getIcon());
        ImageView imageView = this.f12148a;
        if (zIsEmpty) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                fVar.b(imageView, data.getIcon());
            }
        }
        String rightIcon2 = data.getRightIcon();
        ImageView imageView2 = this.f12149b;
        if (rightIcon2 == null || !(!kotlin.text.w.E(rightIcon2))) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setVisibility(0);
            dp0.f fVar2 = yj.a.f17348b;
            if (fVar2 != null) {
                fVar2.b(imageView2, data.getRightIcon());
            }
        }
        this.f12150c.setText(data.getTitle());
        String icon = data.getIcon();
        View view = this.f12152e;
        if ((icon == null || icon.length() == 0) && (((title = data.getTitle()) == null || title.length() == 0) && ((rightIcon = data.getRightIcon()) == null || rightIcon.length() == 0))) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
        c(data.getFoldTitle(), data.getLogoList(), data.getFoldLogoList());
    }

    public final void c(String str, List list, List list2) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201776290")) {
            iSurgeon.surgeon$dispatch("1201776290", new Object[]{this, list, str, list2});
            return;
        }
        FlexboxLayout flexboxLayout = this.f12151d;
        if ((list == null || !(!list.isEmpty())) && TextUtils.isEmpty(str)) {
            flexboxLayout.setVisibility(8);
            return;
        }
        flexboxLayout.setVisibility(0);
        flexboxLayout.removeAllViews();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1294410586")) {
            iSurgeon2.surgeon$dispatch("1294410586", new Object[]{this, list});
        } else if (list != null && (!list.isEmpty())) {
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                String str2 = (String) obj;
                ImageView imageView = new ImageView(getContext(), null);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                Context context = getContext();
                kotlin.jvm.internal.i.e(context, "context");
                int iA = com.alibaba.global.payment.sdk.util.h.a(context, 24.0f);
                Context context2 = getContext();
                kotlin.jvm.internal.i.e(context2, "context");
                FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(iA, com.alibaba.global.payment.sdk.util.h.a(context2, 24.0f));
                if (i10 != 0) {
                    Context context3 = getContext();
                    kotlin.jvm.internal.i.e(context3, "context");
                    layoutParams.setMarginStart(com.alibaba.global.payment.sdk.util.h.a(context3, 6.0f));
                }
                Context context4 = getContext();
                kotlin.jvm.internal.i.e(context4, "context");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = com.alibaba.global.payment.sdk.util.h.a(context4, 6.0f);
                flexboxLayout.addView(imageView, layoutParams);
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, str2);
                }
                i10 = i11;
            }
        }
        if (str != null) {
            b(str, list2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentMethodItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ PaymentMethodItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentMethodItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560380, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364335);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.iv_pmt_item_one_line_icon)");
        this.f12148a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131364336);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.iv_pmt_item_right_icon)");
        this.f12149b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367721);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_pmt_item_one_line_title)");
        this.f12150c = (TextView) viewFindViewById3;
        FlexboxLayout flexboxLayoutFindViewById = findViewById(2131368418);
        kotlin.jvm.internal.i.e(flexboxLayoutFindViewById, "findViewById(R.id.view_p…_channel_brand_container)");
        this.f12151d = flexboxLayoutFindViewById;
        View viewFindViewById4 = findViewById(2131368417);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.view_p…_item_one_line_container)");
        this.f12152e = viewFindViewById4;
    }
}
