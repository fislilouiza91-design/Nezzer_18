package com.ahe.android.hybridengine.view;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ahe.android.hybrid.view.HandlerTimer;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeCountDownTimerView extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int AHE_DIGIT_COUNT_DOUBLE = 2;
    public static final int AHE_DIGIT_COUNT_SINGLE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f5397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f5398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f5399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f5400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f5401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f5402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f5403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f5404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f5405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HandlerTimer f5407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f5413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5415s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5416t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AnonymousClass2 f5417u;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-144059711")) {
                iSurgeon.surgeon$dispatch("-144059711", new Object[]{this});
                return;
            }
            AHENativeCountDownTimerView aHENativeCountDownTimerView = AHENativeCountDownTimerView.this;
            if (aHENativeCountDownTimerView.f5408l) {
                aHENativeCountDownTimerView.updateCountView();
            }
        }
    }

    public interface b {
        void onFinish();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5410n = 500;
        this.f5412p = 1;
        this.f5414r = true;
        this.f5415s = 0L;
        this.f5417u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f5407k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f5407k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f5406j <= 0) {
                        AHENativeCountDownTimerView.this.f5407k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f5407k.a();
                    }
                }
            }
        };
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39982395")) {
            iSurgeon.surgeon$dispatch("39982395", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131559547, this);
        this.f5399c = (TextView) findViewById(2131367475);
        this.f5400d = (TextView) findViewById(2131367592);
        this.f5401e = (TextView) findViewById(2131367874);
        this.f5402f = (TextView) findViewById(2131367590);
        this.f5403g = (TextView) findViewById(2131367198);
        this.f5404h = (TextView) findViewById(2131367199);
        this.f5405i = (TextView) findViewById(2131367200);
        this.f5397a = findViewById(2131362976);
        this.f5398b = (TextView) findViewById(2131366285);
    }

    public TextView getColonFirst() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1889164308") ? (TextView) iSurgeon.surgeon$dispatch("-1889164308", new Object[]{this}) : this.f5403g;
    }

    public TextView getColonSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "167497378") ? (TextView) iSurgeon.surgeon$dispatch("167497378", new Object[]{this}) : this.f5404h;
    }

    public TextView getColonThird() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1330776363") ? (TextView) iSurgeon.surgeon$dispatch("-1330776363", new Object[]{this}) : this.f5405i;
    }

    public View getCountDownTimerContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "854549622") ? (View) iSurgeon.surgeon$dispatch("854549622", new Object[]{this}) : this.f5397a;
    }

    public long getFutureTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1740596845") ? ((Long) iSurgeon.surgeon$dispatch("1740596845", new Object[]{this})).longValue() : this.f5406j;
    }

    public TextView getHour() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033134009") ? (TextView) iSurgeon.surgeon$dispatch("1033134009", new Object[]{this}) : this.f5399c;
    }

    public long getLastTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058186438")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1058186438", new Object[]{this})).longValue();
        }
        if (this.f5406j <= 0) {
            return -1L;
        }
        return this.f5406j - (this.f5414r ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + this.f5415s);
    }

    public TextView getMilli() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-196668344") ? (TextView) iSurgeon.surgeon$dispatch("-196668344", new Object[]{this}) : this.f5402f;
    }

    public TextView getMinute() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426644617") ? (TextView) iSurgeon.surgeon$dispatch("426644617", new Object[]{this}) : this.f5400d;
    }

    public long getOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634214442") ? ((Long) iSurgeon.surgeon$dispatch("634214442", new Object[]{this})).longValue() : this.f5415s;
    }

    public b getOnFinishListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425544942") ? (b) iSurgeon.surgeon$dispatch("1425544942", new Object[]{this}) : this.f5413q;
    }

    public TextView getSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "419330601") ? (TextView) iSurgeon.surgeon$dispatch("419330601", new Object[]{this}) : this.f5401e;
    }

    public TextView getSeeMoreView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445539336") ? (TextView) iSurgeon.surgeon$dispatch("1445539336", new Object[]{this}) : this.f5398b;
    }

    public HandlerTimer getTimer() {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607919352")) {
            return (HandlerTimer) iSurgeon.surgeon$dispatch("1607919352", new Object[]{this});
        }
        int i10 = this.f5411o ? 50 : 500;
        if (this.f5410n != i10) {
            this.f5410n = i10;
            z10 = true;
        }
        if (this.f5407k == null || z10) {
            long j10 = this.f5410n;
            a aVar = new a();
            Handler handler = new Handler(Looper.getMainLooper());
            HandlerTimer handlerTimer = new HandlerTimer();
            handlerTimer.f4765b = j10;
            handlerTimer.f4767d = aVar;
            handlerTimer.f4764a = handler;
            handlerTimer.f4766c = HandlerTimer.TimerStatus.Waiting;
            this.f5407k = handlerTimer;
        }
        return this.f5407k;
    }

    public void hideCountDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927243312")) {
            iSurgeon.surgeon$dispatch("-1927243312", new Object[]{this});
        } else if (!this.f5409m) {
            showCountDown();
        } else {
            this.f5398b.setVisibility(0);
            this.f5397a.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164560131")) {
            iSurgeon.surgeon$dispatch("-164560131", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        this.f5408l = true;
        HandlerTimer handlerTimer = this.f5407k;
        if (handlerTimer != null && this.f5406j > 0) {
            handlerTimer.a();
        }
        if (this.f5416t) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.f5417u, intentFilter);
        this.f5416t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138047776")) {
            iSurgeon.surgeon$dispatch("-138047776", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        this.f5408l = false;
        HandlerTimer handlerTimer = this.f5407k;
        if (handlerTimer != null) {
            handlerTimer.b();
        }
        try {
            getContext().unregisterReceiver(this.f5417u);
            this.f5416t = false;
        } catch (Exception e10) {
            b5.a.e("DCountDownTimerView", e10, new String[0]);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504854871")) {
            iSurgeon.surgeon$dispatch("504854871", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.onWindowVisibilityChanged(i10);
        HandlerTimer handlerTimer = this.f5407k;
        if (handlerTimer == null) {
            return;
        }
        if (i10 != 0 || this.f5406j <= 0) {
            handlerTimer.b();
        } else {
            handlerTimer.a();
        }
    }

    public void setCurrentTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232851587")) {
            iSurgeon.surgeon$dispatch("-232851587", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f5414r = false;
            this.f5415s = j10 - SystemClock.elapsedRealtime();
        }
    }

    public void setFutureTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478772599")) {
            iSurgeon.surgeon$dispatch("1478772599", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f5406j = j10;
        }
    }

    public void setMilliSecondDigitCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684703559")) {
            iSurgeon.surgeon$dispatch("-684703559", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5412p = i10;
        }
    }

    public void setOnFinishListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537851790")) {
            iSurgeon.surgeon$dispatch("-537851790", new Object[]{this, bVar});
        } else {
            this.f5413q = bVar;
        }
    }

    public void setShowMilliSecond(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404850187")) {
            iSurgeon.surgeon$dispatch("1404850187", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5411o = z10;
        }
    }

    public void setShowSeeMoreText(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884574463")) {
            iSurgeon.surgeon$dispatch("1884574463", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5409m = z10;
        }
    }

    public void showCountDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581766411")) {
            iSurgeon.surgeon$dispatch("1581766411", new Object[]{this});
        } else {
            this.f5398b.setVisibility(8);
            this.f5397a.setVisibility(0);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864231963")) {
            iSurgeon.surgeon$dispatch("-864231963", new Object[]{this});
            return;
        }
        if (this.f5397a == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime <= 0) {
            hideCountDown();
            this.f5399c.setText("00");
            this.f5400d.setText("00");
            this.f5401e.setText("00");
            HandlerTimer handlerTimer = this.f5407k;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f5407k = null;
            }
            b bVar = this.f5413q;
            if (bVar != null) {
                bVar.onFinish();
                return;
            }
            return;
        }
        long j10 = 3600000;
        long j11 = lastTime / j10;
        long j12 = lastTime - (j10 * j11);
        long j13 = 60000;
        long j14 = j12 / j13;
        long j15 = (j12 - (j13 * j14)) / ((long) 1000);
        if (j11 > 99 || j14 > 60 || j15 > 60) {
            this.f5399c.setText("99");
            this.f5400d.setText("59");
            this.f5401e.setText("59");
        } else {
            int i10 = (int) (j11 / 10);
            int i11 = (int) (j11 % 10);
            int i12 = (int) (j14 / 10);
            int i13 = (int) (j14 % 10);
            int i14 = (int) (j15 / 10);
            int i15 = (int) (j15 % 10);
            this.f5399c.setText(i10 + CodeInputView.EMPTY_TEXT + i11);
            this.f5400d.setText(i12 + CodeInputView.EMPTY_TEXT + i13);
            this.f5401e.setText(i14 + CodeInputView.EMPTY_TEXT + i15);
        }
        showCountDown();
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTimeWithMilli() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708733666")) {
            iSurgeon.surgeon$dispatch("-1708733666", new Object[]{this});
            return;
        }
        if (this.f5397a == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime <= 0) {
            hideCountDown();
            this.f5399c.setText("00");
            this.f5400d.setText("00");
            this.f5401e.setText("00");
            int i10 = this.f5412p;
            if (i10 == 1) {
                this.f5402f.setText(SplashScreen.track.spmD);
            } else if (i10 == 2) {
                this.f5402f.setText("00");
            }
            HandlerTimer handlerTimer = this.f5407k;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f5407k = null;
            }
            b bVar = this.f5413q;
            if (bVar != null) {
                bVar.onFinish();
                return;
            }
            return;
        }
        long j10 = 3600000;
        long j11 = lastTime / j10;
        long j12 = lastTime - (j10 * j11);
        long j13 = 60000;
        long j14 = j12 / j13;
        long j15 = j12 - (j13 * j14);
        long j16 = 1000;
        long j17 = j15 / j16;
        long j18 = (j15 - (j16 * j17)) / ((long) 1);
        if (j11 > 99 || j14 > 60 || j17 > 60 || (j11 == 0 && j14 == 0 && j17 == 0 && j18 == 0)) {
            this.f5399c.setText("99");
            this.f5400d.setText("59");
            this.f5401e.setText("59");
            int i11 = this.f5412p;
            if (i11 == 1) {
                this.f5402f.setText(q.UNKNOWN_FAILED);
            } else if (i11 == 2) {
                this.f5402f.setText("99");
            }
        } else {
            int i12 = (int) (j18 / 100);
            int i13 = (int) ((j18 % 100) / 10);
            this.f5399c.setText(((int) (j11 / 10)) + CodeInputView.EMPTY_TEXT + ((int) (j11 % 10)));
            this.f5400d.setText(((int) (j14 / 10)) + CodeInputView.EMPTY_TEXT + ((int) (j14 % 10)));
            this.f5401e.setText(((int) (j17 / 10)) + CodeInputView.EMPTY_TEXT + ((int) (j17 % 10)));
            int i14 = this.f5412p;
            if (i14 == 1) {
                this.f5402f.setText(String.valueOf(i12));
            } else if (i14 == 2) {
                this.f5402f.setText(i12 + CodeInputView.EMPTY_TEXT + i13);
            }
        }
        showCountDown();
    }

    public void updateCountView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112924532")) {
            iSurgeon.surgeon$dispatch("112924532", new Object[]{this});
        } else if (this.f5411o) {
            updateCountDownViewTimeWithMilli();
        } else {
            updateCountDownViewTime();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5410n = 500;
        this.f5412p = 1;
        this.f5414r = true;
        this.f5415s = 0L;
        this.f5417u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f5407k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f5407k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f5406j <= 0) {
                        AHENativeCountDownTimerView.this.f5407k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f5407k.a();
                    }
                }
            }
        };
        a();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context) {
        super(context);
        this.f5410n = 500;
        this.f5412p = 1;
        this.f5414r = true;
        this.f5415s = 0L;
        this.f5417u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f5407k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f5407k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f5406j <= 0) {
                        AHENativeCountDownTimerView.this.f5407k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f5407k.a();
                    }
                }
            }
        };
        a();
    }
}
