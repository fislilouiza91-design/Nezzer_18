package xw1;

import com.taobao.message.orm_common.model.NodeModelDao;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: Add missing generic type declarations: [N] */
    public static class a<N> extends AbstractC1070b<N, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f73452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f73453b;

        public a(l lVar, boolean[] zArr) {
            this.f73452a = lVar;
            this.f73453b = zArr;
        }

        @Override // xw1.b.d
        public final Object a() {
            return Boolean.valueOf(this.f73453b[0]);
        }

        @Override // xw1.b.d
        public final boolean c(N n12) {
            boolean zBooleanValue = ((Boolean) this.f73452a.invoke(n12)).booleanValue();
            boolean[] zArr = this.f73453b;
            if (zBooleanValue) {
                zArr[0] = true;
            }
            return !zArr[0];
        }
    }

    public interface c<N> {
        @NotNull
        Iterable<? extends N> a(N n12);
    }

    public interface d<N, R> {
        R a();

        void b(N n12);

        boolean c(N n12);
    }

    public static class e<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f73454a = new HashSet();
    }

    public static /* synthetic */ void a(int i12) {
        Object[] objArr = new Object[3];
        switch (i12) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = NodeModelDao.TABLENAME;
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i12) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Object b(@NotNull Collection collection, @NotNull c cVar, @NotNull AbstractC1070b abstractC1070b) {
        e eVar = new e();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c(it.next(), cVar, eVar, abstractC1070b);
        }
        return abstractC1070b.a();
    }

    public static void c(@NotNull Object obj, @NotNull c cVar, @NotNull e eVar, @NotNull AbstractC1070b abstractC1070b) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (eVar.f73454a.add(obj) && abstractC1070b.c(obj)) {
            Iterator it = cVar.a(obj).iterator();
            while (it.hasNext()) {
                c(it.next(), cVar, eVar, abstractC1070b);
            }
            abstractC1070b.b(obj);
        }
    }

    public static <N> Boolean d(@NotNull Collection<N> collection, @NotNull c<N> cVar, @NotNull l<N, Boolean> lVar) {
        if (lVar != null) {
            return (Boolean) b(collection, cVar, new a(lVar, new boolean[1]));
        }
        a(9);
        throw null;
    }

    /* JADX INFO: renamed from: xw1.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC1070b<N, R> implements d<N, R> {
        @Override // xw1.b.d
        public void b(N n12) {
        }
    }
}
