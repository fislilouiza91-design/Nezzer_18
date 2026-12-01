package vf1;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1016a f71461a = new C1016a();

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements androidx.core.util.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f71462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f71463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f71464c;

        public c(@NonNull f fVar, @NonNull b bVar, @NonNull e eVar) {
            this.f71464c = fVar;
            this.f71462a = bVar;
            this.f71463b = eVar;
        }

        @Override // androidx.core.util.d
        public final boolean a(@NonNull T t7) {
            if (t7 instanceof d) {
                ((d) t7).a().f71465a = true;
            }
            this.f71463b.a(t7);
            return this.f71464c.a(t7);
        }

        @Override // androidx.core.util.d
        public final T acquire() {
            T tA = (T) this.f71464c.acquire();
            if (tA == null) {
                tA = this.f71462a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    tA.getClass().toString();
                }
            }
            if (tA instanceof d) {
                tA.a().f71465a = false;
            }
            return (T) tA;
        }
    }

    public interface d {
        @NonNull
        vf1.d.a a();
    }

    public interface e<T> {
        void a(@NonNull T t7);
    }

    @NonNull
    public static c a(int i12, @NonNull b bVar) {
        return new c(new f(i12), bVar, f71461a);
    }

    /* JADX INFO: renamed from: vf1.a$a, reason: collision with other inner class name */
    public class C1016a implements e<Object> {
        @Override // vf1.a.e
        public final void a(@NonNull Object obj) {
        }
    }
}
