package com.aliexpress.module.myorder.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class QAView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f32785a;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1404080056")) {
                iSurgeon.surgeon$dispatch("-1404080056", new Object[]{this, view});
            } else {
                androidx.recyclerview.widget.a.c(view, "https://a.aliexpress.com/_v4vxAD");
            }
        }
    }

    public QAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380627841")) {
            iSurgeon.surgeon$dispatch("-1380627841", new Object[]{this});
        } else {
            if (isInEditMode()) {
                return;
            }
            LayoutInflater.from(getContext()).inflate(2131559867, (ViewGroup) this, true);
            View viewFindViewById = findViewById(2131363617);
            this.f32785a = viewFindViewById;
            viewFindViewById.setOnClickListener(new a());
        }
    }

    public void showQAView(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828664290")) {
            iSurgeon.surgeon$dispatch("828664290", new Object[]{this, Boolean.valueOf(z12)});
        } else if (z12) {
            this.f32785a.setVisibility(0);
        } else {
            this.f32785a.setVisibility(8);
        }
    }

    public QAView(Context context) {
        super(context);
        a();
    }
}
