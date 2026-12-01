package s61;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.widgets.PasswordEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements PasswordEditText.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public r(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    @Override // com.aliexpress.sky.user.widgets.PasswordEditText.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586621330")) {
            iSurgeon.surgeon$dispatch("586621330", new Object[]{this});
        } else {
            Handler handler = SkySnsEmailExistLoginFragmentV2.L;
            this.a.a3();
        }
    }

    @Override // com.aliexpress.sky.user.widgets.PasswordEditText.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635517625")) {
            iSurgeon.surgeon$dispatch("1635517625", new Object[]{this});
        } else {
            SkySnsEmailExistLoginFragmentV2.Y2(this.a);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.PasswordEditText.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951918057")) {
            iSurgeon.surgeon$dispatch("-1951918057", new Object[]{this});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        skySnsEmailExistLoginFragmentV2.k.setWarningBorder(false);
        skySnsEmailExistLoginFragmentV2.l.setVisibility(8);
    }
}
