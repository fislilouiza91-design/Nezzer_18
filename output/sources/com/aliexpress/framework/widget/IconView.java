package com.aliexpress.framework.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IconView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Drawable oldDrawable;

    public IconView(Context context) {
        super(context);
        setLoadOriginal(false);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807761688")) {
            iSurgeon.surgeon$dispatch("-807761688", new Object[]{this, drawable});
            return;
        }
        if (this.oldDrawable != drawable && drawable != null) {
            if (drawable instanceof NinePatchDrawable) {
                return;
            }
            if (getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int i12 = layoutParams.height;
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicHeight == 0) {
                    return;
                }
                int i13 = (intrinsicWidth * i12) / intrinsicHeight;
                if (i13 != layoutParams.width) {
                    layoutParams.width = i13;
                    setLayoutParams(layoutParams);
                }
            }
            this.oldDrawable = drawable;
        }
        super.setImageDrawable(drawable);
    }

    public IconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLoadOriginal(false);
    }
}
