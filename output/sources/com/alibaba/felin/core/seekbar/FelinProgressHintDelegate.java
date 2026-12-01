package com.alibaba.felin.core.seekbar;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class FelinProgressHintDelegate implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f12152p = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FelinHintSeekBar f12153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PopupWindow f12154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f12155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f12156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f12163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f12164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f12165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f12167o;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PopupStyle {
    }

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dj.a f12168a;

        public a(dj.a aVar) {
            this.f12168a = aVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            dj.a aVar = this.f12168a;
            PointF pointF = new PointF(motionEvent.getRawX() - aVar.f12153a.getX(), aVar.f12153a.getY());
            return aVar.f12153a.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointF.x, pointF.y, motionEvent.getMetaState()));
        }
    }

    public static class b {
    }

    public static class c implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public dj.a f12169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SeekBar.OnSeekBarChangeListener f12170b;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i12, boolean z12) {
            dj.a aVar = this.f12169a;
            if (aVar != null) {
                aVar.onProgressChanged(seekBar, i12, z12);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f12170b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i12, z12);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            dj.a aVar = this.f12169a;
            if (aVar != null) {
                aVar.onStartTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f12170b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            dj.a aVar = this.f12169a;
            if (aVar != null) {
                aVar.onStopTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f12170b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    public final void a() {
        this.f12165m.removeCallbacksAndMessages(null);
        if (this.f12154b.isShowing()) {
            this.f12154b.dismiss();
        }
    }

    public final void b() {
        Point point;
        Point point2;
        int i12 = this.f12161i;
        if (i12 != 0) {
            if (i12 != 1) {
                point2 = null;
            } else {
                dj.a aVar = (dj.a) this;
                point = new Point(aVar.c(aVar.f12153a.getMax() / 2), -(aVar.f12155c.getMeasuredHeight() + aVar.f12153a.getHeight() + aVar.f12158f));
            }
            this.f12154b.showAtLocation(this.f12153a, 0, 0, 0);
            this.f12154b.update(this.f12153a, point2.x, point2.y, -1, -1);
        }
        dj.a aVar2 = (dj.a) this;
        point = new Point(aVar2.c(aVar2.f12153a.getProgress()), -(aVar2.f12155c.getMeasuredHeight() + aVar2.f12153a.getHeight() + aVar2.f12158f));
        point2 = point;
        this.f12154b.showAtLocation(this.f12153a, 0, 0, 0);
        this.f12154b.update(this.f12153a, point2.x, point2.y, -1, -1);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i12, boolean z12) {
        String strValueOf = this.f12163k != null ? String.valueOf(i12) : null;
        TextView textView = this.f12156d;
        if (strValueOf == null) {
            strValueOf = String.valueOf(i12);
        }
        textView.setText(strValueOf);
        if (this.f12161i == 0) {
            dj.a aVar = (dj.a) this;
            Point point = new Point(aVar.c(aVar.f12153a.getProgress()), -(aVar.f12155c.getMeasuredHeight() + aVar.f12153a.getHeight() + aVar.f12158f));
            this.f12154b.update(this.f12153a, point.x, point.y, -1, -1);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.f12166n = true;
        b();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.f12166n = false;
        if (this.f12159g) {
            return;
        }
        a();
    }
}
