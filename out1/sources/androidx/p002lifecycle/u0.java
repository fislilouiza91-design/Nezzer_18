package androidx.p002lifecycle;

import androidx.annotation.CheckResult;
import androidx.annotation.MainThread;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.c;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "Transformations")
public final class u0 {

    public static final class a implements f0, f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f2965a;

        public a(l lVar) {
            this.f2965a = (Lambda) lVar;
        }

        @NotNull
        public final c<?> b() {
            return this.f2965a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof f0) || !(obj instanceof f)) {
                return false;
            }
            return this.f2965a.equals(((f) obj).b());
        }

        public final int hashCode() {
            return this.f2965a.hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f2965a.invoke(obj);
        }
    }

    @JvmName(name = "distinctUntilChanged")
    @NotNull
    @CheckResult
    @MainThread
    public static final d0 a(@NotNull d0 d0Var) {
        final d0 d0Var2 = new d0();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (d0Var.f2834e != LiveData.f2829k) {
            d0Var2.m(d0Var.d());
            booleanRef.element = false;
        }
        d0Var2.n(d0Var, new a(new l<Object, kotlin.l>() { // from class: androidx.lifecycle.Transformations$distinctUntilChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m83invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m83invoke(Object obj) {
                Object objD = d0Var2.d();
                if (booleanRef.element || ((objD == null && obj != null) || !(objD == null || objD.equals(obj)))) {
                    booleanRef.element = false;
                    d0Var2.m(obj);
                }
            }
        }));
        return d0Var2;
    }

    @JvmName(name = "map")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @CheckResult
    @MainThread
    public static final /* synthetic */ d0 b(LiveData liveData, final h1.a aVar) {
        i.f(liveData, "<this>");
        i.f(aVar, "mapFunction");
        final d0 d0Var = new d0();
        d0Var.n(liveData, new a(new l() { // from class: androidx.lifecycle.Transformations$map$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m85invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m85invoke(Object obj) {
                d0Var.m(aVar.apply(obj));
            }
        }));
        return d0Var;
    }

    @JvmName(name = "switchMap")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @CheckResult
    @MainThread
    public static final /* synthetic */ d0 c(LiveData liveData, final h1.a aVar) {
        i.f(liveData, "<this>");
        i.f(aVar, "switchMapFunction");
        final d0 d0Var = new d0();
        d0Var.n(liveData, new f0() { // from class: androidx.lifecycle.Transformations$switchMap$2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public LiveData f2875a;

            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                LiveData liveData2 = (LiveData) aVar.apply(obj);
                LiveData liveData3 = this.f2875a;
                if (liveData3 == liveData2) {
                    return;
                }
                final d0 d0Var2 = d0Var;
                if (liveData3 != null) {
                    i.c(liveData3);
                    d0Var2.o(liveData3);
                }
                this.f2875a = liveData2;
                if (liveData2 != null) {
                    i.c(liveData2);
                    d0Var2.n(liveData2, new u0.a(new l() { // from class: androidx.lifecycle.Transformations$switchMap$2$onChanged$1
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m87invoke(obj2);
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m87invoke(Object obj2) {
                            d0Var2.m(obj2);
                        }
                    }));
                }
            }
        });
        return d0Var;
    }

    @JvmName(name = "switchMap")
    @NotNull
    @CheckResult
    @MainThread
    public static final d0 d(@NotNull LiveData liveData, @NotNull final l lVar) {
        i.f(liveData, "<this>");
        i.f(lVar, "transform");
        final d0 d0Var = new d0();
        d0Var.n(liveData, new f0<Object>() { // from class: androidx.lifecycle.Transformations$switchMap$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public LiveData<Object> f2872a;

            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                LiveData<Object> liveData2 = (LiveData) lVar.invoke(obj);
                LiveData<Object> liveData3 = this.f2872a;
                if (liveData3 == liveData2) {
                    return;
                }
                final d0<Object> d0Var2 = d0Var;
                if (liveData3 != null) {
                    i.c(liveData3);
                    d0Var2.o(liveData3);
                }
                this.f2872a = liveData2;
                if (liveData2 != null) {
                    i.c(liveData2);
                    d0Var2.n(liveData2, new u0.a(new l<Object, kotlin.l>() { // from class: androidx.lifecycle.Transformations$switchMap$1$onChanged$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m86invoke(obj2);
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m86invoke(Object obj2) {
                            d0Var2.m(obj2);
                        }
                    }));
                }
            }
        });
        return d0Var;
    }
}
