package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v1 extends com.aliexpress.sky.user.util.e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        super(60000L, 1000L);
        this.c = skyVerifyForBindFragment;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337095202")) {
            iSurgeon.surgeon$dispatch("1337095202", new Object[]{this});
            return;
        }
        super.onFinish();
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.c;
        if (skyVerifyForBindFragment.getActivity() == null || (textView = skyVerifyForBindFragment.o) == null) {
            return;
        }
        textView.setClickable(true);
        skyVerifyForBindFragment.o.setTextColor(skyVerifyForBindFragment.getResources().getColor(2131101011));
        skyVerifyForBindFragment.o.setText(skyVerifyForBindFragment.getString(2131891050));
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098114284")) {
            iSurgeon.surgeon$dispatch("2098114284", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (60000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkyVerifyForBindFragment skyVerifyForBindFragment = this.c;
            if (skyVerifyForBindFragment.getActivity() == null || (textView = skyVerifyForBindFragment.o) == null) {
                return;
            }
            textView.setClickable(false);
            skyVerifyForBindFragment.o.setTextColor(skyVerifyForBindFragment.getResources().getColor(2131101019));
            skyVerifyForBindFragment.o.setText(MessageFormat.format(skyVerifyForBindFragment.getString(2131886920), Long.valueOf(j / 1000)));
        }
    }
}
