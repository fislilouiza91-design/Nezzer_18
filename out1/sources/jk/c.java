package jk;

import android.view.View;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hk.o;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a<o> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PaymentLinearContainerView f14259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ck.a f14260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap<Integer, gk.a> f14261d;

    public final void d(View view, o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340391446")) {
            iSurgeon.surgeon$dispatch("-1340391446", new Object[]{this, view, oVar});
            return;
        }
        gk.a aVar = (gk.a) view.getTag();
        if (aVar != null) {
            aVar.onBind(oVar);
        }
    }

    public final View e(int i10, PaymentLinearContainerView paymentLinearContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        View viewL = null;
        if (InstrumentAPI.support(iSurgeon, "1340053041")) {
            return (View) iSurgeon.surgeon$dispatch("1340053041", new Object[]{this, Integer.valueOf(i10), null, paymentLinearContainerView});
        }
        o oVarB = b(i10);
        String strX0 = oVarB != null ? oVarB.X0() : CodeInputView.EMPTY_TEXT;
        HashMap<Integer, gk.a> map = this.f14261d;
        gk.a aVarA = map.get(Integer.valueOf(i10));
        if (aVarA == null) {
            gk.c cVarA = this.f14260c.a(strX0);
            if (cVarA != null) {
                aVarA = cVarA.a(paymentLinearContainerView);
                aVarA.L().setTag(2131890123, aVarA);
            }
            map.put(Integer.valueOf(i10), aVarA);
        }
        if (aVarA != null) {
            viewL = aVarA.L();
            viewL.setTag(aVarA);
        }
        k.c("PaymentFloorViewModelAdapter", "getView position: " + i10 + ", viewModel: " + oVarB + ", viewHolder: " + aVarA);
        return viewL;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135390391")) {
            iSurgeon.surgeon$dispatch("-135390391", new Object[]{this});
        } else {
            try {
                this.f14259b.notifyDataSetChanged();
            } catch (Throwable unused) {
            }
        }
    }
}
