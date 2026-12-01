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
    public static class a<N> extends AbstractC0162b<N, Boolean> {
        public final /* synthetic */ l a;
        public final /* synthetic */ boolean[] b;

        public a(l lVar, boolean[] zArr) {
            this.a = lVar;
            this.b = zArr;
        }

        @Override // xw1.b.d
        public final Object a() {
            return Boolean.valueOf(this.b[0]);
        }

        @Override // xw1.b.d
        public final boolean c(N n) {
            boolean zBooleanValue = ((Boolean) this.a.invoke(n)).booleanValue();
            boolean[] zArr = this.b;
            if (zBooleanValue) {
                zArr[0] = true;
            }
            return !zArr[0];
        }
    }

    public interface c<N> {
        @NotNull
        Iterable<? extends N> a(N n);
    }

    public interface d<N, R> {
        R a();

        void b(N n);

        boolean c(N n);
    }

    public static class e<N> {
        public final HashSet a = new HashSet();
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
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
        switch (i) {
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

    public static Object b(@NotNull Collection collection, @NotNull c cVar, @NotNull AbstractC0162b abstractC0162b) {
        e eVar = new e();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c(it.next(), cVar, eVar, abstractC0162b);
        }
        return abstractC0162b.a();
    }

    public static void c(@NotNull Object obj, @NotNull c cVar, @NotNull e eVar, @NotNull AbstractC0162b abstractC0162b) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (eVar.a.add(obj) && abstractC0162b.c(obj)) {
            Iterator it = cVar.a(obj).iterator();
            while (it.hasNext()) {
                c(it.next(), cVar, eVar, abstractC0162b);
            }
            abstractC0162b.b(obj);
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
    public static abstract class AbstractC0162b<N, R> implements d<N, R> {
        @Override // xw1.b.d
        public void b(N n) {
        }
    }
}
