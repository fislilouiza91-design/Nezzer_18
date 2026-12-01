package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaSearchFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AreaSearchFragment a;

    public f(AreaSearchFragment areaSearchFragment) {
        this.a = areaSearchFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990370445")) {
            iSurgeon.surgeon$dispatch("-990370445", new Object[]{this, view});
        } else {
            AreaSearchFragment.F2(this.a);
        }
    }
}
