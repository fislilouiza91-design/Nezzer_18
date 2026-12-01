package kotlin.reflect.jvm.internal.impl.descriptors;

import com.taobao.securityjni.BuildConfig;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 {

    @NotNull
    public static final Map<i1, Integer> a;

    public static final class a extends i1 {

        @NotNull
        public static final a c = new a("inherited", false);
    }

    public static final class b extends i1 {

        @NotNull
        public static final b c = new b(BuildConfig.FLAVOR, false);
    }

    public static final class c extends i1 {

        @NotNull
        public static final c c = new c("invisible_fake", false);
    }

    public static final class d extends i1 {

        @NotNull
        public static final d c = new d(AgooConstants.MESSAGE_LOCAL, false);
    }

    public static final class e extends i1 {

        @NotNull
        public static final e c = new e("private", false);
    }

    public static final class f extends i1 {

        @NotNull
        public static final f c = new f("private_to_this", false);

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
        @NotNull
        public final String b() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends i1 {

        @NotNull
        public static final g c = new g("protected", true);
    }

    public static final class h extends i1 {

        @NotNull
        public static final h c = new h("public", true);
    }

    public static final class i extends i1 {

        @NotNull
        public static final i c = new i("unknown", false);
    }

    static {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(f.c, 0);
        mapBuilder.put(e.c, 0);
        mapBuilder.put(b.c, 1);
        mapBuilder.put(g.c, 1);
        mapBuilder.put(h.c, 2);
        a = mapBuilder.build();
    }
}
