package com.aidc.immortal;

import com.taobao.analysis.scene.SceneIdentifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f6285a;

    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f6286f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f6288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f6289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f6290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6291e;

        public a() {
            if (s.f6285a) {
                this.f6287a = SceneIdentifier.getDeviceLevel();
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ProcessStat{process='channel', deviceLevel=");
            sb2.append(this.f6287a);
            sb2.append(", liveTime=");
            sb2.append(this.f6288b);
            sb2.append(", state=");
            sb2.append(this.f6289c);
            sb2.append(", sw=");
            sb2.append(this.f6290d);
            sb2.append(", syncSw=");
            return androidx.recyclerview.widget.c.c(sb2, this.f6291e, '}');
        }
    }

    static {
        try {
            String str = SceneIdentifier.TAG;
            f6285a = true;
        } catch (Exception unused) {
            f6285a = false;
        }
    }
}
