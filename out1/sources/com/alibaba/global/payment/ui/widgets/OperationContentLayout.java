package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OperationContentLayout extends FrameLayout implements androidx.p002lifecycle.w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f12101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OperationButtonGroupData.ButtonItemData f12102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f12103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f12104d;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ OperationButtonGroupData.ButtonItemData f12105a;

        public a(OperationButtonGroupData.ButtonItemData buttonItemData) {
            this.f12105a = buttonItemData;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-695920215")) {
                iSurgeon.surgeon$dispatch("-695920215", new Object[]{this});
                return;
            }
            OperationContentLayout operationContentLayout = OperationContentLayout.this;
            Context context = operationContentLayout.getContext();
            OperationButtonGroupData.ButtonItemData buttonItemData = this.f12105a;
            String str = buttonItemData.redirectUrl;
            if (yj.a.f17351e == null || context == null || TextUtils.isEmpty(str)) {
                return;
            }
            yj.a.f17351e.a(operationContentLayout.getContext(), buttonItemData.redirectUrl, (Integer) null, (Bundle) null, (Integer) null);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "434078150")) {
                iSurgeon.surgeon$dispatch("434078150", new Object[]{this, view});
                return;
            }
            OperationContentLayout operationContentLayout = OperationContentLayout.this;
            if (operationContentLayout.f12101a != null) {
                operationContentLayout.removeDelayTask();
                operationContentLayout.f12101a.a(operationContentLayout.f12102b);
            }
        }
    }

    public interface c {
        void a(OperationButtonGroupData.ButtonItemData buttonItemData);
    }

    public OperationContentLayout(@NonNull Context context) {
        this(context, null);
    }

    public void bindButtonItemWithColor(OperationButtonGroupData.ButtonItemData buttonItemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105740964")) {
            iSurgeon.surgeon$dispatch("-2105740964", new Object[]{this, buttonItemData});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560417, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(2131362491);
        try {
            textView.getBackground().setTint(Color.parseColor(buttonItemData.bgColor));
            textView.setTextColor(Color.parseColor(buttonItemData.textColor));
        } catch (Exception unused) {
        }
        textView.setText(buttonItemData.text);
        textView.setOnClickListener(this.f12104d);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onContainerLifecyclePause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916329433")) {
            iSurgeon.surgeon$dispatch("1916329433", new Object[]{this});
        } else {
            removeDelayTask();
        }
    }

    public void removeDelayTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126262845")) {
            iSurgeon.surgeon$dispatch("-126262845", new Object[]{this});
            return;
        }
        a aVar = this.f12103c;
        if (aVar != null) {
            removeCallbacks(aVar);
            this.f12103c = null;
        }
    }

    public void setData(OperationButtonGroupData.ButtonItemData buttonItemData, androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951098878")) {
            iSurgeon.surgeon$dispatch("-951098878", new Object[]{this, buttonItemData, xVar});
            return;
        }
        if (this.f12102b == buttonItemData) {
            return;
        }
        this.f12102b = buttonItemData;
        removeAllViews();
        OperationButtonGroupData.ButtonItemData buttonItemData2 = this.f12102b;
        if (buttonItemData2 == null || TextUtils.isEmpty(buttonItemData2.redirectUrl) || TextUtils.isEmpty(this.f12102b.text)) {
            return;
        }
        if (TextUtils.isEmpty(this.f12102b.bgColor)) {
            OperationButtonGroupData.BtnStyle btnStyle = this.f12102b.parseBtnStyle();
            OperationButtonGroupData.BtnStyle btnStyle2 = OperationButtonGroupData.BtnStyle.PRIMARY;
            b bVar = this.f12104d;
            if (btnStyle == btnStyle2) {
                LayoutInflater.from(getContext()).inflate(2131560409, (ViewGroup) this, true);
                TextView textView = (TextView) findViewById(2131362491);
                textView.setText(this.f12102b.text);
                textView.setOnClickListener(bVar);
            } else {
                LayoutInflater.from(getContext()).inflate(2131560410, (ViewGroup) this, true);
                TextView textView2 = (TextView) findViewById(2131362491);
                textView2.setText(this.f12102b.text);
                textView2.setOnClickListener(bVar);
            }
        } else {
            bindButtonItemWithColor(this.f12102b);
        }
        try {
            if (buttonItemData.autoPop) {
                xVar.getLifecycle().a(this);
                String str = buttonItemData.delayTime;
                int i10 = str != null ? Integer.parseInt(str) : 0;
                a aVar = new a(buttonItemData);
                this.f12103c = aVar;
                postDelayed(aVar, i10);
            }
        } catch (Exception unused) {
        }
    }

    public void setOnItemClickListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527666047")) {
            iSurgeon.surgeon$dispatch("-527666047", new Object[]{this, cVar});
        } else {
            this.f12101a = cVar;
        }
    }

    public OperationContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OperationContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12103c = null;
        this.f12104d = new b();
    }
}
