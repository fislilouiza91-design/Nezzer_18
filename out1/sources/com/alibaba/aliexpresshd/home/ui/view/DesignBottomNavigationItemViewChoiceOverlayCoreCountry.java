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
public class DesignBottomNavigationItemViewChoiceOverlayCoreCountry extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements w40.a<DesignBottomNavigationItemViewChoiceOverlayCoreCountry> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final View a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "272780874") ? (DesignBottomNavigationItemViewChoiceOverlayCoreCountry) iSurgeon.surgeon$dispatch("272780874", new Object[]{this, context}) : new DesignBottomNavigationItemViewChoiceOverlayCoreCountry(context);
        }
    }

    public DesignBottomNavigationItemViewChoiceOverlayCoreCountry(Context context) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476085158")) {
            iSurgeon.surgeon$dispatch("1476085158", new Object[]{this, context});
            return;
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, a(54, context)));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-345761736")) {
            iSurgeon2.surgeon$dispatch("-345761736", new Object[]{this, context});
        } else {
            RemoteImageView remoteImageView = new RemoteImageView(context);
            remoteImageView.setId(2131364019);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a(83, context), a(48, context));
            layoutParams.gravity = 17;
            remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawable = AppCompatResources.getDrawable(context, 2131232174);
            if (drawable != null) {
                remoteImageView.setDefaultDrawable(drawable);
                remoteImageView.setErrorDrawable(drawable);
            }
            addView(remoteImageView, layoutParams);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1897741373")) {
            iSurgeon3.surgeon$dispatch("-1897741373", new Object[]{this, context});
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a(30, context));
        layoutParams2.gravity = 8388661;
        frameLayout.setLayoutParams(layoutParams2);
        RemoteImageView remoteImageView2 = new RemoteImageView(context);
        remoteImageView2.setId(2131362320);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(36, context), a(16, context));
        layoutParams3.gravity = 8388661;
        layoutParams3.setMargins(0, a(2, context), 0, 0);
        remoteImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        frameLayout.addView(remoteImageView2, layoutParams3);
        addView(frameLayout);
    }

    public final int a(int i10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-198963671") ? ((Integer) iSurgeon.surgeon$dispatch("-198963671", new Object[]{this, context, Integer.valueOf(i10)})).intValue() : com.aliexpress.service.utils.a.a(context, i10);
    }
}
