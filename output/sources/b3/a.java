package b3;

import android.support.v4.media.session.PlaybackStateCompat;
import android.taobao.windvane.jsbridge.api.WVFile;
import android.text.TextUtils;
import anet.channel.util.ALog;
import anetwork.channel.cache.Cache;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.ju.track.impl.TrackImpl;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Cache {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f5577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0059a f5578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f5579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f5580g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3.a f5581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IAVFSCache f5583c;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    public static class C0059a implements IAVFSCache.OnObjectSetCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectSetCallback
        public final void onObjectSetCallback(String str, boolean z12) {
            ALog.f("anet.AVFSCacheImpl", "[onObjectSetCallback]", null, "key", str, "result", Boolean.valueOf(z12));
        }
    }

    public static class b implements IAVFSCache.OnObjectRemoveCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectRemoveCallback
        public final void onObjectRemoveCallback(String str, boolean z12) {
            ALog.f("anet.AVFSCacheImpl", "[onObjectRemoveCallback]", null, "key", str, "result", Boolean.valueOf(z12));
        }
    }

    public static class c implements IAVFSCache.OnAllObjectRemoveCallback {
        @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnAllObjectRemoveCallback
        public final void onAllObjectRemoveCallback(boolean z12) {
            ALog.f("anet.AVFSCacheImpl", "[onAllObjectRemoveCallback]", null, "result", Boolean.valueOf(z12));
        }
    }

    static {
        try {
            f5578e = new C0059a();
            f5579f = new b();
            f5580g = new c();
        } catch (ClassNotFoundException unused) {
            f5577d = false;
            ALog.h("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    public a(v3.a aVar) {
        if (aVar == null) {
            aVar = new v3.a();
            aVar.f71210a = "";
            aVar.f71211b = WVFile.FILE_MAX_SIZE;
        }
        this.f5581a = aVar;
        this.f5582b = TextUtils.isEmpty(aVar.f71210a) ? "networksdk.httpcache" : q.b("networksdk.httpcache", TrackImpl.PARAM_INTERNAL_SPM_SPLIT, aVar.f71210a);
    }

    public final void a() {
        AVFSCache aVFSCacheCacheForModule;
        if (f5577d && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(this.f5582b)) != null) {
            long j12 = this.f5581a.f71211b;
            if (j12 <= 0 || j12 >= v0.b.LIMITED_APP_SPACE) {
                j12 = WVFile.FILE_MAX_SIZE;
            }
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(j12);
            aVFSCacheConfig.fileMemMaxSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
            this.f5583c = aVFSCacheCacheForModule.getFileCache();
        }
    }

    public final void b(String str, Cache.Entry entry) {
        if (f5577d) {
            try {
                IAVFSCache iAVFSCache = this.f5583c;
                if (iAVFSCache != null) {
                    iAVFSCache.setObjectForKey(q.d(str), entry, f5578e);
                }
            } catch (Exception e12) {
                ALog.d("anet.AVFSCacheImpl", "put cache failed", null, e12, new Object[0]);
            }
        }
    }

    public final void c(String str) {
        if (f5577d) {
            try {
                IAVFSCache iAVFSCache = this.f5583c;
                if (iAVFSCache != null) {
                    iAVFSCache.removeObjectForKey(q.d(str), f5579f);
                }
            } catch (Exception e12) {
                ALog.d("anet.AVFSCacheImpl", "remove cache failed", null, e12, new Object[0]);
            }
        }
    }
}
