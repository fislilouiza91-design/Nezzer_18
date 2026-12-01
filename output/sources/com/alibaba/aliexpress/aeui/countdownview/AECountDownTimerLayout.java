package com.alibaba.aliexpress.aeui.countdownview;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AECountDownTimerLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AECountDownTimerView f8680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f8682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AECountDownTimerStyleEnum f8683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8685f;

    public enum AECountDownTimerStyleEnum {
        AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC,
        AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP,
        AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN
    }

    public AECountDownTimerLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f8683d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(2131558980, this);
        this.f8681b = (TextView) findViewById(2131367415);
        this.f8682c = (TextView) findViewById(2131368055);
        this.f8680a = (AECountDownTimerView) findViewById(2131361975);
    }

    public void setCountDownColonColor(int i12) {
        this.f8680a.setCountDownColonColor(i12);
    }

    public void setCountDownFinishListener(AECountDownTimerView.b bVar) {
        this.f8680a.setOnFinishListener(bVar);
    }

    public void setCountDownTextStyle(Typeface typeface, int i12, int i13, int i14) {
        setCountDownTextStyle(typeface, i12, i13, i14, true, false);
    }

    public void setCountDownThreshold(int i12) {
        this.f8685f = i12;
    }

    public void setFormatTimeStyle(Typeface typeface, int i12, int i13) {
        if (typeface != null) {
            this.f8681b.setTypeface(typeface);
        }
        if (i12 != 0) {
            this.f8681b.setTextSize(i12);
        }
        if (i13 != 0) {
            this.f8681b.setTextColor(i13);
        }
    }

    public void setLeadingText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f8682c.setVisibility(0);
        this.f8682c.setText(str);
    }

    public void setLeadingTextStyle(Typeface typeface, int i12, int i13) {
        if (typeface != null) {
            this.f8682c.setTypeface(typeface);
        }
        if (i12 != 0) {
            this.f8682c.setTextSize(i12);
        }
        if (i13 != 0) {
            this.f8682c.setTextColor(i13);
        }
        this.f8682c.setVisibility(0);
    }

    public void setPlainMode(boolean z12) {
        this.f8680a.setPlainMode(z12);
    }

    public void setStyle(AECountDownTimerStyleEnum aECountDownTimerStyleEnum) {
        this.f8683d = aECountDownTimerStyleEnum;
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC) {
            this.f8681b.setVisibility(0);
            this.f8680a.setVisibility(0);
        } else if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP) {
            this.f8681b.setVisibility(0);
            this.f8680a.setVisibility(8);
        } else if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN) {
            this.f8681b.setVisibility(8);
            this.f8680a.setVisibility(0);
        }
    }

    public void setTimeStamp(long j12) {
        this.f8684e = j12;
    }

    public void show() {
        long j12 = this.f8684e;
        if (j12 <= 0) {
            return;
        }
        AECountDownTimerStyleEnum aECountDownTimerStyleEnum = this.f8683d;
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP) {
            this.f8681b.setText(b.a(getContext(), this.f8684e));
            return;
        }
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN) {
            this.f8680a.setTimeStamp(j12);
            this.f8680a.start();
        } else if (showCountDownViewWhileAutomatic()) {
            this.f8681b.setVisibility(8);
            this.f8680a.start();
        } else {
            this.f8680a.setVisibility(8);
            this.f8681b.setText(b.a(getContext(), this.f8684e));
        }
    }

    public boolean showCountDownViewWhileAutomatic() {
        this.f8680a.setTimeStamp(this.f8684e);
        return this.f8680a.getRemainingTime() < this.f8685f * 3600000;
    }

    public void setCountDownTextStyle(Typeface typeface, int i12, int i13, int i14, boolean z12) {
        this.f8680a.setNeedCornerRadius(z12);
        this.f8680a.setCountDownTextStyle(typeface, i12, i13, i14);
    }

    public AECountDownTimerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8683d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }

    public void setCountDownTextStyle(Typeface typeface, int i12, int i13, int i14, boolean z12, boolean z13) {
        this.f8680a.setNeedCornerRadius(z12);
        this.f8680a.setIsAbsoluteCenter(z13);
        this.f8680a.setCountDownTextStyle(typeface, i12, i13, i14);
    }

    public AECountDownTimerLayout(Context context) {
        super(context);
        this.f8683d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }
}
