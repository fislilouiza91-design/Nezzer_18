package com.aliexpress.w.library.page.home.component.pad2;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import be1.b;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSKUPropertyValuesView;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.AutoPaymentCardBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADAutoPaymentCardViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import hd1.w0;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/pad2/PADAutoPaymentCardViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lbe1/b;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADAutoPaymentCardViewHolder extends WalletHomeBaseViewHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final w0 d;

    public static final class a extends st.a<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a;

        public a(@NotNull WalletHomePADFragment walletHomePADFragment) {
            this.a = walletHomePADFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "415684360")) {
                return (PADAutoPaymentCardViewHolder) iSurgeon.surgeon$dispatch("415684360", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560086, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new PADAutoPaymentCardViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PADAutoPaymentCardViewHolder(@NotNull View view, @NotNull WalletHomePADFragment walletHomePADFragment) {
        super(view, walletHomePADFragment);
        i.f(walletHomePADFragment, "openContext");
        this.c = view;
        w0 w0VarA = w0.a(view);
        i.e(w0VarA, "bind(item)");
        this.d = w0VarA;
    }

    public static void V(AutoPaymentCardBean.ChangeLink changeLink, PADAutoPaymentCardViewHolder pADAutoPaymentCardViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005867591")) {
            iSurgeon.surgeon$dispatch("1005867591", new Object[]{changeLink, pADAutoPaymentCardViewHolder, view});
            return;
        }
        i.f(pADAutoPaymentCardViewHolder, "this$0");
        Nav.d(view.getContext()).z(changeLink.getLink());
        ke.i.F(pADAutoPaymentCardViewHolder.S().b().getPage(), "card_change_click", new LinkedHashMap());
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        AutoPaymentCardBean autoPaymentCardBeanT0;
        Object obj;
        final int i = 0;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974954870")) {
            iSurgeon.surgeon$dispatch("974954870", new Object[]{this, bVar});
            return;
        }
        if (bVar == null || (autoPaymentCardBeanT0 = bVar.T0()) == null) {
            return;
        }
        String title = autoPaymentCardBeanT0.getTitle();
        w0 w0Var = this.d;
        if (title != null) {
            w0Var.b.setText(title);
        }
        if (autoPaymentCardBeanT0.getCardImageUrl() == null) {
            w0Var.a.setVisibility(4);
        } else {
            w0Var.a.setVisibility(0);
            w0Var.a.load(autoPaymentCardBeanT0.getCardImageUrl());
        }
        String cardNumber = autoPaymentCardBeanT0.getCardNumber();
        if (cardNumber != null) {
            w0Var.c.setText(cardNumber);
        }
        final AutoPaymentCardBean.ChangeLink changeLink = autoPaymentCardBeanT0.getChangeLink();
        if (changeLink != null) {
            if (TextUtils.isEmpty(changeLink.getText())) {
                w0Var.d.setVisibility(8);
                return;
            }
            w0Var.d.setVisibility(0);
            String text = changeLink.getText();
            TextView textView = w0Var.d;
            textView.setText(text);
            String color = changeLink.getColor();
            if (color != null) {
                try {
                    int color2 = Color.parseColor(color);
                    textView.setTextColor(color2);
                    Drawable background = textView.getBackground();
                    l lVar = null;
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setStroke(1, color2);
                        lVar = l.a;
                    }
                    obj = Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Result.box-impl(obj);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: be1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            PADAutoPaymentCardViewHolder.V((AutoPaymentCardBean.ChangeLink) changeLink, (PADAutoPaymentCardViewHolder) this, view);
                            break;
                        case 1:
                            AISkuSKUPropertyValuesView.b((AISkuSKUPropertyValuesView) changeLink, (GalaxySKUProperty) this, view);
                            break;
                        default:
                            AESearchView.a((AESearchView) changeLink, (Class) this, view);
                            break;
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936850417")) {
            iSurgeon.surgeon$dispatch("-1936850417", new Object[]{this, bVar});
        }
    }
}
