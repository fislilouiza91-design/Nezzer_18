package com.aliexpress.android.home.base.ui.atmosphere;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import oi.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s40.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/home/base/ui/atmosphere/HomeLoopArcAtmosphereDowngradeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HomeLoopArcAtmosphereDowngradeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeLoopArcAtmosphereDowngradeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848399650")) {
            iSurgeon.surgeon$dispatch("-848399650", new Object[]{this});
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeLoopArcAtmosphereDowngradeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeLoopArcAtmosphereDowngradeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        RemoteImageView remoteImageView;
        super(context, attributeSet, i);
        i.f(context, "context");
        int i2 = context.getResources().getDisplayMetrics().widthPixels;
        int iB = d.b((Activity) context) + ((i2 * 360) / 750);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278681691")) {
            remoteImageView = (RemoteImageView) iSurgeon.surgeon$dispatch("278681691", new Object[]{this});
        } else {
            RemoteImageView remoteImageView2 = new RemoteImageView(getContext());
            int color = Color.parseColor("#C9D0D3");
            a aVar = new a();
            Paint paint = new Paint(1);
            aVar.a = paint;
            paint.setColor(color);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            Path path = new Path();
            aVar.b = path;
            int i3 = i2 * 2;
            path.addCircle(i2 * 0.5f, iB - i3, i3, Path.Direction.CCW);
            aVar.c = i2;
            aVar.d = iB;
            remoteImageView2.setImageDrawable(aVar);
            remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            remoteImageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            remoteImageView = remoteImageView2;
        }
        addView((View) remoteImageView, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ HomeLoopArcAtmosphereDowngradeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
