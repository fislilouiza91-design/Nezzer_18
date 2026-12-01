package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.Amount;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/ShipFeeDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment;", "<init>", "()V", "ShipFee", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ShipFeeDialogFragment extends AmountSummaryDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/ShipFeeDialogFragment$ShipFee;", "Ljava/io/Serializable;", "totalFreightAmount", "Lcom/aliexpress/common/apibase/pojo/Amount;", "shippingDiscountAmount", "totalActualFreightAmount", "(Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;Lcom/aliexpress/common/apibase/pojo/Amount;)V", "getShippingDiscountAmount", "()Lcom/aliexpress/common/apibase/pojo/Amount;", "setShippingDiscountAmount", "(Lcom/aliexpress/common/apibase/pojo/Amount;)V", "getTotalActualFreightAmount", "setTotalActualFreightAmount", "getTotalFreightAmount", "setTotalFreightAmount", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ShipFee implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private Amount shippingDiscountAmount;

        @Nullable
        private Amount totalActualFreightAmount;

        @Nullable
        private Amount totalFreightAmount;

        public ShipFee() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final Amount getShippingDiscountAmount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "281430869") ? (Amount) iSurgeon.surgeon$dispatch("281430869", new Object[]{this}) : this.shippingDiscountAmount;
        }

        @Nullable
        public final Amount getTotalActualFreightAmount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2017446861") ? (Amount) iSurgeon.surgeon$dispatch("-2017446861", new Object[]{this}) : this.totalActualFreightAmount;
        }

        @Nullable
        public final Amount getTotalFreightAmount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2091276539") ? (Amount) iSurgeon.surgeon$dispatch("-2091276539", new Object[]{this}) : this.totalFreightAmount;
        }

        public final void setShippingDiscountAmount(@Nullable Amount amount) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1985245525")) {
                iSurgeon.surgeon$dispatch("1985245525", new Object[]{this, amount});
            } else {
                this.shippingDiscountAmount = amount;
            }
        }

        public final void setTotalActualFreightAmount(@Nullable Amount amount) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1927671497")) {
                iSurgeon.surgeon$dispatch("-1927671497", new Object[]{this, amount});
            } else {
                this.totalActualFreightAmount = amount;
            }
        }

        public final void setTotalFreightAmount(@Nullable Amount amount) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-47058523")) {
                iSurgeon.surgeon$dispatch("-47058523", new Object[]{this, amount});
            } else {
                this.totalFreightAmount = amount;
            }
        }

        public ShipFee(@Nullable Amount amount, @Nullable Amount amount2, @Nullable Amount amount3) {
            this.totalFreightAmount = amount;
            this.shippingDiscountAmount = amount2;
            this.totalActualFreightAmount = amount3;
        }

        public /* synthetic */ ShipFee(Amount amount, Amount amount2, Amount amount3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : amount, (i & 2) != 0 ? null : amount2, (i & 4) != 0 ? null : amount3);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.AmountSummaryDialogFragment
    public final void S2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524509046")) {
            iSurgeon.surgeon$dispatch("524509046", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = getString(2131890245);
            kotlin.jvm.internal.i.e(string, "getString(R.string.placeorder_ship_dialog_title)");
            U2(string);
            String string2 = getString(2131890244);
            kotlin.jvm.internal.i.e(string2, "getString(R.string.place…der_ship_dialog_subtitle)");
            T2(string2);
            try {
                ShipFee shipFee = (ShipFee) JSON.parseObject(arguments.getString("floatFragDataKey"), ShipFee.class);
                List<AmountSummaryDialogFragment.AmountItem> listR2 = R2();
                String string3 = getString(2131890248);
                Amount totalFreightAmount = shipFee.getTotalFreightAmount();
                Boolean bool = Boolean.FALSE;
                obj = Result.constructor-impl(Boolean.valueOf(listR2.addAll(r.g(new AmountSummaryDialogFragment.AmountItem[]{new AmountSummaryDialogFragment.AmountItem(string3, totalFreightAmount, false, bool, null, 16, null), new AmountSummaryDialogFragment.AmountItem(getString(2131890247), shipFee.getShippingDiscountAmount(), true, bool, null, 16, null), new AmountSummaryDialogFragment.AmountItem(getString(2131890246), shipFee.getTotalActualFreightAmount(), false, Boolean.TRUE, null, 16, null)}))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }
}
