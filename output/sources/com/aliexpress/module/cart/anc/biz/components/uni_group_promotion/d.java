package com.aliexpress.module.cart.anc.biz.components.uni_group_promotion;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ol0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TextView textView, long j12, String str, String str2, long j13) {
        super(j13, 1000L);
        this.f28747a = textView;
        this.f28748b = j12;
        this.f28749c = str;
        this.f28750d = str2;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246367566")) {
            iSurgeon.surgeon$dispatch("-246367566", new Object[]{this});
            return;
        }
        o oVar = o.f64910a;
        String str = this.f28749c;
        String str2 = this.f28750d;
        long j12 = this.f28748b;
        TextView textView = this.f28747a;
        textView.setText(oVar.d(j12, str, str2, textView));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109385124")) {
            iSurgeon.surgeon$dispatch("-2109385124", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        o oVar = o.f64910a;
        String str = this.f28749c;
        String str2 = this.f28750d;
        long j13 = this.f28748b;
        TextView textView = this.f28747a;
        textView.setText(oVar.d(j13, str, str2, textView));
    }
}
