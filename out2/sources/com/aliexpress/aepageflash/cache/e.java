package com.aliexpress.aepageflash.cache;

import android.util.LruCache;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.track.PageFlashTrackUtil;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public double a;
    public boolean b;
    public final a c;
    public final int d;

    @NotNull
    public final String e;

    public static final class a extends LruCache<String, CacheItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        public final int sizeOf(String str, CacheItem cacheItem) {
            Integer numValueOf;
            Object obj;
            Integer numValueOf2;
            String str2 = str;
            CacheItem cacheItem2 = cacheItem;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-159628335")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-159628335", new Object[]{this, str2, cacheItem2})).intValue();
            }
            if (str2 != null) {
                try {
                    byte[] bytes = str2.getBytes(kotlin.text.d.b);
                    i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                    numValueOf = Integer.valueOf(bytes.length);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            } else {
                numValueOf = null;
            }
            String jSONString = JSON.toJSONString(cacheItem2);
            if (jSONString != null) {
                byte[] bytes2 = jSONString.getBytes(kotlin.text.d.b);
                i.e(bytes2, "(this as java.lang.String).getBytes(charset)");
                numValueOf2 = Integer.valueOf(bytes2.length);
            } else {
                numValueOf2 = null;
            }
            obj = Result.constructor-impl(Integer.valueOf((numValueOf == null || numValueOf2 == null) ? 0 : numValueOf.intValue() + numValueOf2.intValue()));
            Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // android.util.LruCache
        public final void trimToSize(int i) {
            Object obj;
            e eVar = e.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1282835523")) {
                iSurgeon.surgeon$dispatch("-1282835523", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            if (i != -1) {
                try {
                    if (!eVar.b && i < eVar.getCurrentSize()) {
                        eVar.f(PageFlashTrackUtil.DeleteCacheReason.DELETE_BIZ_EXC);
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            }
            super.trimToSize(i);
            obj = Result.constructor-impl(l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("MemoryCache", th2.toString(), new Object[0]);
            }
        }
    }

    public e(int i, @NotNull String str) {
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        this.d = i;
        this.e = str;
        this.c = new a(i);
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final synchronized void a(@NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059573061")) {
            iSurgeon.surgeon$dispatch("-2059573061", new Object[]{this, deleteCacheReason});
            return;
        }
        i.f(deleteCacheReason, "reason");
        try {
            f(deleteCacheReason);
            this.c.evictAll();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("MemoryCache", th2.toString(), new Object[0]);
        }
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final synchronized void b(@NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500751697")) {
            iSurgeon.surgeon$dispatch("500751697", new Object[]{this, deleteCacheReason});
            return;
        }
        i.f(deleteCacheReason, "reason");
        this.b = true;
        f(deleteCacheReason);
        this.c.trimToSize(this.d / 2);
        this.b = false;
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final void c(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488139856")) {
            iSurgeon.surgeon$dispatch("1488139856", new Object[]{this, Double.valueOf(d)});
        } else {
            this.a = d;
        }
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final synchronized void d(@NotNull String str, @NotNull CacheItem cacheItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206779076")) {
            iSurgeon.surgeon$dispatch("1206779076", new Object[]{this, str, cacheItem});
        } else {
            i.f(str, "key");
            this.c.put(str, cacheItem);
        }
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final synchronized void e(@NotNull String str, @NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128706052")) {
            iSurgeon.surgeon$dispatch("2128706052", new Object[]{this, str, deleteCacheReason});
            return;
        }
        i.f(str, "key");
        i.f(deleteCacheReason, "reason");
        f(deleteCacheReason);
        this.c.remove(str);
    }

    public final void f(PageFlashTrackUtil.DeleteCacheReason deleteCacheReason) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965100899")) {
            iSurgeon.surgeon$dispatch("-965100899", new Object[]{this, deleteCacheReason});
            return;
        }
        PageFlashTrackUtil.a aVar = PageFlashTrackUtil.b;
        String strValueOf = String.valueOf(is.a.m.m());
        ms.a.C0165a c0165a = ms.a.a;
        aVar.d(this.e, deleteCacheReason, strValueOf, String.valueOf(c0165a.a(this.d)), String.valueOf(this.a), String.valueOf(c0165a.a(getCurrentSize())));
    }

    @Override // com.aliexpress.aepageflash.cache.d
    @Nullable
    public final synchronized CacheItem get(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471687121")) {
            return (CacheItem) iSurgeon.surgeon$dispatch("-1471687121", new Object[]{this, str});
        }
        i.f(str, "key");
        return this.c.get(str);
    }

    @Override // com.aliexpress.aepageflash.cache.d
    public final synchronized int getCurrentSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039830142")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2039830142", new Object[]{this})).intValue();
        }
        return this.c.size();
    }
}
