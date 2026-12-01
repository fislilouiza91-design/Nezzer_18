package com.aidc.immortal;

import com.taobao.analysis.scene.SceneIdentifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f8389a;

    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f8390f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f8392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f8394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f8395e;

        public a() {
            if (s.f8389a) {
                this.f8391a = SceneIdentifier.getDeviceLevel();
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ProcessStat{process='channel', deviceLevel=");
            sb2.append(this.f8391a);
            sb2.append(", liveTime=");
            sb2.append(this.f8392b);
            sb2.append(", state=");
            sb2.append(this.f8393c);
            sb2.append(", sw=");
            sb2.append(this.f8394d);
            sb2.append(", syncSw=");
            return androidx.recyclerview.widget.c.c(sb2, this.f8395e, '}');
        }
    }

    static {
        try {
            String str = SceneIdentifier.TAG;
            f8389a = true;
        } catch (Exception unused) {
            f8389a = false;
        }
    }
}
