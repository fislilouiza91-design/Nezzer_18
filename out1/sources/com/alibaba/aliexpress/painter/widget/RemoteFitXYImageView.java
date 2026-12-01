package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RemoteFitXYImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public RemoteFitXYImageView(Context context) {
        super(context);
    }

    public final void c(Drawable drawable) {
        ViewGroup.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700015247")) {
            iSurgeon.surgeon$dispatch("700015247", new Object[]{this, drawable});
            return;
        }
        if (isInEditMode()) {
            super.setImageDrawable(drawable);
            return;
        }
        if (drawable == null || (layoutParams = getLayoutParams()) == null) {
            return;
        }
        int i10 = layoutParams.height;
        int i11 = layoutParams.width;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i12 = layoutParams.width;
        if (i12 > 0) {
            layoutParams.height = Math.round(intrinsicHeight / ((intrinsicWidth * 1.0f) / i12));
        } else {
            int i13 = layoutParams.height;
            if (i13 > 0) {
                layoutParams.width = Math.round(intrinsicWidth / ((intrinsicHeight * 1.0f) / i13));
            }
        }
        if (layoutParams.height == i10 && layoutParams.width == i11) {
            return;
        }
        forceLayout();
        requestLayout();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383686611")) {
            iSurgeon.surgeon$dispatch("1383686611", new Object[]{this, drawable});
        } else {
            c(drawable);
            super.setImageDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638403445")) {
            iSurgeon.surgeon$dispatch("-638403445", new Object[]{this, layoutParams});
        } else {
            super.setLayoutParams(layoutParams);
            c(getDrawable());
        }
    }

    public RemoteFitXYImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
