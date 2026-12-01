package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36008245")) {
            iSurgeon.surgeon$dispatch("36008245", new Object[]{this, drawable});
            return;
        }
        if (drawable instanceof BitmapDrawable) {
            try {
                c cVar = new c(getResources(), ((BitmapDrawable) drawable).getBitmap());
                cVar.setCircular(true);
                drawable = cVar;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        super.setImageDrawable(drawable);
    }
}
