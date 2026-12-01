package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RemoteImageViewExt extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public RemoteImageViewExt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void load(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316308161")) {
            iSurgeon.surgeon$dispatch("316308161", new Object[]{this, str, str2});
        } else {
            loadWithThunmbnail(str, str2);
        }
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806170048")) {
            iSurgeon.surgeon$dispatch("806170048", new Object[]{this, drawable});
        } else {
            super.setImageDrawable(drawable);
        }
    }
}
