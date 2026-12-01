package com.ahe.android.preview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    boolean isConsumed;
    Runnable runnable;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f6192x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f6193y;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "49500236")) {
                iSurgeon.surgeon$dispatch("49500236", new Object[]{this});
                return;
            }
            CustomFrameLayout customFrameLayout = CustomFrameLayout.this;
            customFrameLayout.isConsumed = true;
            try {
                new JSONObject(customFrameLayout.getContentDescription().toString()).toString(4);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    public CustomFrameLayout(@NonNull Context context) {
        super(context);
        this.isConsumed = false;
        this.runnable = new a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-217298524") ? ((Boolean) iSurgeon.surgeon$dispatch("-217298524", new Object[]{this, motionEvent})).booleanValue() : super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122352987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-122352987", new Object[]{this, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 0) {
            this.f6192x = motionEvent.getX();
            this.f6193y = motionEvent.getY();
            this.isConsumed = false;
            getHandler().postDelayed(this.runnable, 1500L);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            if (this.isConsumed) {
                return true;
            }
            getHandler().removeCallbacks(this.runnable);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 2 && Math.abs(motionEvent.getX() - this.f6192x) > 32.0f && Math.abs(motionEvent.getY() - this.f6193y) > 32.0f && !this.isConsumed) {
            getHandler().removeCallbacks(this.runnable);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() != 3) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.isConsumed) {
            return true;
        }
        getHandler().removeCallbacks(this.runnable);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1718635297") ? ((Boolean) iSurgeon.surgeon$dispatch("-1718635297", new Object[]{this, motionEvent})).booleanValue() : super.onTouchEvent(motionEvent);
    }
}
