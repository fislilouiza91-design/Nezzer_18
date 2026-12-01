package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003\u0007\b\tJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultActivateWalletViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultActivateWalletViewHolder$c;", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onActivityDestroy", "()V", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentResultActivateWalletViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentResultActivateWalletViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultActivateWalletViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class PaymentResultActivateWalletViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AEPaymentBaseFragment2 f11482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public String f11484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ImageView f11485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final TextView f11486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SwitchCompat f11487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final TextView f11488i;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1769543663")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1769543663", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$ae_payresult_activate_wallet")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AEPaymentBaseFragment2 f11489a;

        public b(@NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
            this.f11489a = aEPaymentBaseFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1184285180")) {
                return (PaymentResultActivateWalletViewHolder) iSurgeon.surgeon$dispatch("-1184285180", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultActivateWalletViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560418, viewGroup, viewGroup, "from(parent.context).inf…heck_item, parent, false)", false), this.f11489a);
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final IDMComponent f11490c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent) {
            super(iDMComponent, "native$ae_payresult_activate_wallet");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            this.f11490c = iDMComponent;
        }

        @NotNull
        public final IDMComponent X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-638721355") ? (IDMComponent) iSurgeon.surgeon$dispatch("-638721355", new Object[]{this}) : this.f11490c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentResultActivateWalletViewHolder(@NotNull View view, @NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
        super(view, 0);
        kotlin.jvm.internal.i.f(aEPaymentBaseFragment2, "lifeCycleOwner");
        this.f11482c = aEPaymentBaseFragment2;
        this.f11483d = true;
        this.f11484e = "aecmd://wallet/activate";
        View viewFindViewById = view.findViewById(2131365574);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.protocol_logo)");
        this.f11485f = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365575);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.protocol_title)");
        this.f11486g = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365572);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.protocol_check_switch)");
        this.f11487h = (SwitchCompat) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131365573);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.protocol_link)");
        this.f11488i = (TextView) viewFindViewById4;
    }

    public static void U(final PaymentResultActivateWalletViewHolder paymentResultActivateWalletViewHolder, JSONObject jSONObject, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725417932")) {
            iSurgeon.surgeon$dispatch("-725417932", new Object[]{paymentResultActivateWalletViewHolder, jSONObject, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        if (!kotlin.jvm.internal.i.a(compoundButton.getTag(), Boolean.valueOf(paymentResultActivateWalletViewHolder.f11483d)) && !z10) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1376323851")) {
                iSurgeon2.surgeon$dispatch("-1376323851", new Object[]{paymentResultActivateWalletViewHolder, jSONObject});
            } else {
                new AlertDialog.Builder(paymentResultActivateWalletViewHolder.itemView.getContext()).setTitle(jSONObject.getString("blockTitle")).setMessage(jSONObject.getString("blockContent")).setCancelable(false).setNegativeButton(jSONObject.getString("blockPositive"), new DialogInterface.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.k0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        PaymentResultActivateWalletViewHolder.V(this.f11614a, dialogInterface, i10);
                    }
                }).setPositiveButton(jSONObject.getString("blockNegative"), (DialogInterface.OnClickListener) null).show();
            }
        }
        compoundButton.setTag(Boolean.FALSE);
    }

    public static void V(PaymentResultActivateWalletViewHolder paymentResultActivateWalletViewHolder, DialogInterface dialogInterface, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563833695")) {
            iSurgeon.surgeon$dispatch("-1563833695", new Object[]{paymentResultActivateWalletViewHolder, dialogInterface, Integer.valueOf(i10)});
            return;
        }
        SwitchCompat switchCompat = paymentResultActivateWalletViewHolder.f11487h;
        if (switchCompat != null) {
            switchCompat.setTag(Boolean.valueOf(paymentResultActivateWalletViewHolder.f11483d));
        }
        if (switchCompat == null) {
            return;
        }
        switchCompat.setChecked(true);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        Object obj;
        kotlin.l lVar;
        final JSONObject fields;
        boolean zBooleanValue = false;
        c cVar = (c) aVar;
        TextView textView = this.f11488i;
        SwitchCompat switchCompat = this.f11487h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380623374")) {
            iSurgeon.surgeon$dispatch("-380623374", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        try {
            IDMComponent iDMComponentX0 = cVar.X0();
            if (iDMComponentX0 == null || (fields = iDMComponentX0.getFields()) == null) {
                lVar = null;
            } else {
                String string = fields.getString("logo");
                ImageView imageView = this.f11485f;
                if (string == null) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                    dp0.f fVar = yj.a.f17348b;
                    if (fVar != null) {
                        fVar.b(imageView, string);
                    }
                }
                this.f11486g.setText(fields.getString("title"));
                Boolean bool = fields.getBoolean("checked");
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                switchCompat.setChecked(zBooleanValue);
                textView.setText(Html.fromHtml(fields.getString("htmlText")));
                com.alibaba.global.payment.ui.utils.e.b(textView);
                String string2 = fields.getString("cmd");
                kotlin.jvm.internal.i.e(string2, "it");
                this.f11484e = string2;
                String string3 = fields.getString("blockContent");
                if (string3 != null && string3.length() != 0) {
                    switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.viewholder2.j0
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                            PaymentResultActivateWalletViewHolder.U(this.f11610a, fields, compoundButton, z10);
                        }
                    });
                }
                this.f11482c.getLifecycle().a(this);
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Result.exceptionOrNull-impl(obj);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511560263")) {
            iSurgeon.surgeon$dispatch("511560263", new Object[]{this});
        } else {
            if (!this.f11487h.isChecked() || (hVar = yj.a.f17351e) == null) {
                return;
            }
            Context context = this.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            rh.g.a(hVar, context, this.f11484e, null, null, 16);
        }
    }
}
