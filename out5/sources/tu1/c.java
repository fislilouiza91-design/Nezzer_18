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
    public static volatile c n;
    public static final d o = new d();
    public static final HashMap p = new HashMap();
    public final HashMap a;
    public final HashMap b;
    public final a c;
    public final e d;
    public final tu1.b e;
    public final tu1.a f;
    public final k g;
    public final ExecutorService h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    public class a extends ThreadLocal<C0157c> {
        @Override // java.lang.ThreadLocal
        public final C0157c initialValue() {
            return new C0157c();
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            a = iArr;
            try {
                iArr[ThreadMode.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ThreadMode.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: tu1.c$c, reason: collision with other inner class name */
    public static final class C0157c {
        public final ArrayList a = new ArrayList();
        public boolean b;
        public boolean c;
        public Object d;
    }

    public c() {
        this(o);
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
        if (n == null) {
            synchronized (c.class) {
                try {
                    if (n == null) {
                        n = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final void c(g gVar) {
        Object obj = gVar.a;
        l lVar = gVar.b;
        gVar.a = null;
        gVar.b = null;
        gVar.c = null;
        ArrayList arrayList = g.d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(gVar);
            }
        }
        if (lVar.c) {
            d(lVar, obj);
        }
    }

    public final void d(l lVar, Object obj) {
        try {
            lVar.b.a.invoke(lVar.a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            boolean z = obj instanceof i;
            boolean z2 = this.i;
            if (z) {
                if (z2) {
                    com.alibaba.aliexpresshd.notification.headsup.scene.c cVar = lVar.a;
                    com.alibaba.aliexpresshd.notification.headsup.scene.c.class.toString();
                    i iVar = (i) obj;
                    Objects.toString(iVar.a);
                    Objects.toString(iVar.b);
                    return;
                }
                return;
            }
            if (z2) {
                obj.getClass().toString();
                com.alibaba.aliexpresshd.notification.headsup.scene.c cVar2 = lVar.a;
                com.alibaba.aliexpresshd.notification.headsup.scene.c.class.toString();
            }
            if (this.k) {
                e(new i(cause, obj, lVar.a));
            }
        }
    }

    public final void e(Object obj) {
        C0157c c0157c = this.c.get();
        ArrayList arrayList = c0157c.a;
        arrayList.add(obj);
        if (c0157c.b) {
            return;
        }
        c0157c.c = Looper.getMainLooper() == Looper.myLooper();
        c0157c.b = true;
        while (!arrayList.isEmpty()) {
            try {
                f(arrayList.remove(0), c0157c);
            } catch (Throwable th) {
                c0157c.b = false;
                c0157c.c = false;
                throw th;
            }
        }
        c0157c.b = false;
        c0157c.c = false;
    }

    public final void f(Object obj, C0157c c0157c) throws Error {
        boolean zG;
        List list;
        Class<?> cls = obj.getClass();
        if (this.m) {
            HashMap map = p;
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
                        p.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = list.size();
            zG = false;
            for (int i = 0; i < size; i++) {
                zG |= g(obj, c0157c, (Class) list.get(i));
            }
        } else {
            zG = g(obj, c0157c, cls);
        }
        if (zG) {
            return;
        }
        if (this.j) {
            cls.toString();
        }
        if (!this.l || cls == f.class || cls == i.class) {
            return;
        }
        e(new f(obj));
    }

    public final boolean g(Object obj, C0157c c0157c, Class<?> cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (l lVar : copyOnWriteArrayList) {
            c0157c.d = obj;
            h(lVar, obj, c0157c.c);
        }
        return true;
    }

    public final void h(l lVar, Object obj, boolean z) {
        int i = b.a[lVar.b.b.ordinal()];
        if (i == 1) {
            d(lVar, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                d(lVar, obj);
                return;
            } else {
                this.d.a(lVar, obj);
                return;
            }
        }
        if (i != 3) {
            if (i != 4) {
                throw new IllegalStateException("Unknown thread mode: " + lVar.b.b);
            }
            tu1.a aVar = this.f;
            aVar.getClass();
            aVar.a.a(g.a(lVar, obj));
            aVar.b.h.execute(aVar);
            return;
        }
        if (!z) {
            d(lVar, obj);
            return;
        }
        tu1.b bVar = this.e;
        bVar.getClass();
        g gVarA = g.a(lVar, obj);
        synchronized (bVar) {
            try {
                bVar.a.a(gVarA);
                if (!bVar.c) {
                    bVar.c = true;
                    bVar.b.h.execute(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(com.alibaba.aliexpresshd.notification.headsup.scene.c cVar, j jVar) {
        Class<?> cls = jVar.c;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.get(cls);
        l lVar = new l(cVar, jVar);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(lVar)) {
            throw new EventBusException("Subscriber " + com.alibaba.aliexpresshd.notification.headsup.scene.c.class + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size) {
                copyOnWriteArrayList.add(i, lVar);
                break;
            }
            ((l) copyOnWriteArrayList.get(i)).getClass();
        }
        List arrayList = (List) this.b.get(cVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b.put(cVar, arrayList);
        }
        arrayList.add(cls);
    }

    public c(d dVar) {
        this.c = new a();
        this.a = new HashMap();
        this.b = new HashMap();
        new ConcurrentHashMap();
        this.d = new e(this, Looper.getMainLooper());
        this.e = new tu1.b(this);
        this.f = new tu1.a(this);
        dVar.getClass();
        this.g = new k();
        this.i = dVar.a;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = true;
        this.h = dVar.b;
    }
}
