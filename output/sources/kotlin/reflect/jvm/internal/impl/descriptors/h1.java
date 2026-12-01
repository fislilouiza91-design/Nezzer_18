package kotlin.reflect.jvm.internal.impl.descriptors;

import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.taobao.securityjni.BuildConfig;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<i1, Integer> f58307a;

    public static final class a extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f58308c = new a("inherited", false);
    }

    public static final class b extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f58309c = new b(BuildConfig.FLAVOR, false);
    }

    public static final class c extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c f58310c = new c("invisible_fake", false);
    }

    public static final class d extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final d f58311c = new d("local", false);
    }

    public static final class e extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final e f58312c = new e(IGetCouponBuffett.AcquireCodeType.CODE_PRIVATE, false);
    }

    public static final class f extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final f f58313c = new f("private_to_this", false);

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
        @NotNull
        public final String b() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final g f58314c = new g("protected", true);
    }

    public static final class h extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final h f58315c = new h(IGetCouponBuffett.AcquireCodeType.CODE_PUBLIC, true);
    }

    public static final class i extends i1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final i f58316c = new i("unknown", false);
    }

    static {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(f.f58313c, 0);
        mapBuilder.put(e.f58312c, 0);
        mapBuilder.put(b.f58309c, 1);
        mapBuilder.put(g.f58314c, 1);
        mapBuilder.put(h.f58315c, 2);
        f58307a = mapBuilder.build();
    }
}
