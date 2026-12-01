package com.alibaba.felin.motion.flyto;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f12516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AddAnimationView f12518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f12521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f12523h;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            long j12 = bVar.f12521f;
            long jUptimeMillis = SystemClock.uptimeMillis() - j12;
            int i12 = bVar.f12517b;
            float f12 = jUptimeMillis;
            float f13 = i12;
            bVar.f12518c.onTweenValueChanged(c.b(f12, bVar.f12519d, f13), c.b(f12, bVar.f12520e, f13), 1.0f - ((f12 / f13) * bVar.f12522g));
            long j13 = j12 + ((long) ((((int) (jUptimeMillis / 16)) + 1) * 16));
            long j14 = i12;
            if (jUptimeMillis < j14) {
                bVar.f12516a.postAtTime(this, j13);
            }
            if (jUptimeMillis >= j14) {
                bVar.f12518c.onTweenFinished();
            }
        }
    }
}
