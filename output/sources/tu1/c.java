package tu1;

import android.os.Looper;
import de.greenrobot.event.EventBusException;
import de.greenrobot.event.ThreadMode;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile c f69767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f69768o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap f69769p = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f69770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f69771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f69772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f69773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tu1.b f69774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final tu1.a f69775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f69776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f69777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f69778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f69779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f69780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f69781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f69782m;

    public class a extends ThreadLocal<C0969c> {
        @Override // java.lang.ThreadLocal
        public final C0969c initialValue() {
            return new C0969c();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69783a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f69783a = iArr;
            try {
                iArr[ThreadMode.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69783a[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69783a[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69783a[ThreadMode.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: tu1.c$c, reason: collision with other inner class name */
    public static final class C0969c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f69784a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f69785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f69786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f69787d;
    }

    public c() {
        this(f69768o);
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static c b() {
        if (f69767n == null) {
            synchronized (c.class) {
                try {
                    if (f69767n == null) {
                        f69767n = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f69767n;
    }

    public final void c(g gVar) {
        Object obj = gVar.f69797a;
        l lVar = gVar.f69798b;
        gVar.f69797a = null;
        gVar.f69798b = null;
        gVar.f69799c = null;
        ArrayList arrayList = g.f69796d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(gVar);
            }
        }
        if (lVar.f69812c) {
            d(lVar, obj);
        }
    }

    public final void d(l lVar, Object obj) {
        try {
            lVar.f69811b.f69804a.invoke(lVar.f69810a, obj);
        } catch (IllegalAccessException e12) {
            throw new IllegalStateException("Unexpected exception", e12);
        } catch (InvocationTargetException e13) {
            Throwable cause = e13.getCause();
            boolean z12 = obj instanceof i;
            boolean z13 = this.f69778i;
            if (z12) {
                if (z13) {
                    com.alibaba.aliexpresshd.notification.headsup.scene.c cVar = lVar.f69810a;
                    com.alibaba.aliexpresshd.notification.headsup.scene.c.class.toString();
                    i iVar = (i) obj;
                    Objects.toString(iVar.f69802a);
                    Objects.toString(iVar.f69803b);
                    return;
                }
                return;
            }
            if (z13) {
                obj.getClass().toString();
                com.alibaba.aliexpresshd.notification.headsup.scene.c cVar2 = lVar.f69810a;
                com.alibaba.aliexpresshd.notification.headsup.scene.c.class.toString();
            }
            if (this.f69780k) {
                e(new i(cause, obj, lVar.f69810a));
            }
        }
    }

    public final void e(Object obj) {
        C0969c c0969c = this.f69772c.get();
        ArrayList arrayList = c0969c.f69784a;
        arrayList.add(obj);
        if (c0969c.f69785b) {
            return;
        }
        c0969c.f69786c = Looper.getMainLooper() == Looper.myLooper();
        c0969c.f69785b = true;
        while (!arrayList.isEmpty()) {
            try {
                f(arrayList.remove(0), c0969c);
            } catch (Throwable th2) {
                c0969c.f69785b = false;
                c0969c.f69786c = false;
                throw th2;
            }
        }
        c0969c.f69785b = false;
        c0969c.f69786c = false;
    }

    public final void f(Object obj, C0969c c0969c) throws Error {
        boolean zG;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f69782m) {
            HashMap map = f69769p;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            a(arrayList, superclass.getInterfaces());
                        }
                        f69769p.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int size = list.size();
            zG = false;
            for (int i12 = 0; i12 < size; i12++) {
                zG |= g(obj, c0969c, (Class) list.get(i12));
            }
        } else {
            zG = g(obj, c0969c, cls);
        }
        if (zG) {
            return;
        }
        if (this.f69779j) {
            cls.toString();
        }
        if (!this.f69781l || cls == f.class || cls == i.class) {
            return;
        }
        e(new f(obj));
    }

    public final boolean g(Object obj, C0969c c0969c, Class<?> cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f69770a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (l lVar : copyOnWriteArrayList) {
            c0969c.f69787d = obj;
            h(lVar, obj, c0969c.f69786c);
        }
        return true;
    }

    public final void h(l lVar, Object obj, boolean z12) {
        int i12 = b.f69783a[lVar.f69811b.f69805b.ordinal()];
        if (i12 == 1) {
            d(lVar, obj);
            return;
        }
        if (i12 == 2) {
            if (z12) {
                d(lVar, obj);
                return;
            } else {
                this.f69773d.a(lVar, obj);
                return;
            }
        }
        if (i12 != 3) {
            if (i12 != 4) {
                throw new IllegalStateException("Unknown thread mode: " + lVar.f69811b.f69805b);
            }
            tu1.a aVar = this.f69775f;
            aVar.getClass();
            aVar.f69762a.a(g.a(lVar, obj));
            aVar.f69763b.f69777h.execute(aVar);
            return;
        }
        if (!z12) {
            d(lVar, obj);
            return;
        }
        tu1.b bVar = this.f69774e;
        bVar.getClass();
        g gVarA = g.a(lVar, obj);
        synchronized (bVar) {
            try {
                bVar.f69764a.a(gVarA);
                if (!bVar.f69766c) {
                    bVar.f69766c = true;
                    bVar.f69765b.f69777h.execute(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(com.alibaba.aliexpresshd.notification.headsup.scene.c cVar, j jVar) {
        Class<?> cls = jVar.f69806c;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f69770a.get(cls);
        l lVar = new l(cVar, jVar);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f69770a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(lVar)) {
            throw new EventBusException("Subscriber " + com.alibaba.aliexpresshd.notification.headsup.scene.c.class + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i12 = 0; i12 <= size; i12++) {
            if (i12 == size) {
                copyOnWriteArrayList.add(i12, lVar);
                break;
            }
            ((l) copyOnWriteArrayList.get(i12)).getClass();
        }
        List arrayList = (List) this.f69771b.get(cVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f69771b.put(cVar, arrayList);
        }
        arrayList.add(cls);
    }

    public c(d dVar) {
        this.f69772c = new a();
        this.f69770a = new HashMap();
        this.f69771b = new HashMap();
        new ConcurrentHashMap();
        this.f69773d = new e(this, Looper.getMainLooper());
        this.f69774e = new tu1.b(this);
        this.f69775f = new tu1.a(this);
        dVar.getClass();
        this.f69776g = new k();
        this.f69778i = dVar.f69789a;
        this.f69779j = true;
        this.f69780k = true;
        this.f69781l = true;
        this.f69782m = true;
        this.f69777h = dVar.f69790b;
    }
}
