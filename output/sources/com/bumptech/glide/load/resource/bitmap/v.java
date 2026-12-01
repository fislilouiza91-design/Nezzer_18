package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f41772a = new a();

    public class a extends com.bumptech.glide.load.engine.bitmap_recycle.e {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.e, com.bumptech.glide.load.engine.bitmap_recycle.d
        public final void c(Bitmap bitmap) {
        }
    }

    @Nullable
    public static h a(com.bumptech.glide.load.engine.bitmap_recycle.d dVar, Drawable drawable, int i12, int i13) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z12 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i12 != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i13 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i12 = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i13 = current.getIntrinsicHeight();
                    }
                    Lock lock = h0.f41753b;
                    lock.lock();
                    Bitmap bitmap2 = dVar.get(i12, i13, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmap2);
                        current.setBounds(0, 0, i12, i13);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmap2;
                    } catch (Throwable th2) {
                        lock.unlock();
                        throw th2;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
                z12 = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                current.toString();
            }
            bitmap = null;
            z12 = true;
        }
        if (!z12) {
            dVar = f41772a;
        }
        return h.a(bitmap, dVar);
    }
}
