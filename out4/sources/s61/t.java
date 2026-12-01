package s61;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public t(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349517854")) {
            iSurgeon.surgeon$dispatch("1349517854", new Object[]{this, view});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        skySnsEmailExistLoginFragmentV2.J.f(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.getSPM_B());
        SkySnsEmailExistLoginFragmentV2.Q2(skySnsEmailExistLoginFragmentV2);
    }
}
