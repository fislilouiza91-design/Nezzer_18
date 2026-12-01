package s61;

import android.annotation.SuppressLint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.util.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o extends e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        super(5000L, 1000L);
        this.c = skySnsEmailExistLoginFragmentV2;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461967634")) {
            iSurgeon.surgeon$dispatch("-1461967634", new Object[]{this});
        } else {
            super.onFinish();
            SkySnsEmailExistLoginFragmentV2.P2(this.c);
        }
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624577376")) {
            iSurgeon.surgeon$dispatch("-624577376", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (5000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.c;
            if (skySnsEmailExistLoginFragmentV2.getActivity() == null || skySnsEmailExistLoginFragmentV2.o == null) {
                return;
            }
            skySnsEmailExistLoginFragmentV2.w.setText(skySnsEmailExistLoginFragmentV2.getString(2131890950) + "(" + (j / 1000) + "s)");
        }
    }
}
