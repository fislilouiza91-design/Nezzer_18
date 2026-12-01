package com.aliexpress.w.library.page.open.fragment;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OpenVerifyEmailFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(OpenVerifyEmailFragment openVerifyEmailFragment, long j) {
        super(j, 1000L);
        this.a = openVerifyEmailFragment;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727550043")) {
            iSurgeon.surgeon$dispatch("727550043", new Object[]{this});
            return;
        }
        OpenVerifyEmailFragment openVerifyEmailFragment = this.a;
        f0 f0Var = openVerifyEmailFragment.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var.b.setText(openVerifyEmailFragment.v3());
        f0 f0Var2 = openVerifyEmailFragment.o;
        if (f0Var2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var2.b.setTextColor(OpenVerifyEmailFragment.s3(openVerifyEmailFragment));
        f0 f0Var3 = openVerifyEmailFragment.o;
        if (f0Var3 != null) {
            f0Var3.b.setEnabled(true);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241555")) {
            iSurgeon.surgeon$dispatch("241555", new Object[]{this, Long.valueOf(j)});
            return;
        }
        int i = (int) (j / ((long) 1000));
        OpenVerifyEmailFragment openVerifyEmailFragment = this.a;
        f0 f0Var = openVerifyEmailFragment.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var.b.setText(OpenVerifyEmailFragment.t3(openVerifyEmailFragment, i));
        f0 f0Var2 = openVerifyEmailFragment.o;
        if (f0Var2 != null) {
            f0Var2.b.setTextColor(OpenVerifyEmailFragment.u3(openVerifyEmailFragment));
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }
}
