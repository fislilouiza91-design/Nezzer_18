package com.alibaba.aliexpress.aeui.countdownview;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AECountDownTimerLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AECountDownTimerView f6576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AECountDownTimerStyleEnum f6579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6581f;

    public enum AECountDownTimerStyleEnum {
        AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC,
        AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP,
        AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN
    }

    public AECountDownTimerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6579d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(2131558980, this);
        this.f6577b = (TextView) findViewById(2131367415);
        this.f6578c = (TextView) findViewById(2131368055);
        this.f6576a = (AECountDownTimerView) findViewById(2131361975);
    }

    public void setCountDownColonColor(int i10) {
        this.f6576a.setCountDownColonColor(i10);
    }

    public void setCountDownFinishListener(AECountDownTimerView.b bVar) {
        this.f6576a.setOnFinishListener(bVar);
    }

    public void setCountDownTextStyle(Typeface typeface, int i10, int i11, int i12) {
        setCountDownTextStyle(typeface, i10, i11, i12, true, false);
    }

    public void setCountDownThreshold(int i10) {
        this.f6581f = i10;
    }

    public void setFormatTimeStyle(Typeface typeface, int i10, int i11) {
        if (typeface != null) {
            this.f6577b.setTypeface(typeface);
        }
        if (i10 != 0) {
            this.f6577b.setTextSize(i10);
        }
        if (i11 != 0) {
            this.f6577b.setTextColor(i11);
        }
    }

    public void setLeadingText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f6578c.setVisibility(0);
        this.f6578c.setText(str);
    }

    public void setLeadingTextStyle(Typeface typeface, int i10, int i11) {
        if (typeface != null) {
            this.f6578c.setTypeface(typeface);
        }
        if (i10 != 0) {
            this.f6578c.setTextSize(i10);
        }
        if (i11 != 0) {
            this.f6578c.setTextColor(i11);
        }
        this.f6578c.setVisibility(0);
    }

    public void setPlainMode(boolean z10) {
        this.f6576a.setPlainMode(z10);
    }

    public void setStyle(AECountDownTimerStyleEnum aECountDownTimerStyleEnum) {
        this.f6579d = aECountDownTimerStyleEnum;
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC) {
            this.f6577b.setVisibility(0);
            this.f6576a.setVisibility(0);
        } else if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP) {
            this.f6577b.setVisibility(0);
            this.f6576a.setVisibility(8);
        } else if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN) {
            this.f6577b.setVisibility(8);
            this.f6576a.setVisibility(0);
        }
    }

    public void setTimeStamp(long j10) {
        this.f6580e = j10;
    }

    public void show() {
        long j10 = this.f6580e;
        if (j10 <= 0) {
            return;
        }
        AECountDownTimerStyleEnum aECountDownTimerStyleEnum = this.f6579d;
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP) {
            this.f6577b.setText(b.a(getContext(), this.f6580e));
            return;
        }
        if (aECountDownTimerStyleEnum == AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN) {
            this.f6576a.setTimeStamp(j10);
            this.f6576a.start();
        } else if (showCountDownViewWhileAutomatic()) {
            this.f6577b.setVisibility(8);
            this.f6576a.start();
        } else {
            this.f6576a.setVisibility(8);
            this.f6577b.setText(b.a(getContext(), this.f6580e));
        }
    }

    public boolean showCountDownViewWhileAutomatic() {
        this.f6576a.setTimeStamp(this.f6580e);
        return this.f6576a.getRemainingTime() < this.f6581f * FelinCountDownView.HOURS_MILL;
    }

    public void setCountDownTextStyle(Typeface typeface, int i10, int i11, int i12, boolean z10) {
        this.f6576a.setNeedCornerRadius(z10);
        this.f6576a.setCountDownTextStyle(typeface, i10, i11, i12);
    }

    public AECountDownTimerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6579d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }

    public void setCountDownTextStyle(Typeface typeface, int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f6576a.setNeedCornerRadius(z10);
        this.f6576a.setIsAbsoluteCenter(z11);
        this.f6576a.setCountDownTextStyle(typeface, i10, i11, i12);
    }

    public AECountDownTimerLayout(Context context) {
        super(context);
        this.f6579d = AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        a();
    }
}
