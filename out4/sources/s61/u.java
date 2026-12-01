package s61;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public u(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660585987")) {
            iSurgeon.surgeon$dispatch("-660585987", new Object[]{this, view});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        if (skySnsEmailExistLoginFragmentV2.E == 0) {
            skySnsEmailExistLoginFragmentV2.E = 1;
            skySnsEmailExistLoginFragmentV2.J.i(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, true, skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.getSPM_B());
            SkySnsEmailExistLoginFragmentV2.R2(skySnsEmailExistLoginFragmentV2, 8, 0, 2131890895);
        } else {
            skySnsEmailExistLoginFragmentV2.E = 0;
            skySnsEmailExistLoginFragmentV2.J.i(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, false, skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.getSPM_B());
            SkySnsEmailExistLoginFragmentV2.R2(skySnsEmailExistLoginFragmentV2, 0, 8, 2131890894);
        }
    }
}
