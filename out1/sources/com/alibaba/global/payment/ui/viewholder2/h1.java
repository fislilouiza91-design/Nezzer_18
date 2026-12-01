package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h1 implements RadioItemView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentRadioItemViewModel f11602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecommendItemViewHolder f11603b;

    public h1(PaymentRadioItemViewModel paymentRadioItemViewModel, RecommendItemViewHolder recommendItemViewHolder) {
        this.f11602a = paymentRadioItemViewModel;
        this.f11603b = recommendItemViewHolder;
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void a(@NotNull RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603818563")) {
            iSurgeon.surgeon$dispatch("1603818563", new Object[]{this, radioItem});
        } else {
            kotlin.jvm.internal.i.f(radioItem, "item");
            this.f11602a.v1();
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final boolean b(@NotNull RadioItem radioItem, @Nullable IconTextData iconTextData, @NotNull String str) {
        ChosenChannel.DetailData detailData;
        RightTip rightTip;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733483641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1733483641", new Object[]{this, radioItem, iconTextData, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(radioItem, "item");
        if (!ChosenChannel.Information.LOAN_DETAILS_URL.equalsIgnoreCase(str)) {
            return false;
        }
        if (iconTextData != null && (detailData = iconTextData.detailData) != null && (rightTip = detailData.installmentSummary) != null) {
            com.alibaba.global.payment.ui.widgets.l0.a aVar = com.alibaba.global.payment.ui.widgets.l0.f12372l;
            Context context = this.f11603b.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            aVar.a(context, rightTip);
        }
        return true;
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void c(@Nullable Context context, @NotNull RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293528036")) {
            iSurgeon.surgeon$dispatch("-1293528036", new Object[]{this, radioItem, context});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "item");
        String helpIconUrl = radioItem.getHelpIconUrl();
        if (helpIconUrl == null || helpIconUrl.length() <= 0) {
            RadioItemView.INSTANCE.b(context, radioItem.getHelpIconTip());
        } else {
            this.f11602a.x1(context, radioItem);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void d(@NotNull RadioItem radioItem, @Nullable RadioItem radioItem2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884427941")) {
            iSurgeon.surgeon$dispatch("-1884427941", new Object[]{this, radioItem, radioItem2});
        } else {
            kotlin.jvm.internal.i.f(radioItem, "item");
            this.f11602a.u1(radioItem2);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void e(boolean z10, @NotNull RadioItem radioItem, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770034750")) {
            iSurgeon.surgeon$dispatch("-1770034750", new Object[]{this, Boolean.valueOf(z10), radioItem, context});
        } else {
            kotlin.jvm.internal.i.f(radioItem, "mRadioItem");
            this.f11602a.t1(z10);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void f(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064099500")) {
            iSurgeon.surgeon$dispatch("1064099500", new Object[]{this, radioItem});
        } else {
            this.f11602a.z1(radioItem);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
    public final void g(@NotNull IconTextData iconTextData, @NotNull RadioItem radioItem, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326896087")) {
            iSurgeon.surgeon$dispatch("1326896087", new Object[]{this, iconTextData, radioItem, context});
            return;
        }
        kotlin.jvm.internal.i.f(iconTextData, "infoItem");
        kotlin.jvm.internal.i.f(radioItem, "mRadioItem");
        this.f11602a.y1(iconTextData, context);
    }
}
