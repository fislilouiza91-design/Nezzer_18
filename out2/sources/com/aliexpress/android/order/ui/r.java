package com.aliexpress.android.order.ui;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TextView a;
    public final /* synthetic */ OrderListActionAreaHolder b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(long j, TextView textView, OrderListActionAreaHolder orderListActionAreaHolder) {
        super(j, 1000L);
        this.a = textView;
        this.b = orderListActionAreaHolder;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590100033")) {
            iSurgeon.surgeon$dispatch("590100033", new Object[]{this});
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText("00:00:00");
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381281005")) {
            iSurgeon.surgeon$dispatch("1381281005", new Object[]{this, Long.valueOf(j)});
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(OrderListActionAreaHolder.W(this.b, j));
    }
}
