package com.alibaba.aliexpresshd.home.ui.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DesignBottomNavigationItemChoiceOverlayES extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements w40.a<DesignBottomNavigationItemChoiceOverlayES> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final View a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1089731348") ? (DesignBottomNavigationItemChoiceOverlayES) iSurgeon.surgeon$dispatch("-1089731348", new Object[]{this, context}) : new DesignBottomNavigationItemChoiceOverlayES(context);
        }
    }

    public DesignBottomNavigationItemChoiceOverlayES(Context context) {
        super(context);
        b(context);
    }

    public final int a(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1885581712") ? ((Integer) iSurgeon.surgeon$dispatch("1885581712", new Object[]{this, context, Float.valueOf(f10)})).intValue() : com.aliexpress.service.utils.a.a(context, f10);
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263961148")) {
            iSurgeon.surgeon$dispatch("-1263961148", new Object[]{this, context});
            return;
        }
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#F0F0F0"));
        addView(view, new FrameLayout.LayoutParams(-1, a(0.5f, context)));
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, a(54.0f, context));
        layoutParams.gravity = 17;
        addView(frameLayout, layoutParams);
        CardView cardView = new CardView(context);
        cardView.setRadius(a(50.0f, context));
        cardView.setCardElevation(0.0f);
        cardView.setId(2131362605);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a(85.0f, context), a(33.0f, context));
        layoutParams2.gravity = 17;
        frameLayout.addView(cardView, layoutParams2);
        RemoteImageView remoteImageView = new RemoteImageView(context);
        remoteImageView.setId(2131364019);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        remoteImageView.setScaleType(scaleType);
        Drawable drawable = AppCompatResources.getDrawable(context, 2131230840);
        if (drawable != null) {
            remoteImageView.setDefaultDrawable(drawable);
            remoteImageView.setErrorDrawable(drawable);
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(85.0f, context), a(33.0f, context));
        layoutParams3.gravity = 17;
        cardView.addView(remoteImageView, layoutParams3);
        RemoteImageView remoteImageView2 = new RemoteImageView(context);
        remoteImageView2.setId(2131362320);
        remoteImageView2.setScaleType(scaleType);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a(36.0f, context), a(13.5f, context));
        layoutParams4.gravity = 17;
        layoutParams4.bottomMargin = a(16.0f, context);
        frameLayout.addView(remoteImageView2, layoutParams4);
    }

    public DesignBottomNavigationItemChoiceOverlayES(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public DesignBottomNavigationItemChoiceOverlayES(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b(context);
    }
}
