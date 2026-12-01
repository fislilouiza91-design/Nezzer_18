package com.alibaba.aliexpresshd.home.ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class KRDesignBottomNavigationItemChoiceOverlay extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public KRDesignBottomNavigationItemChoiceOverlay(Context context) {
        super(context);
        b(context);
    }

    public final int a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "729155749") ? ((Integer) iSurgeon.surgeon$dispatch("729155749", new Object[]{this, context, Float.valueOf(49.0f)})).intValue() : a.a(context, 49.0f);
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366525135")) {
            iSurgeon.surgeon$dispatch("1366525135", new Object[]{this, context});
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        CardView cardView = new CardView(context);
        cardView.setId(2131362605);
        cardView.setRadius(a(context));
        cardView.setCardElevation(0.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a(context), a(context));
        layoutParams2.gravity = 17;
        addView(cardView, layoutParams2);
        RemoteImageView remoteImageView = new RemoteImageView(context);
        remoteImageView.setId(2131364019);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        remoteImageView.setScaleType(scaleType);
        Drawable drawable = AppCompatResources.getDrawable(context, 2131232226);
        if (drawable != null) {
            remoteImageView.setDefaultDrawable(drawable);
            remoteImageView.setErrorDrawable(drawable);
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(context), a(context));
        layoutParams3.gravity = 17;
        cardView.addView(remoteImageView, layoutParams3);
        RemoteImageView remoteImageView2 = new RemoteImageView(context);
        remoteImageView2.setId(2131364015);
        remoteImageView2.setScaleType(scaleType);
        remoteImageView2.setDefaultDrawable(drawable);
        remoteImageView2.setErrorDrawable(drawable);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a(context), a(context));
        layoutParams4.gravity = 17;
        cardView.addView(remoteImageView2, layoutParams4);
    }

    public KRDesignBottomNavigationItemChoiceOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public KRDesignBottomNavigationItemChoiceOverlay(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b(context);
    }
}
