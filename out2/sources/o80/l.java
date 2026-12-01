package o80;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.OrderTotalHolder;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OrderTotalHolder a;

    public l(OrderTotalHolder orderTotalHolder) {
        this.a = orderTotalHolder;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012840131")) {
            iSurgeon.surgeon$dispatch("-2012840131", new Object[]{this, view});
        } else {
            this.a.d.callOnClick();
        }
    }
}
