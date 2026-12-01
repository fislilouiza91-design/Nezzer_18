package com.alibaba.global.payment.sdk.viewholder.base;

import android.view.View;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import gk.b;
import hk.a;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class PaymentBaseComponent<T extends a> extends st.a<T> {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lhk/a;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class GBPaymentFloorViewHolder2<T extends a> extends ANCHolder<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        @Nullable
        public T f11179b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public GBPaymentFloorViewHolder2(@NotNull View view) {
            this(view, 0);
            i.f(view, "itemView");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        @Override // 
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public void onBind(@Nullable T t7) throws TypeCastException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-252951645")) {
                iSurgeon.surgeon$dispatch("-252951645", new Object[]{this, t7});
                return;
            }
            k.c(this.f11178a, "bind holder: " + this + " viewModel: " + t7);
            if (t7 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.alibaba.global.payment.ui.viewmodel.PaymentFloorViewModel");
            }
            this.f11179b = t7;
            T(t7);
        }

        public abstract void T(@NotNull T t7);

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-155701934")) {
                return (String) iSurgeon.surgeon$dispatch("-155701934", new Object[]{this});
            }
            return b.a(new StringBuilder(getClass().getSimpleName() + '{' + Integer.toHexString(hashCode()) + " mViewModel=" + this.f11179b), "}", "sb.toString()");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public GBPaymentFloorViewHolder2(@NotNull View view, int i10) {
            super(view);
            i.f(view, "itemView");
            this.f11178a = "GBPaymentFloorViewHolder";
        }
    }
}
