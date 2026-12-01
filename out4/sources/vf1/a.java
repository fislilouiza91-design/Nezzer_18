package vf1;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final C0135a a = new C0135a();

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements androidx.core.util.d<T> {
        public final b<T> a;
        public final e<T> b;
        public final f c;

        public c(@NonNull f fVar, @NonNull b bVar, @NonNull e eVar) {
            this.c = fVar;
            this.a = bVar;
            this.b = eVar;
        }

        public final boolean a(@NonNull T t) {
            if (t instanceof d) {
                ((d) t).a().a = true;
            }
            this.b.a(t);
            return this.c.a(t);
        }

        public final T acquire() {
            T tA = (T) this.c.acquire();
            if (tA == null) {
                tA = this.a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    tA.getClass().toString();
                }
            }
            if (tA instanceof d) {
                tA.a().a = false;
            }
            return (T) tA;
        }
    }

    public interface d {
        @NonNull
        vf1.d.a a();
    }

    public interface e<T> {
        void a(@NonNull T t);
    }

    @NonNull
    public static c a(int i, @NonNull b bVar) {
        return new c(new f(i), bVar, a);
    }

    /* JADX INFO: renamed from: vf1.a$a, reason: collision with other inner class name */
    public class C0135a implements e<Object> {
        @Override // vf1.a.e
        public final void a(@NonNull Object obj) {
        }
    }
}
