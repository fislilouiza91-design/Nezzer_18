package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.load.java.a0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements v.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f58685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap f58686j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f58688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f58690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f58691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f58692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public KotlinClassHeader.Kind f58693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f58694h;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0702a implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f58695a = new ArrayList();

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
        public final void a() {
            f((String[]) this.f58695a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
        @Nullable
        public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
        public final void c(@Nullable Object obj) {
            if (obj instanceof String) {
                this.f58695a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
        public final void d(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
        public final void e(@NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        }

        public abstract void f(@NotNull String[] strArr);
    }

    public class b implements v.a {
        public b() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void c(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void d(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void e(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable Object obj) {
            String strB = fVar.b();
            boolean zEquals = "k".equals(strB);
            a aVar = a.this;
            if (zEquals) {
                if (obj instanceof Integer) {
                    aVar.f58693g = KotlinClassHeader.Kind.getById(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strB)) {
                if (obj instanceof int[]) {
                    aVar.f58687a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    aVar.f58688b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strB)) {
                if (obj instanceof Integer) {
                    aVar.f58689c = ((Integer) obj).intValue();
                }
            } else if ("pn".equals(strB) && (obj instanceof String) && !((String) obj).isEmpty()) {
                aVar.getClass();
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.b f(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            String strB = fVar.b();
            if ("d1".equals(strB)) {
                return new kotlin.reflect.jvm.internal.impl.load.kotlin.header.b(this);
            }
            if ("d2".equals(strB)) {
                return new kotlin.reflect.jvm.internal.impl.load.kotlin.header.c(this);
            }
            return null;
        }
    }

    public class c implements v.a {
        public c() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void c(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void d(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void e(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable Object obj) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.b f(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            if ("b".equals(fVar.b())) {
                return new kotlin.reflect.jvm.internal.impl.load.kotlin.header.d(this);
            }
            return null;
        }
    }

    public class d implements v.a {
        public d() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void c(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void d(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void e(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable Object obj) {
            String strB = fVar.b();
            boolean zEquals = "version".equals(strB);
            a aVar = a.this;
            if (zEquals) {
                if (obj instanceof int[]) {
                    aVar.f58687a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strB)) {
                aVar.f58688b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.b f(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            String strB = fVar.b();
            if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
                return new e(this);
            }
            if ("strings".equals(strB)) {
                return new f(this);
            }
            return null;
        }
    }

    static {
        try {
            f58685i = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f58685i = false;
        }
        HashMap map = new HashMap();
        f58686j = map;
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
    public final void a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
    @Nullable
    public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull vv1.b bVar2) {
        KotlinClassHeader.Kind kind;
        kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar.a();
        if (cVarA.equals(a0.f58426a)) {
            return new b();
        }
        if (cVarA.equals(a0.f58440o)) {
            return new c();
        }
        if (f58685i || this.f58693g != null || (kind = (KotlinClassHeader.Kind) f58686j.get(bVar)) == null) {
            return null;
        }
        this.f58693g = kind;
        return new d();
    }
}
