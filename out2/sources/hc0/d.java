package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaSearchFragment;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AreaSearchFragment a;
    public final /* synthetic */ String b;

    public d(AreaSearchFragment areaSearchFragment, String str) {
        this.a = areaSearchFragment;
        this.b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637831996")) {
            iSurgeon.surgeon$dispatch("1637831996", new Object[]{this, view});
        } else {
            Nav.d(this.a.getActivity()).z(this.b);
        }
    }
}
