package com.alibaba.felin.motion.flyto;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f10407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AddAnimationView f10409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f10414h;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            long j10 = bVar.f10412f;
            long jUptimeMillis = SystemClock.uptimeMillis() - j10;
            int i10 = bVar.f10408b;
            float f10 = jUptimeMillis;
            float f11 = i10;
            bVar.f10409c.onTweenValueChanged(c.b(f10, bVar.f10410d, f11), c.b(f10, bVar.f10411e, f11), 1.0f - ((f10 / f11) * bVar.f10413g));
            long j11 = j10 + ((long) ((((int) (jUptimeMillis / 16)) + 1) * 16));
            long j12 = i10;
            if (jUptimeMillis < j12) {
                bVar.f10407a.postAtTime(this, j11);
            }
            if (jUptimeMillis >= j12) {
                bVar.f10409c.onTweenFinished();
            }
        }
    }
}
