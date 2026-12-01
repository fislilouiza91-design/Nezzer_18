package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinFooterView extends FrameLayout {
    public static final int BADNETWORK = 4;
    public static final int HIDE = 0;
    public static final int INVISIBLE = 1;
    public static final int LOADING = 3;
    public static final int MORE = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f12419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f12420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12421c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressStatus {
    }

    public FelinFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        if (isInEditMode()) {
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131559218, (ViewGroup) this, true);
        this.f12419a = findViewById(2131363621);
        this.f12420b = (ImageView) findViewById(2131364160);
        setStatus(0);
    }

    public int getStatus() {
        return this.f12421c;
    }

    public void setRefreshClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f12420b;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setStatus(int i12) {
        this.f12421c = i12;
        if (i12 == 0) {
            setVisibility(8);
            return;
        }
        if (i12 == 1) {
            setVisibility(4);
            return;
        }
        if (i12 == 2) {
            this.f12419a.setVisibility(8);
            setVisibility(0);
            return;
        }
        if (i12 == 3) {
            if (this.f12419a.getVisibility() != 0) {
                this.f12419a.setVisibility(0);
            }
            if (this.f12420b.getVisibility() != 8) {
                this.f12420b.setVisibility(8);
            }
            if (getVisibility() != 0) {
                setVisibility(0);
                return;
            }
            return;
        }
        if (i12 != 4) {
            return;
        }
        if (this.f12419a.getVisibility() != 8) {
            this.f12419a.setVisibility(8);
        }
        if (this.f12420b.getVisibility() != 0) {
            this.f12420b.setVisibility(0);
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    public FelinFooterView(Context context) {
        super(context);
        a();
    }
}
