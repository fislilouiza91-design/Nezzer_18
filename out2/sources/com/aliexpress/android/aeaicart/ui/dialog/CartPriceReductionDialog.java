package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.android.aeaicart.ui.dialog.widget.ProductCardView;
import com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.TroubleSignInDialog;
import com.lazada.msg.ui.view.guide.GuideLayout;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/CartPriceReductionDialog;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "<init>", "()V", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartPriceReductionDialog extends CartBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a v = new a();

    @Nullable
    public String g = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String h = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String i = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String j = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String k = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String l = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String m = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String n = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String o = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String p = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String q = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String r = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String s = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String t = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 u;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static CartPriceReductionDialog a(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-609415419")) {
                return (CartPriceReductionDialog) iSurgeon.surgeon$dispatch("-609415419", new Object[]{CartPriceReductionDialog.v, jSONObject, null});
            }
            CartPriceReductionDialog cartPriceReductionDialog = new CartPriceReductionDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable(AHEWrapperView.DATA, jSONObject);
            cartPriceReductionDialog.setArguments(bundle);
            cartPriceReductionDialog.H2(null);
            return cartPriceReductionDialog;
        }
    }

    public static final class b extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ProductCardView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProductCardView productCardView, Context context) {
            super(context);
            this.b = productCardView;
        }

        public final void c(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-924742667")) {
                iSurgeon.surgeon$dispatch("-924742667", new Object[]{this, bitmap});
            } else {
                this.b.setImageBitmap(bitmap);
            }
        }
    }

    public static final class c extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ProductCardView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ProductCardView productCardView, Context context) {
            super(context);
            this.b = productCardView;
        }

        public final void c(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-800669420")) {
                iSurgeon.surgeon$dispatch("-800669420", new Object[]{this, bitmap});
            } else {
                this.b.setImageBitmap(bitmap);
            }
        }
    }

    public static void E2(CartPriceReductionDialog cartPriceReductionDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416010670")) {
            iSurgeon.surgeon$dispatch("-1416010670", new Object[]{cartPriceReductionDialog, view});
            return;
        }
        ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 = cartPriceReductionDialog.u;
        if (productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 != null) {
            productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1.a();
        }
    }

    public static void F2(CartPriceReductionDialog cartPriceReductionDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445719663")) {
            iSurgeon.surgeon$dispatch("-445719663", new Object[]{cartPriceReductionDialog, view});
            return;
        }
        cartPriceReductionDialog.dismiss();
        ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 = cartPriceReductionDialog.u;
        if (productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 != null) {
            productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1.b();
        }
    }

    public static void G2(CartPriceReductionDialog cartPriceReductionDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829813938")) {
            iSurgeon.surgeon$dispatch("-1829813938", new Object[]{cartPriceReductionDialog, view});
            return;
        }
        cartPriceReductionDialog.dismiss();
        ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 = cartPriceReductionDialog.u;
        if (productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 != null) {
            productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1.b();
        }
    }

    public final void H2(@Nullable ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930418031")) {
            iSurgeon.surgeon$dispatch("-1930418031", new Object[]{this, productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1});
        } else {
            this.u = productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463632973") ? (String) iSurgeon.surgeon$dispatch("1463632973", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575023787") ? (String) iSurgeon.surgeon$dispatch("1575023787", new Object[]{this}) : "cart";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997190755")) {
            iSurgeon.surgeon$dispatch("-997190755", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131952158);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                JSONObject serializable = arguments.getSerializable(AHEWrapperView.DATA);
                obj = Result.constructor-impl(serializable instanceof JSONObject ? serializable : null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            JSONObject jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
            if (jSONObject != null) {
                this.g = jSONObject.getString("title");
                this.h = jSONObject.getString("subTitle");
                this.i = jSONObject.getString("actionText");
                this.j = jSONObject.getString("actionColor");
                this.k = jSONObject.getString("popTitleBgImg");
                this.l = jSONObject.getString("recommendProductImage");
                this.m = jSONObject.getString("recommendProductTitle");
                this.n = jSONObject.getString("recommendProductPrice");
                this.o = jSONObject.getString("replacedProductImage");
                this.p = jSONObject.getString("replacedProductPrice");
                jSONObject.getString("skuId");
                this.q = jSONObject.getString("recommendProductSku");
                jSONObject.getString("itemId");
                jSONObject.getString("titleBgImg");
                this.s = jSONObject.getString("recommendProductPriceBgImg");
                this.t = jSONObject.getString("replacedProductPriceBgImg");
                this.r = jSONObject.getString("vsImg");
            }
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188598294")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-1188598294", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.n*/.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952152);
        }
        return dialogOnCreateDialog;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) throws TypeCastException {
        TextView textView;
        boolean z;
        TextView textView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227348423")) {
            return (View) iSurgeon.surgeon$dispatch("227348423", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559476, viewGroup, false);
        TextView textView3 = (TextView) viewInflate.findViewById(2131367294);
        RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131364439);
        viewInflate.findViewById(2131365268).setOnClickListener(new r(this, 0));
        TextView textView4 = (TextView) viewInflate.findViewById(2131367293);
        TextView textView5 = (TextView) viewInflate.findViewById(2131367179);
        ProductCardView productCardView = (ProductCardView) viewInflate.findViewById(2131364115);
        ProductCardView productCardView2 = (ProductCardView) viewInflate.findViewById(2131364309);
        TextView textView6 = (TextView) viewInflate.findViewById(2131367764);
        TextView textView7 = (TextView) viewInflate.findViewById(2131367941);
        TextView textView8 = (TextView) viewInflate.findViewById(2131367627);
        TextView textView9 = (TextView) viewInflate.findViewById(2131367650);
        RemoteImageView remoteImageViewFindViewById2 = viewInflate.findViewById(2131364308);
        RemoteImageView remoteImageViewFindViewById3 = viewInflate.findViewById(2131364312);
        RemoteImageView remoteImageViewFindViewById4 = viewInflate.findViewById(2131364460);
        TextView textView10 = (TextView) viewInflate.findViewById(2131366990);
        String str = this.k;
        if (str != null) {
            textView = textView10;
            if (!kotlin.text.w.E(str)) {
                remoteImageViewFindViewById.load(this.k);
            }
        } else {
            textView = textView10;
        }
        Context context = viewInflate.getContext();
        double dI = com.aliexpress.service.utils.a.i(context) - com.aliexpress.service.utils.a.a(context, 6.0f);
        double d = dI * 0.292d;
        double d2 = d * 0.456d;
        double d3 = dI * 0.282d;
        double d4 = d3 * 0.42d;
        kotlin.jvm.internal.i.e(textView8, "tvNewPrice");
        ViewGroup.LayoutParams layoutParams = textView8.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = (int) d;
        layoutParams.height = (int) d2;
        textView8.setLayoutParams(layoutParams);
        kotlin.jvm.internal.i.e(textView9, "tvOldPrice");
        ViewGroup.LayoutParams layoutParams2 = textView9.getLayoutParams();
        if (layoutParams2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams2.width = (int) d3;
        layoutParams2.height = (int) d4;
        textView9.setLayoutParams(layoutParams2);
        String str2 = this.r;
        if (str2 != null && (!kotlin.text.w.E(str2))) {
            remoteImageViewFindViewById4.load(this.r);
        }
        String str3 = this.q;
        if (str3 == null || kotlin.text.w.E(str3)) {
            textView7.setVisibility(8);
            textView6.setMaxLines(2);
        } else {
            textView7.setVisibility(0);
            textView7.setText(this.q);
            textView6.setMaxLines(1);
        }
        String str4 = this.g;
        textView3.setText(str4 != null ? com.aliexpress.htmlspannable.a.a(textView3, str4) : null);
        String str5 = this.h;
        textView4.setText(str5 != null ? com.aliexpress.htmlspannable.a.a(textView4, str5) : null);
        textView5.setOnClickListener(new s(this, 0));
        te.g.n().q(new b(productCardView2, productCardView2.getContext()), RequestParams.p().O0(this.l).e(true));
        te.g.n().q(new c(productCardView, productCardView.getContext()), RequestParams.p().O0(this.o).e(true));
        String str6 = this.m;
        textView6.setText(str6 != null ? com.aliexpress.htmlspannable.a.a(textView6, str6) : null);
        String str7 = this.n;
        textView8.setText(str7 != null ? com.aliexpress.htmlspannable.a.a(textView8, str7) : null);
        String str8 = this.p;
        textView9.setText(str8 != null ? com.aliexpress.htmlspannable.a.a(textView9, str8) : null);
        String str9 = this.s;
        if (str9 != null) {
            z = true;
            if (!kotlin.text.w.E(str9)) {
                remoteImageViewFindViewById2.load(this.s);
            }
        } else {
            z = true;
        }
        String str10 = this.t;
        if (str10 != null && (kotlin.text.w.E(str10) ^ z) == z) {
            remoteImageViewFindViewById3.load(this.t);
        }
        String str11 = this.r;
        if (str11 != null && (kotlin.text.w.E(str11) ^ z) == z) {
            remoteImageViewFindViewById4.setVisibility(0);
            remoteImageViewFindViewById4.load(this.r);
        }
        String str12 = this.j;
        if (str12 == null || !(!kotlin.text.w.E(str12))) {
            textView2 = textView;
        } else {
            textView2 = textView;
            textView2.setBackgroundColor(wu.g.a(Color.parseColor("#F00633"), this.j));
        }
        textView2.setText(this.i);
        final int i = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        CartPriceReductionDialog.E2((CartPriceReductionDialog) this, view);
                        break;
                    case 1:
                        TroubleSignInDialog.E2((TroubleSignInDialog) this, view);
                        break;
                    case 2:
                        GuideLayout.d(view, (GuideLayout) this);
                        break;
                    case 3:
                        ((ShareDialogFragment5ShareCode) this).dismissAllowingStateLoss();
                        break;
                    default:
                        com.alibaba.aliexpress.android.search.widget.f fVar = ((FloatingSearchView) this).g;
                        if (fVar != null) {
                            fVar.a();
                        }
                        break;
                }
            }
        });
        return viewInflate;
    }
}
