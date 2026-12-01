package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends com.aliexpress.sky.user.util.e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        super(60000L, 1000L);
        this.c = skyEmailVerifyFrameFragmentV2;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600423257")) {
            iSurgeon.surgeon$dispatch("1600423257", new Object[]{this});
            return;
        }
        super.onFinish();
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.c;
        if (skyEmailVerifyFrameFragmentV2.getActivity() == null || (textView = skyEmailVerifyFrameFragmentV2.n) == null) {
            return;
        }
        textView.setClickable(true);
        skyEmailVerifyFrameFragmentV2.n.setTextColor(skyEmailVerifyFrameFragmentV2.getResources().getColor(2131101011));
        skyEmailVerifyFrameFragmentV2.n.setText(skyEmailVerifyFrameFragmentV2.getString(2131891050));
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690966741")) {
            iSurgeon.surgeon$dispatch("1690966741", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (60000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.c;
            if (skyEmailVerifyFrameFragmentV2.getActivity() == null || (textView = skyEmailVerifyFrameFragmentV2.n) == null) {
                return;
            }
            textView.setClickable(false);
            skyEmailVerifyFrameFragmentV2.n.setTextColor(skyEmailVerifyFrameFragmentV2.getResources().getColor(2131101019));
            skyEmailVerifyFrameFragmentV2.n.setText(MessageFormat.format(skyEmailVerifyFrameFragmentV2.getString(2131886920), Long.valueOf(j / 1000)));
        }
    }
}
