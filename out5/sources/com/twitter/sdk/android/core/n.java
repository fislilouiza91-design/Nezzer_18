package com.twitter.sdk.android.core;

import android.annotation.SuppressLint;
import aq0.a0;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Service;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile n h;
    public final f a;
    public final f b;
    public final ts1.f<p> c;
    public final TwitterAuthConfig d;
    public final ConcurrentHashMap<h, j> e;
    public volatile j f;
    public volatile e g;

    public n() {
        throw null;
    }

    public n(TwitterAuthConfig twitterAuthConfig) {
        ConcurrentHashMap<h, j> concurrentHashMap = new ConcurrentHashMap<>();
        this.d = twitterAuthConfig;
        this.e = concurrentHashMap;
        this.f = null;
        i.a();
        i iVar = i.g;
        iVar.getClass();
        l lVar = new l(iVar.a, a0.b(new StringBuilder(".TwitterKit"), File.separator, "com.twitter.sdk.android:twitter-core"));
        f fVar = new f(new vs1.a(lVar), new p.a(), "active_twittersession", "twittersession");
        this.a = fVar;
        this.b = new f(new vs1.a(lVar), new d.a(), "active_guestsession", "guestsession");
        i.a();
        this.c = new ts1.f<>(fVar, i.g.b, new ts1.h());
    }

    public static n b() {
        if (h == null) {
            synchronized (n.class) {
                try {
                    if (h == null) {
                        i.a();
                        h = new n(i.g.c);
                        i.a();
                        i.g.b.execute(new m());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
    }

    public final e a() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = new e(new OAuth2Service(this, new ts1.g()), this.b);
                }
            }
        }
        return this.g;
    }
}
