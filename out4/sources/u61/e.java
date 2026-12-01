package u61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.util.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ long c;
    public final /* synthetic */ SkySMSLoginVerifyFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment, long j, long j2) {
        super(j, 1000L);
        this.d = skySMSLoginVerifyFragment;
        this.c = j2;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802010614")) {
            iSurgeon.surgeon$dispatch("-1802010614", new Object[]{this});
            return;
        }
        super.onFinish();
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.d;
        if (skySMSLoginVerifyFragment.getActivity() != null) {
            skySMSLoginVerifyFragment.p.setClickable(true);
            skySMSLoginVerifyFragment.p.setTextColor(skySMSLoginVerifyFragment.getResources().getColor(2131101010));
            skySMSLoginVerifyFragment.p.setText(skySMSLoginVerifyFragment.getString(2131891050));
        }
        if (this.c != 60000) {
            skySMSLoginVerifyFragment.S2(60000L);
        }
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219904508")) {
            iSurgeon.surgeon$dispatch("-219904508", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (60000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.d;
            if (skySMSLoginVerifyFragment.getActivity() != null) {
                skySMSLoginVerifyFragment.p.setClickable(false);
                skySMSLoginVerifyFragment.p.setTextColor(skySMSLoginVerifyFragment.getResources().getColor(2131101019));
                skySMSLoginVerifyFragment.p.setText(skySMSLoginVerifyFragment.getString(2131891050) + " (" + (j / 1000) + "s)");
            }
        }
    }
}
