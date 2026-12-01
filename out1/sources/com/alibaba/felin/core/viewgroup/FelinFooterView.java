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
    public View f10310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f10311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10312c;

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
        this.f10310a = findViewById(2131363621);
        this.f10311b = (ImageView) findViewById(2131364160);
        setStatus(0);
    }

    public int getStatus() {
        return this.f10312c;
    }

    public void setRefreshClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f10311b;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setStatus(int i10) {
        this.f10312c = i10;
        if (i10 == 0) {
            setVisibility(8);
            return;
        }
        if (i10 == 1) {
            setVisibility(4);
            return;
        }
        if (i10 == 2) {
            this.f10310a.setVisibility(8);
            setVisibility(0);
            return;
        }
        if (i10 == 3) {
            if (this.f10310a.getVisibility() != 0) {
                this.f10310a.setVisibility(0);
            }
            if (this.f10311b.getVisibility() != 8) {
                this.f10311b.setVisibility(8);
            }
            if (getVisibility() != 0) {
                setVisibility(0);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        if (this.f10310a.getVisibility() != 8) {
            this.f10310a.setVisibility(8);
        }
        if (this.f10311b.getVisibility() != 0) {
            this.f10311b.setVisibility(0);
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
