package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l1 extends com.aliexpress.sky.user.util.e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        super(60000L, 1000L);
        this.c = skyPhoneVerifyFrameFragment;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788996531")) {
            iSurgeon.surgeon$dispatch("-1788996531", new Object[]{this});
            return;
        }
        super.onFinish();
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.c;
        if (skyPhoneVerifyFrameFragment.getActivity() == null || (textView = skyPhoneVerifyFrameFragment.u) == null) {
            return;
        }
        textView.setClickable(true);
        skyPhoneVerifyFrameFragment.u.setTextColor(skyPhoneVerifyFrameFragment.getResources().getColor(2131101011));
        skyPhoneVerifyFrameFragment.u.setText(skyPhoneVerifyFrameFragment.getString(2131891050));
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358032031")) {
            iSurgeon.surgeon$dispatch("-358032031", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (60000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.c;
            if (skyPhoneVerifyFrameFragment.getActivity() == null || (textView = skyPhoneVerifyFrameFragment.u) == null) {
                return;
            }
            textView.setClickable(false);
            skyPhoneVerifyFrameFragment.u.setTextColor(skyPhoneVerifyFrameFragment.getResources().getColor(2131101019));
            skyPhoneVerifyFrameFragment.u.setText("(" + (j / 1000) + "s)" + skyPhoneVerifyFrameFragment.getString(2131891050));
        }
    }
}
