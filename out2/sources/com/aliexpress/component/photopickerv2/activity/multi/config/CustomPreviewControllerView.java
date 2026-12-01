package com.aliexpress.component.photopickerv2.activity.multi.config;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.PreviewControllerView;
import java.util.ArrayList;
import jd0.a;
import ld0.b;
import sd0.c;
import td0.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CustomPreviewControllerView extends PreviewControllerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int k = 0;
    public Toolbar a;
    public TextView b;
    public TextView c;
    public RecyclerView d;
    public b e;
    public IPickerPresenter f;
    public BaseSelectConfig g;
    public ArrayList<ImageItem> h;
    public ImageItem i;
    public int j;

    public CustomPreviewControllerView(Context context) {
        super(context);
    }

    @SuppressLint({"DefaultLocale"})
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779639512")) {
            iSurgeon.surgeon$dispatch("-779639512", new Object[]{this});
            return;
        }
        int iIndexOf = this.h.indexOf(this.i);
        if (iIndexOf < 0) {
            this.c.setText(InitSecurityBridge.BLANK_STRING);
            this.c.setBackground(getResources().getDrawable(2131233652));
        } else {
            this.c.setText(String.format("%d", Integer.valueOf(iIndexOf + 1)));
            this.c.setBackground(f.a(Color.parseColor("#FF472E"), dp(30.0f), 0, -1));
            this.d.scrollToPosition(iIndexOf);
        }
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PreviewControllerView
    public View getCompleteView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1829908962") ? (View) iSurgeon.surgeon$dispatch("1829908962", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PBaseLayout
    public int getLayoutId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887098292")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1887098292", new Object[]{this})).intValue();
        }
        return 2131559640;
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PreviewControllerView
    public void initData(BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter, ud0.b bVar, ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134848743")) {
            iSurgeon.surgeon$dispatch("2134848743", new Object[]{this, baseSelectConfig, iPickerPresenter, bVar, arrayList});
            return;
        }
        this.g = baseSelectConfig;
        this.f = iPickerPresenter;
        this.h = arrayList;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1643822846")) {
            iSurgeon2.surgeon$dispatch("1643822846", new Object[]{this});
        } else {
            this.d.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            ArrayList<ImageItem> arrayList2 = this.h;
            IPickerPresenter iPickerPresenter2 = this.f;
            b bVar2 = new b();
            bVar2.a = new ArrayList<>();
            bVar2.c = iPickerPresenter2;
            bVar2.v(arrayList2);
            this.e = bVar2;
            this.d.setAdapter(bVar2);
            new ItemTouchHelper(new c(this.e)).attachToRecyclerView(this.d);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1922042158")) {
            iSurgeon3.surgeon$dispatch("-1922042158", new Object[]{this});
        } else {
            this.c.setOnClickListener(new a(this));
        }
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PBaseLayout
    public void initView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238701937")) {
            iSurgeon.surgeon$dispatch("1238701937", new Object[]{this, view});
            return;
        }
        Toolbar toolbarFindViewById = view.findViewById(2131366871);
        this.a = toolbarFindViewById;
        toolbarFindViewById.setTitle(2131891505);
        this.a.setNavigationIcon(2131232234);
        this.a.setNavigationOnClickListener(new k(this, 1));
        this.b = (TextView) view.findViewById(2131365413);
        this.c = (TextView) view.findViewById(2131364963);
        this.d = view.findViewById(2131364957);
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PreviewControllerView
    public void onPageSelected(int i, ImageItem imageItem, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628166683")) {
            iSurgeon.surgeon$dispatch("1628166683", new Object[]{this, Integer.valueOf(i), imageItem, Integer.valueOf(i2)});
            return;
        }
        this.j = i;
        this.i = imageItem;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "657223095")) {
            iSurgeon2.surgeon$dispatch("657223095", new Object[]{this});
        } else {
            this.e.u(this.i);
            if (this.h.contains(this.i)) {
                this.d.smoothScrollToPosition(this.h.indexOf(this.i));
            }
        }
        b();
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PreviewControllerView
    public void setStatusBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747934633")) {
            iSurgeon.surgeon$dispatch("-1747934633", new Object[]{this});
        } else {
            td0.k.b((Activity) getContext());
        }
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PreviewControllerView
    public void singleTap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615916743")) {
            iSurgeon.surgeon$dispatch("-615916743", new Object[]{this});
            return;
        }
        if (this.a.getVisibility() == 0) {
            this.a.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772128));
            this.c.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772128));
            this.d.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772124));
            this.a.setVisibility(8);
            this.d.setVisibility(8);
            this.d.setVisibility(8);
            this.c.setVisibility(8);
            return;
        }
        this.a.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772127));
        this.c.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772127));
        this.d.setAnimation(AnimationUtils.loadAnimation(getContext(), 2130772123));
        this.a.setVisibility(0);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.d.setVisibility(0);
    }
}
