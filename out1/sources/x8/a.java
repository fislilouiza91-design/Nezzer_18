package x8;

import android.text.TextUtils;
import androidx.core.app.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import tg0.i;
import v0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final IAVFSCache f16877c;

    /* JADX INFO: renamed from: x8.a$a, reason: collision with other inner class name */
    public static final class C0228a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16878a = 10485760;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public String f16879b = CodeInputView.EMPTY_TEXT;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f16880c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f16881d = true;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1243394235")) {
                return (a) iSurgeon.surgeon$dispatch("1243394235", new Object[]{this});
            }
            if (TextUtils.isEmpty(this.f16879b)) {
                throw new RuntimeException("Cache Module Name should not empty");
            }
            return new a(this.f16879b, this.f16878a, this.f16880c, this.f16881d);
        }

        @NotNull
        public final C0228a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1781165519")) {
                return (C0228a) iSurgeon.surgeon$dispatch("1781165519", new Object[]{this, "search_imagesearch_history_cache"});
            }
            this.f16879b = "search_imagesearch_history_cache";
            return this;
        }

        @NotNull
        public final C0228a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-165536138")) {
                return (C0228a) iSurgeon.surgeon$dispatch("-165536138", new Object[]{this, Boolean.FALSE});
            }
            this.f16880c = false;
            return this;
        }

        @NotNull
        public final C0228a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-714117681")) {
                return (C0228a) iSurgeon.surgeon$dispatch("-714117681", new Object[]{this, Long.valueOf(b.LIMITED_APP_SPACE)});
            }
            this.f16878a = b.LIMITED_APP_SPACE;
            return this;
        }

        @NotNull
        public final C0228a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1392554672")) {
                return (C0228a) iSurgeon.surgeon$dispatch("1392554672", new Object[]{this, Boolean.FALSE});
            }
            this.f16881d = false;
            return this;
        }
    }

    public a(@NotNull String str, long j10, boolean z10, boolean z11) {
        this.f16875a = z10;
        this.f16876b = z11;
        AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(str, false);
        AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
        aVFSCacheConfig.limitSize = Long.valueOf(j10);
        aVFSCacheConfig.fileMemMaxSize = 0L;
        aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
        this.f16877c = aVFSCacheCacheForModule.getFileCache();
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734409604")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("734409604", new Object[]{this, "path"});
        }
        try {
            IAVFSCache iAVFSCache = this.f16877c;
            return JSON.parseObject(iAVFSCache != null ? (String) iAVFSCache.objectForKey(b()) : null);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return null;
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        String str = "path";
        if (InstrumentAPI.support(iSurgeon, "-192022749")) {
            return (String) iSurgeon.surgeon$dispatch("-192022749", new Object[]{this, "path"});
        }
        if (this.f16875a) {
            str = "path_" + e.q().g();
        }
        if (!this.f16876b) {
            return str;
        }
        StringBuilder sbB = q.b(str, '_');
        sbB.append(i.e().getAppLanguage());
        return sbB.toString();
    }

    public final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632906789")) {
            iSurgeon.surgeon$dispatch("632906789", new Object[]{this, "path", jSONObject});
            return;
        }
        try {
            String strB = b();
            IAVFSCache iAVFSCache = this.f16877c;
            Result.constructor-impl(iAVFSCache != null ? Boolean.valueOf(iAVFSCache.setObjectForKey(strB, JSON.toJSONString(jSONObject))) : null);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
