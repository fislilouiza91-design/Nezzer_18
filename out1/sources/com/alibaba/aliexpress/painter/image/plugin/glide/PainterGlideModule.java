package com.alibaba.aliexpress.painter.image.plugin.glide;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.painter.image.plugin.glide.cache.DualSizeMemoryCache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.bumptech.glide.request.g;
import gf1.j;
import java.io.File;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import pf1.a;
import rf1.k;
import sh0.h;
import uf1.l;
import ze.e;
import ze.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@GlideModule
public class PainterGlideModule extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(Context context, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406849567")) {
            iSurgeon.surgeon$dispatch("-1406849567", new Object[]{this, context, cVar});
            return;
        }
        cVar.m = new d(new g());
        if (h.d) {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            int iF = hf1.a.f();
            if (ph0.c.j < 3) {
                iF = Math.max(iAvailableProcessors, iF);
            }
            int i10 = iF;
            hf1.a.a aVar = new hf1.a.a();
            hf1.a.f();
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Name must be non-null and non-empty, but given: ", "source"));
            }
            cVar.g = new hf1.a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new PriorityBlockingQueue(), (ThreadFactory) new hf1.a.b(aVar, "source", false)));
            hf1.a.a aVar2 = new hf1.a.a();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Name must be non-null and non-empty, but given: ", "disk-cache"));
            }
            cVar.h = new hf1.a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new PriorityBlockingQueue(), (ThreadFactory) new hf1.a.b(aVar2, "disk-cache", true)));
            cVar.p = true;
        }
        if (ph0.c.e) {
            e("-------> diskCacheFactory: PerfCacheDiskCacheFactory");
            cVar.i = new ze.d(context);
            ph0.a.b().d();
        } else {
            e("-------> diskCacheFactory: PerfCacheDiskCacheFactoryBackUp");
            ze.g gVar = new ze.g(new e(context));
            new Thread(new f(gVar)).start();
            cVar.i = gVar;
        }
        j.a aVar3 = new j.a(context);
        int i11 = sh0.g.c;
        if (i11 > 0) {
            float f10 = i11;
            l.a("Memory cache screens must be greater than or equal to 0", f10 >= 0.0f);
            aVar3.d = f10;
        }
        j jVar = new j(aVar3);
        cVar.j = jVar;
        cVar.f = new DualSizeMemoryCache(jVar.b);
        if (k.d) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        k.e = 2131363687;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "709437038")) {
            iSurgeon2.surgeon$dispatch("709437038", new Object[]{this, context});
            return;
        }
        if (ph0.c.i) {
            String path = context.getCacheDir().getPath();
            String strB = android.taobao.windvane.jsbridge.api.d.b(path, "/image_manager_disk_cache");
            String strB2 = android.taobao.windvane.jsbridge.api.d.b(path, "/image_manager_disk_cache_sub");
            e("main disk cache size（mb）: " + d(strB) + " | enableSubCache: " + ph0.c.e);
            e("sub disk cache size（mb）: " + d(strB2) + " | enableSubCache: " + ph0.c.e);
        }
    }

    public final float d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27586257")) {
            return ((Float) iSurgeon.surgeon$dispatch("-27586257", new Object[]{this, str})).floatValue();
        }
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                return (com.alibaba.aliexpress.painter.util.e.e(file) / 1024.0f) / 1024.0f;
            }
            return 0.0f;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return 0.0f;
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859638080")) {
            iSurgeon.surgeon$dispatch("859638080", new Object[]{this, str});
        } else if (ph0.c.i) {
            System.out.println("disk_opt_tag : " + str);
        }
    }
}
