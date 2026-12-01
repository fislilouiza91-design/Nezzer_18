package com.aliexpress.component.photopickerv2.activity.multi.config;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.PickerItemView;
import td0.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CustomPickerItem extends PickerItemView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RemoteImageView c;
    public TextView d;
    public View e;
    public View f;
    public TextView g;
    public BaseSelectConfig h;

    public CustomPickerItem(Context context) {
        super(context);
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PickerItemView
    public void disableItem(ImageItem imageItem, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405850516")) {
            iSurgeon.surgeon$dispatch("-405850516", new Object[]{this, imageItem, Integer.valueOf(i)});
            return;
        }
        this.e.setVisibility(0);
        this.e.setBackgroundColor(Color.parseColor("#80FFFFFF"));
        this.g.setVisibility(8);
        this.f.setVisibility(8);
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PickerItemView
    @SuppressLint({"DefaultLocale"})
    public void enableItem(ImageItem imageItem, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000876741")) {
            iSurgeon.surgeon$dispatch("-2000876741", new Object[]{this, imageItem, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (imageItem.isVideo()) {
            this.d.setVisibility(0);
            this.d.setText(imageItem.getDurationFormat());
        } else {
            this.d.setVisibility(8);
        }
        if (!(imageItem.isVideo() && this.h.isVideoSinglePickAndAutoComplete()) && (!this.h.isSinglePickAutoComplete() || this.h.getMaxCount() > 1)) {
            this.g.setVisibility(0);
            this.f.setVisibility(0);
            if (i >= 0) {
                this.g.setText(String.format("%d", Integer.valueOf(i + 1)));
                this.g.setBackground(f.a(Color.parseColor("#FF472E"), dp(12.0f), 0, -1));
            } else {
                this.g.setBackground(getResources().getDrawable(2131233652));
                this.g.setText(InitSecurityBridge.BLANK_STRING);
            }
        } else {
            this.g.setVisibility(8);
            this.f.setVisibility(8);
        }
        if (!imageItem.isPress()) {
            this.e.setVisibility(8);
        } else {
            this.e.setVisibility(0);
            this.e.setBackground(f.a(Color.argb(100, Color.red(-65536), Color.green(-65536), Color.blue(-65536)), CommonSearchBar.STYLE_ALPHA_TRANSPARENT, dp(2.0f), -65536));
        }
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PickerItemView
    public View getCameraView(BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518852179")) {
            return (View) iSurgeon.surgeon$dispatch("-518852179", new Object[]{this, baseSelectConfig, iPickerPresenter});
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560472, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(2131367141)).setText(baseSelectConfig.isOnlyShowVideo() ? getContext().getString(2131890187) : getContext().getString(2131890186));
        return viewInflate;
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PickerItemView
    public View getCheckBoxView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1899992070") ? (View) iSurgeon.surgeon$dispatch("1899992070", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PBaseLayout
    public int getLayoutId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068233702")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2068233702", new Object[]{this})).intValue();
        }
        return 2131559639;
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PickerItemView
    public void initItem(ImageItem imageItem, IPickerPresenter iPickerPresenter, BaseSelectConfig baseSelectConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588249680")) {
            iSurgeon.surgeon$dispatch("588249680", new Object[]{this, imageItem, iPickerPresenter, baseSelectConfig});
            return;
        }
        this.h = baseSelectConfig;
        RemoteImageView remoteImageView = this.c;
        iPickerPresenter.displayImage(remoteImageView, imageItem, remoteImageView.getWidth(), true);
    }

    @Override // com.aliexpress.component.photopickerv2.views.base.PBaseLayout
    public void initView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102668481")) {
            iSurgeon.surgeon$dispatch("-2102668481", new Object[]{this, view});
            return;
        }
        this.c = view.findViewById(2131364269);
        this.d = (TextView) view.findViewById(2131364962);
        this.e = view.findViewById(2131368234);
        this.f = view.findViewById(2131368248);
        this.g = (TextView) view.findViewById(2131364963);
    }
}
