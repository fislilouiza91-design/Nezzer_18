package com.aliexpress.module.dispute.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.module.dispute.api.pojo.Proof;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class VideoImageLinearLayout extends LinearLayout {
    public final String TAG;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f30286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f30290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g.a f30291f;

    public VideoImageLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init();
    }

    public void init() {
        this.f30287b = getResources().getDimensionPixelSize(2131165982);
        this.f30288c = getResources().getDimensionPixelSize(2131165980);
        this.f30289d = getResources().getDimensionPixelSize(2131165981);
    }

    public void initChildView(int i12) {
        removeAllViews();
        int i13 = this.f30287b;
        int i14 = this.f30289d;
        int size = i12 / (i13 + i14);
        if (i12 % (i14 + i13) >= i13) {
            size++;
        }
        if (this.f30290e > 0) {
            size--;
        }
        if (this.f30286a.size() <= size) {
            size = this.f30286a.size();
        }
        for (int i15 = 0; i15 < size; i15++) {
            String strReplace = this.f30286a.get(i15);
            View view = (RelativeLayout) LayoutInflater.from(getContext()).inflate(2131559816, (ViewGroup) this, false);
            RemoteImageView remoteImageView = (RemoteImageView) view.findViewById(2131365845);
            ImageView imageView = (ImageView) view.findViewById(2131364449);
            if (strReplace.endsWith(Proof.VIDEO_FLAG)) {
                imageView.setVisibility(0);
                strReplace = strReplace.replace(Proof.VIDEO_FLAG, "");
            } else {
                imageView.setVisibility(8);
            }
            remoteImageView.setArea(this.f30291f);
            remoteImageView.load(strReplace);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f30287b, this.f30288c);
            layoutParams.rightMargin = this.f30289d;
            addView(view, i15, layoutParams);
        }
        if (this.f30290e > 0) {
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(2131559818, (ViewGroup) this, false);
            long j12 = this.f30290e;
            if (j12 > 1000) {
                j12 = 999;
            }
            textView.setText("+" + j12);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f30287b, this.f30288c);
            layoutParams2.rightMargin = this.f30289d;
            addView(textView, size, layoutParams2);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
    }

    public void setImageLayoutParams(int i12, int i13) {
        this.f30287b = i12;
        this.f30288c = i13;
    }

    public void setImageUseArea(g.a aVar) {
        this.f30291f = aVar;
    }

    public void setmImageUrlList(ArrayList<String> arrayList) {
        this.f30286a = arrayList;
    }

    public void setmMaxCount(long j12) {
        this.f30290e = j12;
    }

    public void setmRightMargin(int i12) {
        this.f30289d = i12;
    }

    public VideoImageLinearLayout(Context context) {
        this(context, null);
        init();
    }

    public VideoImageLinearLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.TAG = "VideoImageLinearLayout";
        this.f30286a = new ArrayList<>();
        this.f30291f = g.a.f10091d;
        init();
    }
}
