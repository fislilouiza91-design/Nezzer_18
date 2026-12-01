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
    public static final b f10043p = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FelinHintSeekBar f10044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PopupWindow f10045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f10046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f10047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f10054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f10055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f10056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f10058o;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PopupStyle {
    }

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dj.a f10059a;

        public a(dj.a aVar) {
            this.f10059a = aVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            dj.a aVar = this.f10059a;
            PointF pointF = new PointF(motionEvent.getRawX() - aVar.f10044a.getX(), aVar.f10044a.getY());
            return aVar.f10044a.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointF.x, pointF.y, motionEvent.getMetaState()));
        }
    }

    public static class b {
    }

    public static class c implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public dj.a f10060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SeekBar.OnSeekBarChangeListener f10061b;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            dj.a aVar = this.f10060a;
            if (aVar != null) {
                aVar.onProgressChanged(seekBar, i10, z10);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f10061b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i10, z10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            dj.a aVar = this.f10060a;
            if (aVar != null) {
                aVar.onStartTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f10061b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            dj.a aVar = this.f10060a;
            if (aVar != null) {
                aVar.onStopTrackingTouch(seekBar);
            }
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f10061b;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    public final void a() {
        this.f10056m.removeCallbacksAndMessages(null);
        if (this.f10045b.isShowing()) {
            this.f10045b.dismiss();
        }
    }

    public final void b() {
        Point point;
        Point point2;
        int i10 = this.f10052i;
        if (i10 != 0) {
            if (i10 != 1) {
                point2 = null;
            } else {
                dj.a aVar = (dj.a) this;
                point = new Point(aVar.c(aVar.f10044a.getMax() / 2), -(aVar.f10046c.getMeasuredHeight() + aVar.f10044a.getHeight() + aVar.f10049f));
            }
            this.f10045b.showAtLocation(this.f10044a, 0, 0, 0);
            this.f10045b.update(this.f10044a, point2.x, point2.y, -1, -1);
        }
        dj.a aVar2 = (dj.a) this;
        point = new Point(aVar2.c(aVar2.f10044a.getProgress()), -(aVar2.f10046c.getMeasuredHeight() + aVar2.f10044a.getHeight() + aVar2.f10049f));
        point2 = point;
        this.f10045b.showAtLocation(this.f10044a, 0, 0, 0);
        this.f10045b.update(this.f10044a, point2.x, point2.y, -1, -1);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
        String strValueOf = this.f10054k != null ? String.valueOf(i10) : null;
        TextView textView = this.f10047d;
        if (strValueOf == null) {
            strValueOf = String.valueOf(i10);
        }
        textView.setText(strValueOf);
        if (this.f10052i == 0) {
            dj.a aVar = (dj.a) this;
            Point point = new Point(aVar.c(aVar.f10044a.getProgress()), -(aVar.f10046c.getMeasuredHeight() + aVar.f10044a.getHeight() + aVar.f10049f));
            this.f10045b.update(this.f10044a, point.x, point.y, -1, -1);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.f10057n = true;
        b();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.f10057n = false;
        if (this.f10050g) {
            return;
        }
        a();
    }
}
