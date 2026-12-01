package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ScaleWidthRemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Drawable oldDrawable;

    public ScaleWidthRemoteImageView(Context context) {
        super(context);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866085565")) {
            iSurgeon.surgeon$dispatch("866085565", new Object[]{this, drawable});
            return;
        }
        if (this.oldDrawable != drawable && drawable != null) {
            if (getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int intrinsicWidth = (drawable.getIntrinsicWidth() * layoutParams.height) / drawable.getIntrinsicHeight();
                if (intrinsicWidth != layoutParams.width) {
                    layoutParams.width = intrinsicWidth;
                }
                setLayoutParams(layoutParams);
            }
            this.oldDrawable = drawable;
        }
        super.setImageDrawable(drawable);
    }

    public ScaleWidthRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
