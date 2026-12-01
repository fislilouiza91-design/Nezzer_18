package com.ahe.android.hybridengine.widget.recycler;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHERecyclerLayout f5883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GestureDetector f5884b;

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.widget.recycler.a$a, reason: collision with other inner class name */
    public class C0058a extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0058a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "444963046")) {
                iSurgeon.surgeon$dispatch("444963046", new Object[]{this, motionEvent});
                return;
            }
            AHERecyclerLayout aHERecyclerLayout = a.this.f5883a;
            if (aHERecyclerLayout != null) {
                aHERecyclerLayout.postEvent(new p4.c(-6544685697300501093L));
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2139164805")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2139164805", new Object[]{this, motionEvent})).booleanValue();
            }
            AHERecyclerLayout aHERecyclerLayout = a.this.f5883a;
            if (aHERecyclerLayout != null) {
                aHERecyclerLayout.postEvent(new p4.c(18903999933159L));
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    public final void a(AHERecyclerLayout aHERecyclerLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263859154")) {
            iSurgeon.surgeon$dispatch("263859154", new Object[]{this, aHERecyclerLayout});
        } else {
            this.f5883a = aHERecyclerLayout;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844273407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("844273407", new Object[]{this, view, motionEvent})).booleanValue();
        }
        this.f5884b.onTouchEvent(motionEvent);
        return false;
    }
}
