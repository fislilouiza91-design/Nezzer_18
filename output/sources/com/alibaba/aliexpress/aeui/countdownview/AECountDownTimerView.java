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
    public View f8686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f8688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f8689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f8690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f8691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HandlerTimer f8694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f8701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f8703r;

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<AECountDownTimerView> f8704a;

        public a(AECountDownTimerView aECountDownTimerView) {
            this.f8704a = new WeakReference<>(aECountDownTimerView);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            AECountDownTimerView aECountDownTimerView = this.f8704a.get();
            if (aECountDownTimerView == null || aECountDownTimerView.f8694i == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                aECountDownTimerView.f8694i.b();
                return;
            }
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (!aECountDownTimerView.isShown() || aECountDownTimerView.f8692g <= 0) {
                    aECountDownTimerView.f8694i.b();
                } else {
                    aECountDownTimerView.f8694i.a();
                }
            }
        }
    }

    public interface b {
    }

    public AECountDownTimerView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f8696k = 500;
        this.f8697l = false;
        this.f8698m = true;
        this.f8699n = false;
        this.f8701p = new a(this);
        this.f8702q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 1.0f);
        this.f8703r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 3.0f);
        a();
    }

    public static void d(TextView textView, int i12) {
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = i12;
        textView.setLayoutParams(layoutParams);
    }

    private void setBottomMargin(TextView textView) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        int i12 = this.f8702q;
        int i13 = this.f8703r;
        layoutParams.setMargins(i13, 0, i13, i12);
        textView.setLayoutParams(layoutParams);
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(2131558981, this);
        this.f8687b = (TextView) findViewById(2131367475);
        this.f8688c = (TextView) findViewById(2131367592);
        this.f8689d = (TextView) findViewById(2131367874);
        this.f8690e = (TextView) findViewById(2131367198);
        this.f8691f = (TextView) findViewById(2131367199);
        this.f8686a = findViewById(2131362976);
        c();
    }

    public final void b(long j12, long j13, long j14) {
        int i12 = (int) (j12 / 10);
        int i13 = (int) (j12 % 10);
        int i14 = (int) (j13 / 10);
        int i15 = (int) (j13 % 10);
        int i16 = (int) (j14 / 10);
        int i17 = (int) (j14 % 10);
        this.f8687b.setText(i12 + "" + i13);
        this.f8688c.setText(i14 + "" + i15);
        this.f8689d.setText(i16 + "" + i17);
    }

    public final void c() {
        if (c.b().a() == null || !av0.b.a()) {
            return;
        }
        String strN = ib0.a.c().n("Floor_Mock_Time", "");
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZone.getDefault().getID()));
            Date date = simpleDateFormat.parse(strN);
            if (date != null) {
                this.f8693h = date.getTime();
            }
        } catch (ParseException e12) {
            l.c("AECountDownTimerView", "parse mock time error:" + e12.toString(), new Object[0]);
        }
    }

    public TextView getColonFirst() {
        return this.f8690e;
    }

    public TextView getColonSecond() {
        return this.f8691f;
    }

    public View getCountDownTimerContainer() {
        return this.f8686a;
    }

    public long getFutureTime() {
        return this.f8692g;
    }

    public TextView getHour() {
        return this.f8687b;
    }

    public TextView getMinute() {
        return this.f8688c;
    }

    public b getOnFinishListener() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public long getRemainingTime() {
        long jC;
        if (this.f8692g <= 0) {
            return -1L;
        }
        if (c.b().a() == null || !av0.b.a()) {
            jC = pm0.b.c();
        } else {
            jC = this.f8693h;
            if (jC == 0) {
                jC = pm0.b.c();
            }
        }
        return this.f8692g - jC;
    }

    public TextView getSecond() {
        return this.f8689d;
    }

    public HandlerTimer getTimer() {
        boolean z12;
        if (this.f8696k != 500) {
            this.f8696k = 500;
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f8694i == null || z12) {
            long j12 = this.f8696k;
            h hVar = new h(this, 2);
            Handler handler = new Handler(Looper.getMainLooper());
            HandlerTimer handlerTimer = new HandlerTimer();
            handlerTimer.f8706b = j12;
            handlerTimer.f8708d = hVar;
            handlerTimer.f8705a = handler;
            handlerTimer.f8707c = HandlerTimer.TimerStatus.Waiting;
            this.f8694i = handlerTimer;
            handlerTimer.f8709e = getContext();
        }
        return this.f8694i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8695j = true;
        HandlerTimer handlerTimer = this.f8694i;
        if (handlerTimer != null && this.f8692g > 0) {
            handlerTimer.a();
        }
        if (this.f8700o) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.f8701p, intentFilter);
        this.f8700o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8695j = false;
        HandlerTimer handlerTimer = this.f8694i;
        if (handlerTimer != null) {
            handlerTimer.b();
        }
        try {
            getContext().unregisterReceiver(this.f8701p);
            this.f8700o = false;
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i12) {
        super.onWindowVisibilityChanged(i12);
        HandlerTimer handlerTimer = this.f8694i;
        if (handlerTimer == null) {
            return;
        }
        if (i12 != 0 || this.f8692g <= 0) {
            handlerTimer.b();
        } else {
            handlerTimer.a();
        }
    }

    public void setCountDownColonColor(int i12) {
        if (i12 != 0) {
            this.f8690e.setTextColor(i12);
            this.f8691f.setTextColor(i12);
        }
    }

    public void setCountDownTextStyle(Typeface typeface, int i12, int i13, int i14) {
        if (typeface != null) {
            this.f8687b.setTypeface(typeface);
            this.f8688c.setTypeface(typeface);
            this.f8689d.setTypeface(typeface);
        }
        if (i12 != 0) {
            float f12 = i12;
            this.f8687b.setTextSize(f12);
            this.f8688c.setTextSize(f12);
            this.f8689d.setTextSize(f12);
            this.f8690e.setTextSize(f12);
            this.f8691f.setTextSize(f12);
        }
        if (i13 != 0) {
            this.f8687b.setTextColor(i13);
            this.f8688c.setTextColor(i13);
            this.f8689d.setTextColor(i13);
        }
        if (i14 == 0 || this.f8697l) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i14);
        int iA = (com.aliexpress.service.utils.a.a(getContext(), 2.0f) * 2) + ((int) this.f8687b.getPaint().measureText("00"));
        if (this.f8698m) {
            gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(getContext(), 4.0f));
            gradientDrawable.setBounds(0, 0, iA, this.f8687b.getHeight());
        } else {
            gradientDrawable.setBounds(0, 0, iA, iA);
            TextView textView = this.f8687b;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.height = iA;
            textView.setLayoutParams(layoutParams);
            TextView textView2 = this.f8688c;
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.height = iA;
            textView2.setLayoutParams(layoutParams2);
            TextView textView3 = this.f8689d;
            ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
            layoutParams3.height = iA;
            textView3.setLayoutParams(layoutParams3);
        }
        if (this.f8699n) {
            setBottomMargin(this.f8690e);
            setBottomMargin(this.f8691f);
        }
        this.f8687b.setBackground(gradientDrawable);
        this.f8688c.setBackground(gradientDrawable);
        this.f8689d.setBackground(gradientDrawable);
        d(this.f8687b, iA);
        d(this.f8688c, iA);
        d(this.f8689d, iA);
    }

    public void setIsAbsoluteCenter(boolean z12) {
        this.f8699n = z12;
    }

    public void setNeedCornerRadius(boolean z12) {
        this.f8698m = z12;
    }

    public void setOnFinishListener(b bVar) {
    }

    public void setPlainMode(boolean z12) {
        if (z12) {
            this.f8687b.setBackground(null);
            this.f8688c.setBackground(null);
            this.f8689d.setBackground(null);
            d(this.f8687b, -2);
            d(this.f8688c, -2);
            d(this.f8689d, -2);
        }
        this.f8697l = z12;
    }

    public void setTimeStamp(long j12) {
        this.f8692g = j12;
    }

    public void showCountDownContainer() {
        this.f8686a.setVisibility(0);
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
        if (this.f8686a == null) {
            return;
        }
        long remainingTime = getRemainingTime();
        if (remainingTime <= 0) {
            this.f8687b.setText("00");
            this.f8688c.setText("00");
            this.f8689d.setText("00");
            HandlerTimer handlerTimer = this.f8694i;
            if (handlerTimer != null) {
                handlerTimer.b();
                this.f8694i = null;
                return;
            }
            return;
        }
        long j12 = 3600000;
        long j13 = remainingTime / j12;
        long j14 = remainingTime - (j12 * j13);
        long j15 = 60000;
        long j16 = j14 / j15;
        long j17 = (j14 - (j15 * j16)) / ((long) 1000);
        if (this.f8697l) {
            aECountDownTimerView = this;
            aECountDownTimerView.b(j13, j16, j17);
        } else if (j13 > 99 || j16 > 60 || j17 > 60) {
            aECountDownTimerView = this;
            aECountDownTimerView.f8687b.setText("99");
            aECountDownTimerView.f8688c.setText("59");
            aECountDownTimerView.f8689d.setText("59");
        } else {
            aECountDownTimerView = this;
            aECountDownTimerView.b(j13, j16, j17);
        }
        showCountDownContainer();
        if (c.b().a() == null || !av0.b.a()) {
            return;
        }
        long j18 = aECountDownTimerView.f8693h;
        if (j18 != 0) {
            aECountDownTimerView.f8693h = j18 + ((long) aECountDownTimerView.f8696k);
        }
    }

    public AECountDownTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8696k = 500;
        this.f8697l = false;
        this.f8698m = true;
        this.f8699n = false;
        this.f8701p = new a(this);
        this.f8702q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 1.0f);
        this.f8703r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 3.0f);
        a();
    }

    public AECountDownTimerView(Context context) {
        super(context);
        this.f8696k = 500;
        this.f8697l = false;
        this.f8698m = true;
        this.f8699n = false;
        this.f8701p = new a(this);
        this.f8702q = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 1.0f);
        this.f8703r = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 3.0f);
        a();
    }
}
