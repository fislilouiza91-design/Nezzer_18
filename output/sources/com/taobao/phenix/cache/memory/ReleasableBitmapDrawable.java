package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReleasableBitmapDrawable extends PassableBitmapDrawable {
    private WeakReference<Drawable.Callback> mLastCallbackRef;
    private ReleasableReferenceListener mReferenceListener;
    private boolean mReleased;

    public ReleasableBitmapDrawable(Resources resources, Bitmap bitmap, Rect rect, String str, String str2, int i12, int i13) {
        super(resources, bitmap, rect, str, str2, i12, i13);
    }

    @Override // com.taobao.phenix.cache.memory.PassableBitmapDrawable
    public NinePatchDrawable convert2NinePatchDrawable() {
        NinePatchDrawable ninePatchDrawableConvert2NinePatchDrawable = super.convert2NinePatchDrawable();
        synchronized (this) {
            if (ninePatchDrawableConvert2NinePatchDrawable != null) {
                try {
                    ReleasableReferenceListener releasableReferenceListener = this.mReferenceListener;
                    if (releasableReferenceListener != null) {
                        releasableReferenceListener.onReferenceDowngrade2Passable(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return ninePatchDrawableConvert2NinePatchDrawable;
    }

    public synchronized void downgrade2Passable() {
        ReleasableReferenceListener releasableReferenceListener = this.mReferenceListener;
        if (releasableReferenceListener != null) {
            releasableReferenceListener.onReferenceDowngrade2Passable(this);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable.Callback callback;
        if (this.mReleased) {
            throw new RuntimeException("ReleasableBitmapDrawable has been released before drawing!");
        }
        super.draw(canvas);
        Drawable.Callback callback2 = getCallback();
        WeakReference<Drawable.Callback> weakReference = this.mLastCallbackRef;
        if (weakReference != null) {
            callback = weakReference.get();
            if (callback == callback2) {
                return;
            }
        } else {
            callback = null;
        }
        synchronized (this) {
            if (callback != null) {
                try {
                    ReleasableReferenceListener releasableReferenceListener = this.mReferenceListener;
                    if (releasableReferenceListener != null) {
                        releasableReferenceListener.onReferenceDowngrade2Passable(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.mLastCallbackRef = new WeakReference<>(callback2);
    }

    public void release() {
        setCallback(null);
        this.mReleased = true;
        synchronized (this) {
            try {
                ReleasableReferenceListener releasableReferenceListener = this.mReferenceListener;
                if (releasableReferenceListener != null) {
                    releasableReferenceListener.onReferenceReleased(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void setReleasableReferenceListener(ReleasableReferenceListener releasableReferenceListener) {
        this.mReferenceListener = releasableReferenceListener;
    }
}
