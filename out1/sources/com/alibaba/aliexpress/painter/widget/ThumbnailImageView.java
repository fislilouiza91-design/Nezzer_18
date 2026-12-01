package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ThumbnailImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean C;
    public boolean D;

    public ThumbnailImageView(Context context) {
        super(context);
        this.C = false;
        this.D = false;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public RequestParams buildRequestParams(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1194493723") ? (RequestParams) iSurgeon.surgeon$dispatch("1194493723", new Object[]{this, str}) : super.buildRequestParams(str).o0(this.C).e0(this.D);
    }

    public boolean getMask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "586142086") ? ((Boolean) iSurgeon.surgeon$dispatch("586142086", new Object[]{this})).booleanValue() : this.D;
    }

    public boolean getRoundCorner() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "534961277") ? ((Boolean) iSurgeon.surgeon$dispatch("534961277", new Object[]{this})).booleanValue() : this.C;
    }

    public void setMask(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902001310")) {
            iSurgeon.surgeon$dispatch("902001310", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.D = z10;
        }
    }

    public void setRoundCorner(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324009711")) {
            iSurgeon.surgeon$dispatch("324009711", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.C = z10;
        }
    }

    public ThumbnailImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = false;
        this.D = false;
    }
}
