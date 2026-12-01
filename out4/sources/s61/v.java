package s61;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public v(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624277468")) {
            iSurgeon.surgeon$dispatch("1624277468", new Object[]{this, view});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        if (skySnsEmailExistLoginFragmentV2.E == 0) {
            skySnsEmailExistLoginFragmentV2.J.a(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, "password", skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.getSPM_B());
            SkySnsEmailExistLoginFragmentV2.S2(skySnsEmailExistLoginFragmentV2);
        } else if (x.c(skySnsEmailExistLoginFragmentV2.D)) {
            SkySnsEmailExistLoginFragmentV2.T2(skySnsEmailExistLoginFragmentV2, 100002, skySnsEmailExistLoginFragmentV2.getString(2131887821));
        } else {
            skySnsEmailExistLoginFragmentV2.J.a(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, "code", skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.getSPM_B());
            SkySnsEmailExistLoginFragmentV2.U2(skySnsEmailExistLoginFragmentV2);
        }
    }
}
