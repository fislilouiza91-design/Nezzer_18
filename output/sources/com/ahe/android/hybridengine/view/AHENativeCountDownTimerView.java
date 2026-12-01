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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeCountDownTimerView extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int AHE_DIGIT_COUNT_DOUBLE = 2;
    public static final int AHE_DIGIT_COUNT_SINGLE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f7500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f7501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f7502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f7503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f7504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f7505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f7506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f7507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f7508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HandlerTimer f7510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f7516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7518s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7519t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AnonymousClass2 f7520u;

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
            if (aHENativeCountDownTimerView.f7511l) {
                aHENativeCountDownTimerView.updateCountView();
            }
        }
    }

    public interface b {
        void onFinish();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f7513n = 500;
        this.f7515p = 1;
        this.f7517r = true;
        this.f7518s = 0L;
        this.f7520u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f7510k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f7510k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f7509j <= 0) {
                        AHENativeCountDownTimerView.this.f7510k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f7510k.a();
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
        this.f7502c = (TextView) findViewById(2131367475);
        this.f7503d = (TextView) findViewById(2131367592);
        this.f7504e = (TextView) findViewById(2131367874);
        this.f7505f = (TextView) findViewById(2131367590);
        this.f7506g = (TextView) findViewById(2131367198);
        this.f7507h = (TextView) findViewById(2131367199);
        this.f7508i = (TextView) findViewById(2131367200);
        this.f7500a = findViewById(2131362976);
        this.f7501b = (TextView) findViewById(2131366285);
    }

    public TextView getColonFirst() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1889164308") ? (TextView) iSurgeon.surgeon$dispatch("-1889164308", new Object[]{this}) : this.f7506g;
    }

    public TextView getColonSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "167497378") ? (TextView) iSurgeon.surgeon$dispatch("167497378", new Object[]{this}) : this.f7507h;
    }

    public TextView getColonThird() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1330776363") ? (TextView) iSurgeon.surgeon$dispatch("-1330776363", new Object[]{this}) : this.f7508i;
    }

    public View getCountDownTimerContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "854549622") ? (View) iSurgeon.surgeon$dispatch("854549622", new Object[]{this}) : this.f7500a;
    }

    public long getFutureTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1740596845") ? ((Long) iSurgeon.surgeon$dispatch("1740596845", new Object[]{this})).longValue() : this.f7509j;
    }

    public TextView getHour() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033134009") ? (TextView) iSurgeon.surgeon$dispatch("1033134009", new Object[]{this}) : this.f7502c;
    }

    public long getLastTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058186438")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1058186438", new Object[]{this})).longValue();
        }
        if (this.f7509j <= 0) {
            return -1L;
        }
        return this.f7509j - (this.f7517r ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + this.f7518s);
    }

    public TextView getMilli() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-196668344") ? (TextView) iSurgeon.surgeon$dispatch("-196668344", new Object[]{this}) : this.f7505f;
    }

    public TextView getMinute() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426644617") ? (TextView) iSurgeon.surgeon$dispatch("426644617", new Object[]{this}) : this.f7503d;
    }

    public long getOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634214442") ? ((Long) iSurgeon.surgeon$dispatch("634214442", new Object[]{this})).longValue() : this.f7518s;
    }

    public b getOnFinishListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425544942") ? (b) iSurgeon.surgeon$dispatch("1425544942", new Object[]{this}) : this.f7516q;
    }

    public TextView getSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "419330601") ? (TextView) iSurgeon.surgeon$dispatch("419330601", new Object[]{this}) : this.f7504e;
    }

    public TextView getSeeMoreView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445539336") ? (TextView) iSurgeon.surgeon$dispatch("1445539336", new Object[]{this}) : this.f7501b;
    }

    public HandlerTimer getTimer() {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607919352")) {
            return (HandlerTimer) iSurgeon.surgeon$dispatch("1607919352", new Object[]{this});
        }
        int i12 = this.f7514o ? 50 : 500;
        if (this.f7513n != i12) {
            this.f7513n = i12;
            z12 = true;
        }
        if (this.f7510k == null || z12) {
            long j12 = this.f7513n;
            a aVar = new a();
            Handler handler = new Handler(Looper.getMainLooper());
            HandlerTimer handlerTimer = new HandlerTimer();
            handlerTimer.f6868b = j12;
            handlerTimer.f6870d = aVar;
            handlerTimer.f6867a = handler;
            handlerTimer.f6869c = HandlerTimer.TimerStatus.Waiting;
            this.f7510k = handlerTimer;
        }
        return this.f7510k;
    }

    public void hideCountDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927243312")) {
            iSurgeon.surgeon$dispatch("-1927243312", new Object[]{this});
        } else if (!this.f7512m) {
            showCountDown();
        } else {
            this.f7501b.setVisibility(0);
            this.f7500a.setVisibility(8);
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
        this.f7511l = true;
        HandlerTimer handlerTimer = this.f7510k;
        if (handlerTimer != null && this.f7509j > 0) {
            handlerTimer.a();
        }
        if (this.f7519t) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.f7520u, intentFilter);
        this.f7519t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138047776")) {
            iSurgeon.surgeon$dispatch("-138047776", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        this.f7511l = false;
        HandlerTimer handlerTimer = this.f7510k;
        if (handlerTimer != null) {
            handlerTimer.b();
        }
        try {
            getContext().unregisterReceiver(this.f7520u);
            this.f7519t = false;
        } catch (Exception e12) {
            b5.a.e("DCountDownTimerView", e12, new String[0]);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504854871")) {
            iSurgeon.surgeon$dispatch("504854871", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        super.onWindowVisibilityChanged(i12);
        HandlerTimer handlerTimer = this.f7510k;
        if (handlerTimer == null) {
            return;
        }
        if (i12 != 0 || this.f7509j <= 0) {
            handlerTimer.b();
        } else {
            handlerTimer.a();
        }
    }

    public void setCurrentTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232851587")) {
            iSurgeon.surgeon$dispatch("-232851587", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f7517r = false;
            this.f7518s = j12 - SystemClock.elapsedRealtime();
        }
    }

    public void setFutureTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478772599")) {
            iSurgeon.surgeon$dispatch("1478772599", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f7509j = j12;
        }
    }

    public void setMilliSecondDigitCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684703559")) {
            iSurgeon.surgeon$dispatch("-684703559", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7515p = i12;
        }
    }

    public void setOnFinishListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537851790")) {
            iSurgeon.surgeon$dispatch("-537851790", new Object[]{this, bVar});
        } else {
            this.f7516q = bVar;
        }
    }

    public void setShowMilliSecond(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404850187")) {
            iSurgeon.surgeon$dispatch("1404850187", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f7514o = z12;
        }
    }

    public void setShowSeeMoreText(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884574463")) {
            iSurgeon.surgeon$dispatch("1884574463", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f7512m = z12;
        }
    }

    public void showCountDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581766411")) {
            iSurgeon.surgeon$dispatch("1581766411", new Object[]{this});
        } else {
            this.f7501b.setVisibility(8);
            this.f7500a.setVisibility(0);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864231963")) {
            iSurgeon.surgeon$dispatch("-864231963", new Object[]{this});
            return;
        }
        if (this.f7500a == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime <= 0) {
            hideCountDown();
            this.f7502c.setText("00");
            this.f7503d.setText("00");
            this.f7504e.setText("00");
            HandlerTimer handlerTimer = this.f7510k;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f7510k = null;
            }
            b bVar = this.f7516q;
            if (bVar != null) {
                bVar.onFinish();
                return;
            }
            return;
        }
        long j12 = 3600000;
        long j13 = lastTime / j12;
        long j14 = lastTime - (j12 * j13);
        long j15 = 60000;
        long j16 = j14 / j15;
        long j17 = (j14 - (j15 * j16)) / ((long) 1000);
        if (j13 > 99 || j16 > 60 || j17 > 60) {
            this.f7502c.setText("99");
            this.f7503d.setText("59");
            this.f7504e.setText("59");
        } else {
            int i12 = (int) (j13 / 10);
            int i13 = (int) (j13 % 10);
            int i14 = (int) (j16 / 10);
            int i15 = (int) (j16 % 10);
            int i16 = (int) (j17 / 10);
            int i17 = (int) (j17 % 10);
            this.f7502c.setText(i12 + "" + i13);
            this.f7503d.setText(i14 + "" + i15);
            this.f7504e.setText(i16 + "" + i17);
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
        if (this.f7500a == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime <= 0) {
            hideCountDown();
            this.f7502c.setText("00");
            this.f7503d.setText("00");
            this.f7504e.setText("00");
            int i12 = this.f7515p;
            if (i12 == 1) {
                this.f7505f.setText("0");
            } else if (i12 == 2) {
                this.f7505f.setText("00");
            }
            HandlerTimer handlerTimer = this.f7510k;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f7510k = null;
            }
            b bVar = this.f7516q;
            if (bVar != null) {
                bVar.onFinish();
                return;
            }
            return;
        }
        long j12 = 3600000;
        long j13 = lastTime / j12;
        long j14 = lastTime - (j12 * j13);
        long j15 = 60000;
        long j16 = j14 / j15;
        long j17 = j14 - (j15 * j16);
        long j18 = 1000;
        long j19 = j17 / j18;
        long j22 = (j17 - (j18 * j19)) / ((long) 1);
        if (j13 > 99 || j16 > 60 || j19 > 60 || (j13 == 0 && j16 == 0 && j19 == 0 && j22 == 0)) {
            this.f7502c.setText("99");
            this.f7503d.setText("59");
            this.f7504e.setText("59");
            int i13 = this.f7515p;
            if (i13 == 1) {
                this.f7505f.setText("9");
            } else if (i13 == 2) {
                this.f7505f.setText("99");
            }
        } else {
            int i14 = (int) (j22 / 100);
            int i15 = (int) ((j22 % 100) / 10);
            this.f7502c.setText(((int) (j13 / 10)) + "" + ((int) (j13 % 10)));
            this.f7503d.setText(((int) (j16 / 10)) + "" + ((int) (j16 % 10)));
            this.f7504e.setText(((int) (j19 / 10)) + "" + ((int) (j19 % 10)));
            int i16 = this.f7515p;
            if (i16 == 1) {
                this.f7505f.setText(String.valueOf(i14));
            } else if (i16 == 2) {
                this.f7505f.setText(i14 + "" + i15);
            }
        }
        showCountDown();
    }

    public void updateCountView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112924532")) {
            iSurgeon.surgeon$dispatch("112924532", new Object[]{this});
        } else if (this.f7514o) {
            updateCountDownViewTimeWithMilli();
        } else {
            updateCountDownViewTime();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7513n = 500;
        this.f7515p = 1;
        this.f7517r = true;
        this.f7518s = 0L;
        this.f7520u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f7510k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f7510k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f7509j <= 0) {
                        AHENativeCountDownTimerView.this.f7510k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f7510k.a();
                    }
                }
            }
        };
        a();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.ahe.android.hybridengine.view.AHENativeCountDownTimerView$2] */
    public AHENativeCountDownTimerView(Context context) {
        super(context);
        this.f7513n = 500;
        this.f7515p = 1;
        this.f7517r = true;
        this.f7518s = 0L;
        this.f7520u = new BroadcastReceiver() { // from class: com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1797306628")) {
                    iSurgeon.surgeon$dispatch("-1797306628", new Object[]{this, context2, intent});
                    return;
                }
                if (AHENativeCountDownTimerView.this.f7510k == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeCountDownTimerView.this.f7510k.b();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!AHENativeCountDownTimerView.this.isShown() || AHENativeCountDownTimerView.this.f7509j <= 0) {
                        AHENativeCountDownTimerView.this.f7510k.b();
                    } else {
                        AHENativeCountDownTimerView.this.f7510k.a();
                    }
                }
            }
        };
        a();
    }
}
