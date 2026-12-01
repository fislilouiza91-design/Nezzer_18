package com.alibaba.aliexpress.aeui.countdownview;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.h;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AECountDownTimerView extends RelativeLayout {
    public static boolean isFixMemLeak = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f6582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f6585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f6586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f6587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HandlerTimer f6590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6596o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f6597p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6598q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f6599r;

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<AECountDownTimerView> f6600a;

        public a(AECountDownTimerView aECountDownTimerView) {
            this.f6600a = new WeakReference<>(aECountDownTimerView);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            AECountDownTimerView aECountDownTimerView = this.f6600a.get();
            if (aECountDownTimerView == null || aECountDownTimerView.f6590i == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                aECountDownTimerView.f6590i.b();
                return;
            }
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (!aECountDownTimerView.isShown() || aECountDownTimerView.f6588g <= 0) {
                    aECountDownTimerView.f6590i.b();
                } else {
                    aECountDownTimerView.f6590i.a();
                }
            }
        }
    }

    public interface b {
    }

    public AECountDownTimerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6592k = 500;
        this.f6593l = false;
        this.f6594m = true;
        this.f6595n = false;
        this.f6597p = new a(this);
        this.f6598q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 1.0f);
        this.f6599r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 3.0f);
        a();
    }

    public static void d(TextView textView, int i10) {
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = i10;
        textView.setLayoutParams(layoutParams);
    }

    private void setBottomMargin(TextView textView) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        int i10 = this.f6598q;
        int i11 = this.f6599r;
        layoutParams.setMargins(i11, 0, i11, i10);
        textView.setLayoutParams(layoutParams);
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(2131558981, this);
        this.f6583b = (TextView) findViewById(2131367475);
        this.f6584c = (TextView) findViewById(2131367592);
        this.f6585d = (TextView) findViewById(2131367874);
        this.f6586e = (TextView) findViewById(2131367198);
        this.f6587f = (TextView) findViewById(2131367199);
        this.f6582a = findViewById(2131362976);
        c();
    }

    public final void b(long j10, long j11, long j12) {
        int i10 = (int) (j10 / 10);
        int i11 = (int) (j10 % 10);
        int i12 = (int) (j11 / 10);
        int i13 = (int) (j11 % 10);
        int i14 = (int) (j12 / 10);
        int i15 = (int) (j12 % 10);
        this.f6583b.setText(i10 + CodeInputView.EMPTY_TEXT + i11);
        this.f6584c.setText(i12 + CodeInputView.EMPTY_TEXT + i13);
        this.f6585d.setText(i14 + CodeInputView.EMPTY_TEXT + i15);
    }

    public final void c() {
        if (c.b().a() == null || !av0.b.a()) {
            return;
        }
        String strN = ib0.a.c().n("Floor_Mock_Time", CodeInputView.EMPTY_TEXT);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
            Date date = simpleDateFormat.parse(strN);
            if (date != null) {
                this.f6589h = date.getTime();
            }
        } catch (ParseException e10) {
            l.c("AECountDownTimerView", "parse mock time error:" + e10.toString(), new Object[0]);
        }
    }

    public TextView getColonFirst() {
        return this.f6586e;
    }

    public TextView getColonSecond() {
        return this.f6587f;
    }

    public View getCountDownTimerContainer() {
        return this.f6582a;
    }

    public long getFutureTime() {
        return this.f6588g;
    }

    public TextView getHour() {
        return this.f6583b;
    }

    public TextView getMinute() {
        return this.f6584c;
    }

    public b getOnFinishListener() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public long getRemainingTime() {
        long jC;
        if (this.f6588g <= 0) {
            return -1L;
        }
        if (c.b().a() == null || !av0.b.a()) {
            jC = pm0.b.c();
        } else {
            jC = this.f6589h;
            if (jC == 0) {
                jC = pm0.b.c();
            }
        }
        return this.f6588g - jC;
    }

    public TextView getSecond() {
        return this.f6585d;
    }

    public HandlerTimer getTimer() {
        boolean z10;
        if (this.f6592k != 500) {
            this.f6592k = 500;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f6590i == null || z10) {
            long j10 = this.f6592k;
            h hVar = new h(this, 2);
            Handler handler = new Handler(Looper.getMainLooper());
            HandlerTimer handlerTimer = new HandlerTimer();
            handlerTimer.f6602b = j10;
            handlerTimer.f6604d = hVar;
            handlerTimer.f6601a = handler;
            handlerTimer.f6603c = HandlerTimer.TimerStatus.Waiting;
            this.f6590i = handlerTimer;
            handlerTimer.f6605e = getContext();
        }
        return this.f6590i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6591j = true;
        HandlerTimer handlerTimer = this.f6590i;
        if (handlerTimer != null && this.f6588g > 0) {
            handlerTimer.a();
        }
        if (this.f6596o) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.f6597p, intentFilter);
        this.f6596o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6591j = false;
        HandlerTimer handlerTimer = this.f6590i;
        if (handlerTimer != null) {
            handlerTimer.b();
        }
        try {
            getContext().unregisterReceiver(this.f6597p);
            this.f6596o = false;
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        HandlerTimer handlerTimer = this.f6590i;
        if (handlerTimer == null) {
            return;
        }
        if (i10 != 0 || this.f6588g <= 0) {
            handlerTimer.b();
        } else {
            handlerTimer.a();
        }
    }

    public void setCountDownColonColor(int i10) {
        if (i10 != 0) {
            this.f6586e.setTextColor(i10);
            this.f6587f.setTextColor(i10);
        }
    }

    public void setCountDownTextStyle(Typeface typeface, int i10, int i11, int i12) {
        if (typeface != null) {
            this.f6583b.setTypeface(typeface);
            this.f6584c.setTypeface(typeface);
            this.f6585d.setTypeface(typeface);
        }
        if (i10 != 0) {
            float f10 = i10;
            this.f6583b.setTextSize(f10);
            this.f6584c.setTextSize(f10);
            this.f6585d.setTextSize(f10);
            this.f6586e.setTextSize(f10);
            this.f6587f.setTextSize(f10);
        }
        if (i11 != 0) {
            this.f6583b.setTextColor(i11);
            this.f6584c.setTextColor(i11);
            this.f6585d.setTextColor(i11);
        }
        if (i12 == 0 || this.f6593l) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i12);
        int iA = (com.aliexpress.service.utils.a.a(getContext(), 2.0f) * 2) + ((int) this.f6583b.getPaint().measureText("00"));
        if (this.f6594m) {
            gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(getContext(), 4.0f));
            gradientDrawable.setBounds(0, 0, iA, this.f6583b.getHeight());
        } else {
            gradientDrawable.setBounds(0, 0, iA, iA);
            TextView textView = this.f6583b;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.height = iA;
            textView.setLayoutParams(layoutParams);
            TextView textView2 = this.f6584c;
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.height = iA;
            textView2.setLayoutParams(layoutParams2);
            TextView textView3 = this.f6585d;
            ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
            layoutParams3.height = iA;
            textView3.setLayoutParams(layoutParams3);
        }
        if (this.f6595n) {
            setBottomMargin(this.f6586e);
            setBottomMargin(this.f6587f);
        }
        this.f6583b.setBackground(gradientDrawable);
        this.f6584c.setBackground(gradientDrawable);
        this.f6585d.setBackground(gradientDrawable);
        d(this.f6583b, iA);
        d(this.f6584c, iA);
        d(this.f6585d, iA);
    }

    public void setIsAbsoluteCenter(boolean z10) {
        this.f6595n = z10;
    }

    public void setNeedCornerRadius(boolean z10) {
        this.f6594m = z10;
    }

    public void setOnFinishListener(b bVar) {
    }

    public void setPlainMode(boolean z10) {
        if (z10) {
            this.f6583b.setBackground(null);
            this.f6584c.setBackground(null);
            this.f6585d.setBackground(null);
            d(this.f6583b, -2);
            d(this.f6584c, -2);
            d(this.f6585d, -2);
        }
        this.f6593l = z10;
    }

    public void setTimeStamp(long j10) {
        this.f6588g = j10;
    }

    public void showCountDownContainer() {
        this.f6582a.setVisibility(0);
    }

    public void start() {
        showCountDownContainer();
        updateCountDownViewTime();
        c();
        if (getRemainingTime() > 0) {
            getTimer().a();
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTime() {
        AECountDownTimerView aECountDownTimerView;
        if (this.f6582a == null) {
            return;
        }
        long remainingTime = getRemainingTime();
        if (remainingTime <= 0) {
            this.f6583b.setText("00");
            this.f6584c.setText("00");
            this.f6585d.setText("00");
            HandlerTimer handlerTimer = this.f6590i;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f6590i = null;
                return;
            }
            return;
        }
        long j10 = 3600000;
        long j11 = remainingTime / j10;
        long j12 = remainingTime - (j10 * j11);
        long j13 = 60000;
        long j14 = j12 / j13;
        long j15 = (j12 - (j13 * j14)) / ((long) 1000);
        if (this.f6593l) {
            aECountDownTimerView = this;
            aECountDownTimerView.b(j11, j14, j15);
        } else if (j11 > 99 || j14 > 60 || j15 > 60) {
            aECountDownTimerView = this;
            aECountDownTimerView.f6583b.setText("99");
            aECountDownTimerView.f6584c.setText("59");
            aECountDownTimerView.f6585d.setText("59");
        } else {
            aECountDownTimerView = this;
            aECountDownTimerView.b(j11, j14, j15);
        }
        showCountDownContainer();
        if (c.b().a() == null || !av0.b.a()) {
            return;
        }
        long j16 = aECountDownTimerView.f6589h;
        if (j16 != 0) {
            aECountDownTimerView.f6589h = j16 + ((long) aECountDownTimerView.f6592k);
        }
    }

    public AECountDownTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6592k = 500;
        this.f6593l = false;
        this.f6594m = true;
        this.f6595n = false;
        this.f6597p = new a(this);
        this.f6598q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 1.0f);
        this.f6599r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 3.0f);
        a();
    }

    public AECountDownTimerView(Context context) {
        super(context);
        this.f6592k = 500;
        this.f6593l = false;
        this.f6594m = true;
        this.f6595n = false;
        this.f6597p = new a(this);
        this.f6598q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 1.0f);
        this.f6599r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 3.0f);
        a();
    }
}
