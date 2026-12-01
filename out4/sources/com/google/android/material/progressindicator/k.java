package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.progressindicator.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k<S extends b> extends h {
    public i<S> m;
    public j<ObjectAnimator> n;

    public k(@NonNull Context context, @NonNull b bVar, @NonNull i<S> iVar, @NonNull j<ObjectAnimator> jVar) {
        super(context, bVar);
        setDrawingDelegate(iVar);
        setAnimatorDelegate(jVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        i<S> iVar = this.m;
        float growFraction = getGrowFraction();
        iVar.a.a();
        iVar.a(growFraction, canvas);
        i<S> iVar2 = this.m;
        Paint paint = this.j;
        iVar2.c(canvas, paint);
        int i = 0;
        while (true) {
            j<ObjectAnimator> jVar = this.n;
            int[] iArr = jVar.c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            i<S> iVar3 = this.m;
            float[] fArr = jVar.b;
            int i2 = i * 2;
            iVar3.b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // com.google.android.material.progressindicator.h
    public final boolean f(boolean z, boolean z2, boolean z3) {
        boolean zF = super.f(z, z2, z3);
        if (!isRunning()) {
            this.n.a();
        }
        a aVar = this.c;
        ContentResolver contentResolver = this.a.getContentResolver();
        aVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && f > BitmapDescriptorFactory.HUE_RED))) {
            this.n.e();
        }
        return zF;
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @NonNull
    public j<ObjectAnimator> getAnimatorDelegate() {
        return this.n;
    }

    @NonNull
    public i<S> getDrawingDelegate() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.m.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.m.e();
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    public void setAnimatorDelegate(@NonNull j<ObjectAnimator> jVar) {
        this.n = jVar;
        jVar.a = this;
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(@NonNull i<S> iVar) {
        this.m = iVar;
        iVar.b = this;
    }
}
