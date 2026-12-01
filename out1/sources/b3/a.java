package b3;

import android.support.v4.media.session.PlaybackStateCompat;
import android.taobao.windvane.jsbridge.api.WVFile;
import android.text.TextUtils;
import anet.channel.util.ALog;
import anetwork.channel.cache.Cache;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Cache {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f4463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0043a f4464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f4465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f4466g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3.a f4467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IAVFSCache f4469c;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    public static class C0043a implements IAVFSCache.OnObjectSetCallback {
        public final void onObjectSetCallback(String str, boolean z10) {
            ALog.f("anet.AVFSCacheImpl", "[onObjectSetCallback]", null, "key", str, "result", Boolean.valueOf(z10));
        }
    }

    public static class b implements IAVFSCache.OnObjectRemoveCallback {
        public final void onObjectRemoveCallback(String str, boolean z10) {
            ALog.f("anet.AVFSCacheImpl", "[onObjectRemoveCallback]", null, "key", str, "result", Boolean.valueOf(z10));
        }
    }

    public static class c implements IAVFSCache.OnAllObjectRemoveCallback {
        public final void onAllObjectRemoveCallback(boolean z10) {
            ALog.f("anet.AVFSCacheImpl", "[onAllObjectRemoveCallback]", null, "result", Boolean.valueOf(z10));
        }
    }

    static {
        try {
            f4464e = new C0043a();
            f4465f = new b();
            f4466g = new c();
        } catch (ClassNotFoundException unused) {
            f4463d = false;
            ALog.h("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    public a(v3.a aVar) {
        if (aVar == null) {
            aVar = new v3.a();
            aVar.f16569a = CodeInputView.EMPTY_TEXT;
            aVar.f16570b = WVFile.FILE_MAX_SIZE;
        }
        this.f4467a = aVar;
        this.f4468b = TextUtils.isEmpty(aVar.f16569a) ? "networksdk.httpcache" : q.b("networksdk.httpcache", ".", aVar.f16569a);
    }

    public final void a() {
        AVFSCache aVFSCacheCacheForModule;
        if (f4463d && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(this.f4468b)) != null) {
            long j10 = this.f4467a.f16570b;
            if (j10 <= 0 || j10 >= v0.b.LIMITED_APP_SPACE) {
                j10 = WVFile.FILE_MAX_SIZE;
            }
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(j10);
            aVFSCacheConfig.fileMemMaxSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
            this.f4469c = aVFSCacheCacheForModule.getFileCache();
        }
    }

    public final void b(String str, Cache.Entry entry) {
        if (f4463d) {
            try {
                IAVFSCache iAVFSCache = this.f4469c;
                if (iAVFSCache != null) {
                    iAVFSCache.setObjectForKey(q.d(str), entry, f4464e);
                }
            } catch (Exception e10) {
                ALog.d("anet.AVFSCacheImpl", "put cache failed", null, e10, new Object[0]);
            }
        }
    }

    public final void c(String str) {
        if (f4463d) {
            try {
                IAVFSCache iAVFSCache = this.f4469c;
                if (iAVFSCache != null) {
                    iAVFSCache.removeObjectForKey(q.d(str), f4465f);
                }
            } catch (Exception e10) {
                ALog.d("anet.AVFSCacheImpl", "remove cache failed", null, e10, new Object[0]);
            }
        }
    }
}
