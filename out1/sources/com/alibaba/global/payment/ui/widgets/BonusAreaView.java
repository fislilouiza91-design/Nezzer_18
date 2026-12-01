package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/BonusAreaView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/widgets/BonusChannel;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/widgets/BonusChannel;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "Landroid/view/View$OnClickListener;", "setOnEditClickListener", "(Landroid/view/View$OnClickListener;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusAreaView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f11937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f11938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f11939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f11941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SwitchCompat f11942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f11943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewGroup f11944h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BonusAreaView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(BonusChannel bonusChannel, BonusAreaView bonusAreaView, BonusChannel bonusChannel2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270670029")) {
            iSurgeon.surgeon$dispatch("1270670029", new Object[]{bonusChannel, bonusAreaView, bonusChannel2, view});
            return;
        }
        com.alibaba.global.payment.sdk.util.p.c("bonus_icon_btn", kotlin.collections.i0.k(new Pair[]{new Pair("bonus_enable", String.valueOf(!bonusChannel.disable))}), "bonus_exp");
        dp0.h hVar = yj.a.f17351e;
        kotlin.jvm.internal.i.c(hVar);
        Context context = bonusAreaView.getContext();
        kotlin.jvm.internal.i.e(context, "context");
        hVar.a(context, bonusChannel2.helpIconUrl, (Integer) null, (Bundle) null, (Integer) null);
    }

    public final void bindData(@Nullable final BonusChannel data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712863157")) {
            iSurgeon.surgeon$dispatch("712863157", new Object[]{this, data});
            return;
        }
        if (data != null) {
            TextView textView = this.f11937a;
            if (textView == null) {
                kotlin.jvm.internal.i.o("bonusTitle");
                throw null;
            }
            textView.setText(data.title);
            TextView textView2 = this.f11938b;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("bonusContent");
                throw null;
            }
            com.alibaba.global.payment.ui.utils.e.c(textView2, data.subTitle);
            String str = data.description;
            View view = this.f11940d;
            TextView textView3 = this.f11939c;
            if (str == null || str.length() == 0) {
                if (view == null) {
                    kotlin.jvm.internal.i.o("bonusDivider");
                    throw null;
                }
                view.setVisibility(8);
                if (textView3 == null) {
                    kotlin.jvm.internal.i.o("bonusDescription");
                    throw null;
                }
                textView3.setVisibility(8);
            } else {
                if (view == null) {
                    kotlin.jvm.internal.i.o("bonusDivider");
                    throw null;
                }
                view.setVisibility(0);
                if (textView3 == null) {
                    kotlin.jvm.internal.i.o("bonusDescription");
                    throw null;
                }
                textView3.setText(data.description);
                textView3.setVisibility(0);
            }
            boolean zIsEmpty = TextUtils.isEmpty(data.helpIconImage);
            ImageView imageView = this.f11943g;
            if (!zIsEmpty) {
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    if (imageView == null) {
                        kotlin.jvm.internal.i.o("ivPmtItemHelpIcon");
                        throw null;
                    }
                    fVar.b(imageView, data.helpIconImage);
                }
                if (imageView == null) {
                    kotlin.jvm.internal.i.o("ivPmtItemHelpIcon");
                    throw null;
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BonusAreaView.a(data, this, data, view2);
                    }
                });
                imageView.setVisibility(0);
            } else {
                if (imageView == null) {
                    kotlin.jvm.internal.i.o("ivPmtItemHelpIcon");
                    throw null;
                }
                imageView.setVisibility(8);
            }
            boolean z10 = data.disable;
            ViewGroup viewGroup = this.f11944h;
            SwitchCompat switchCompat = this.f11942f;
            if (z10) {
                textView.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100257, getContext().getTheme()));
                if (switchCompat == null) {
                    kotlin.jvm.internal.i.o("bonusSwitcher");
                    throw null;
                }
                switchCompat.setChecked(false);
                switchCompat.setEnabled(false);
                if (viewGroup != null) {
                    viewGroup.setEnabled(false);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("paymentBonusArea");
                    throw null;
                }
            }
            textView.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100265, getContext().getTheme()));
            String str2 = data.editButton;
            TextView textView4 = this.f11941e;
            if (str2 == null || str2.length() == 0) {
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("bonusEdit");
                    throw null;
                }
                textView4.setVisibility(8);
            } else {
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("bonusEdit");
                    throw null;
                }
                textView4.setVisibility(0);
                textView4.setText(data.editButton);
            }
            if (switchCompat == null) {
                kotlin.jvm.internal.i.o("bonusSwitcher");
                throw null;
            }
            switchCompat.setChecked(true == data.isSelected);
            switchCompat.setEnabled(true);
            if (viewGroup != null) {
                viewGroup.setEnabled(true);
            } else {
                kotlin.jvm.internal.i.o("paymentBonusArea");
                throw null;
            }
        }
    }

    public final void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650844963")) {
            iSurgeon.surgeon$dispatch("650844963", new Object[]{this, listener});
            return;
        }
        SwitchCompat switchCompat = this.f11942f;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(listener);
        } else {
            kotlin.jvm.internal.i.o("bonusSwitcher");
            throw null;
        }
    }

    public final void setOnEditClickListener(@Nullable View.OnClickListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346848658")) {
            iSurgeon.surgeon$dispatch("1346848658", new Object[]{this, listener});
            return;
        }
        TextView textView = this.f11941e;
        if (textView != null) {
            textView.setOnClickListener(listener);
        } else {
            kotlin.jvm.internal.i.o("bonusEdit");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BonusAreaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ BonusAreaView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BonusAreaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(2131560329, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(2131362355);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.bonus_title)");
        this.f11937a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362350);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.bonus_content)");
        this.f11938b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131362351);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.bonus_description)");
        this.f11939c = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131362352);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.bonus_divider)");
        this.f11940d = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131362353);
        kotlin.jvm.internal.i.e(viewFindViewById5, "itemView.findViewById(R.id.bonus_edit)");
        this.f11941e = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131362354);
        kotlin.jvm.internal.i.e(viewFindViewById6, "itemView.findViewById(R.id.bonus_switcher)");
        this.f11942f = (SwitchCompat) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(2131364333);
        kotlin.jvm.internal.i.e(viewFindViewById7, "itemView.findViewById(R.id.iv_pmt_item_help_icon)");
        this.f11943g = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(2131365321);
        kotlin.jvm.internal.i.e(viewFindViewById8, "itemView.findViewById(R.id.payment_bonus_area)");
        this.f11944h = (ViewGroup) viewFindViewById8;
    }
}
