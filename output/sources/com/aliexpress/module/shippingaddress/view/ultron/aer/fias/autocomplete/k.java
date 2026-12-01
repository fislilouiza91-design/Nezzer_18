package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete;

import android.os.CountDownTimer;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view.FiasSuggestEmptyView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public CountDownTimer f36955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FiasSuggestEmptyView.AnonymousClass1 f36956b;

    public static final class a extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(long j12) {
            super(300L, j12);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1458280045")) {
                iSurgeon.surgeon$dispatch("1458280045", new Object[]{this});
            } else {
                k.this.f36956b.invoke();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1638754495")) {
                iSurgeon.surgeon$dispatch("-1638754495", new Object[]{this, Long.valueOf(j12)});
            }
        }
    }

    public k(FiasSuggestEmptyView.AnonymousClass1 anonymousClass1) {
        this.f36956b = anonymousClass1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390639234")) {
            iSurgeon.surgeon$dispatch("390639234", new Object[]{this, view});
            return;
        }
        CountDownTimer countDownTimer = this.f36955a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f36955a = new a(300 + ((long) 500)).start();
    }
}
