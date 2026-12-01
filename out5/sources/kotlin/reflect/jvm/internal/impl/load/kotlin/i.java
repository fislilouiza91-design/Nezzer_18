package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends e<rv1.c, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> {

    @NotNull
    public final h0 c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.c0 d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.f e;

    @NotNull
    public gw1.c f;

    public abstract class a implements v.a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.i$a$a, reason: collision with other inner class name */
        public static final class C0098a implements v.a {
            public final /* synthetic */ j a;
            public final /* synthetic */ j b;
            public final /* synthetic */ a c;
            public final /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f d;
            public final /* synthetic */ ArrayList<rv1.c> e;

            public C0098a(j jVar, a aVar, kotlin.reflect.jvm.internal.impl.name.f fVar, ArrayList arrayList) {
                this.b = jVar;
                this.c = aVar;
                this.d = fVar;
                this.e = arrayList;
                this.a = jVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final void a() {
                this.b.a();
                kotlin.reflect.jvm.internal.impl.resolve.constants.a aVar = new kotlin.reflect.jvm.internal.impl.resolve.constants.a((rv1.c) kotlin.collections.y.Z(this.e));
                ((j) this.c).b.put(this.d, aVar);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final v.a b(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.f fVar) {
                return this.a.b(bVar, fVar);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final void c(kotlin.reflect.jvm.internal.impl.name.f fVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.f fVar2) {
                this.a.c(fVar, bVar, fVar2);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final void d(kotlin.reflect.jvm.internal.impl.name.f fVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
                this.a.d(fVar, fVar2);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final void e(kotlin.reflect.jvm.internal.impl.name.f fVar, Object obj) {
                this.a.e(fVar, obj);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
            public final v.b f(kotlin.reflect.jvm.internal.impl.name.f fVar) {
                return this.a.f(fVar);
            }
        }

        public static final class b implements v.b {
            public final ArrayList<kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a = new ArrayList<>();
            public final /* synthetic */ i b;
            public final /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f c;
            public final /* synthetic */ a d;

            /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.i$a$b$a, reason: collision with other inner class name */
            public static final class C0099a implements v.a {
                public final /* synthetic */ j a;
                public final /* synthetic */ j b;
                public final /* synthetic */ b c;
                public final /* synthetic */ ArrayList<rv1.c> d;

                public C0099a(j jVar, b bVar, ArrayList arrayList) {
                    this.b = jVar;
                    this.c = bVar;
                    this.d = arrayList;
                    this.a = jVar;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final void a() {
                    this.b.a();
                    this.c.a.add(new kotlin.reflect.jvm.internal.impl.resolve.constants.a((rv1.c) kotlin.collections.y.Z(this.d)));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final v.a b(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.f fVar) {
                    return this.a.b(bVar, fVar);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final void c(kotlin.reflect.jvm.internal.impl.name.f fVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.f fVar2) {
                    this.a.c(fVar, bVar, fVar2);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final void d(kotlin.reflect.jvm.internal.impl.name.f fVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
                    this.a.d(fVar, fVar2);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final void e(kotlin.reflect.jvm.internal.impl.name.f fVar, Object obj) {
                    this.a.e(fVar, obj);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
                public final v.b f(kotlin.reflect.jvm.internal.impl.name.f fVar) {
                    return this.a.f(fVar);
                }
            }

            public b(i iVar, kotlin.reflect.jvm.internal.impl.name.f fVar, a aVar) {
                this.b = iVar;
                this.c = fVar;
                this.d = aVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
            public final void a() {
                ArrayList<kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> elements = this.a;
                j jVar = (j) this.d;
                jVar.getClass();
                kotlin.jvm.internal.i.f(elements, "elements");
                kotlin.reflect.jvm.internal.impl.name.f fVar = this.c;
                f1 f1VarB = yv1.b.b(fVar, jVar.d);
                if (f1VarB != null) {
                    HashMap<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> map = jVar.b;
                    List value = xw1.a.b(elements);
                    kotlin.reflect.jvm.internal.impl.types.e0 type = f1VarB.getType();
                    kotlin.jvm.internal.i.e(type, "getType(...)");
                    kotlin.jvm.internal.i.f(value, "value");
                    map.put(fVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.x(value, type));
                    return;
                }
                if (jVar.c.o(jVar.e) && kotlin.jvm.internal.i.a(fVar.b(), "value")) {
                    ArrayList arrayList = new ArrayList();
                    for (kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVar : elements) {
                        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.a) {
                            arrayList.add(gVar);
                        }
                    }
                    List<rv1.c> list = jVar.f;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add((rv1.c) ((kotlin.reflect.jvm.internal.impl.resolve.constants.a) it.next()).a);
                    }
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
            public final v.a b(kotlin.reflect.jvm.internal.impl.name.b bVar) {
                ArrayList arrayList = new ArrayList();
                return new C0099a(this.b.p(bVar, u0.a, arrayList), this, arrayList);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
            public final void c(Object obj) {
                this.a.add(i.t(this.b, this.c, obj));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
            public final void d(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.f fVar) {
                this.a.add(new kotlin.reflect.jvm.internal.impl.resolve.constants.k(bVar, fVar));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.b
            public final void e(kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
                this.a.add(new kotlin.reflect.jvm.internal.impl.resolve.constants.r(new kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b(fVar)));
            }
        }

        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            ArrayList arrayList = new ArrayList();
            return new C0098a(i.this.p(bVar, u0.a, arrayList), this, fVar, arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void c(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2) {
            ((j) this).b.put(fVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.k(bVar, fVar2));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void d(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
            ((j) this).b.put(fVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.r(new kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b(fVar2)));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        public final void e(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable Object obj) {
            ((j) this).b.put(fVar, i.t(i.this, fVar, obj));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
        @Nullable
        public final v.b f(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
            return new b(i.this, fVar, this);
        }
    }

    public i(@NotNull h0 h0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.c0 c0Var, @NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull vv1.g gVar) {
        super(lockBasedStorageManager, gVar);
        this.c = h0Var;
        this.d = c0Var;
        this.e = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.f(h0Var, c0Var);
        this.f = gw1.c.g;
    }

    public static final kotlin.reflect.jvm.internal.impl.resolve.constants.g t(i iVar, kotlin.reflect.jvm.internal.impl.name.f fVar, Object obj) {
        kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarB = kotlin.reflect.jvm.internal.impl.resolve.constants.i.a.b(obj, iVar.c);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + fVar;
        kotlin.jvm.internal.i.f(message, "message");
        return new kotlin.reflect.jvm.internal.impl.resolve.constants.l.a(message);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @Nullable
    public final j p(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull u0 u0Var, @NotNull List result) {
        kotlin.jvm.internal.i.f(result, "result");
        return new j(this, FindClassInModuleKt.c(this.c, bVar, this.d), bVar, result, u0Var);
    }
}
