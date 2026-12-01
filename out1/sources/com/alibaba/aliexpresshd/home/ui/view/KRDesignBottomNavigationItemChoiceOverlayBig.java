package com.alibaba.aliexpresshd.home.ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class KRDesignBottomNavigationItemChoiceOverlayBig extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements w40.a<KRDesignBottomNavigationItemChoiceOverlayBig> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final View a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-301078102") ? (KRDesignBottomNavigationItemChoiceOverlayBig) iSurgeon.surgeon$dispatch("-301078102", new Object[]{this, context}) : new KRDesignBottomNavigationItemChoiceOverlayBig(context);
        }
    }

    public KRDesignBottomNavigationItemChoiceOverlayBig(Context context) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580241886")) {
            iSurgeon.surgeon$dispatch("580241886", new Object[]{this, context});
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2131362605);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a(79, context), a(65, context));
        layoutParams2.gravity = 81;
        frameLayout.setLayoutParams(layoutParams2);
        RemoteImageView remoteImageView = new RemoteImageView(context);
        remoteImageView.setId(2131364019);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(79, context), a(65, context));
        layoutParams3.gravity = 17;
        remoteImageView.setLayoutParams(layoutParams3);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        remoteImageView.setScaleType(scaleType);
        Drawable drawable = AppCompatResources.getDrawable(context, 2131232225);
        if (drawable != null) {
            remoteImageView.setDefaultDrawable(drawable);
            remoteImageView.setErrorDrawable(drawable);
        }
        RemoteImageView remoteImageView2 = new RemoteImageView(context);
        remoteImageView2.setId(2131364015);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a(79, context), a(65, context));
        layoutParams4.gravity = 17;
        remoteImageView2.setLayoutParams(layoutParams4);
        remoteImageView2.setScaleType(scaleType);
        if (drawable != null) {
            remoteImageView2.setDefaultDrawable(drawable);
            remoteImageView2.setErrorDrawable(drawable);
        }
        frameLayout.addView(remoteImageView);
        frameLayout.addView(remoteImageView2);
        addView(frameLayout);
    }

    public final int a(int i10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-691428130") ? ((Integer) iSurgeon.surgeon$dispatch("-691428130", new Object[]{this, context, Integer.valueOf(i10)})).intValue() : com.aliexpress.service.utils.a.a(context, i10);
    }
}
