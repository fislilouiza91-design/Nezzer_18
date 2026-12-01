package vm;

import android.os.Looper;
import android.os.SystemClock;
import com.alibaba.taffy.bus.EventMode;
import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.annotation.Subscribe;
import com.alibaba.taffy.bus.exception.IllegalSubscriberException;
import com.alibaba.taffy.core.collection.PriorityBlockingArraySet;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import wm.d.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f71575a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f71576b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f71577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wm.d f71578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap<String, Set<b>> f71579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap<Object, Map<String, Collection<b>>> f71580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zm.a f71581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f71582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f71583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f71584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f71585k;

    public class a extends ThreadLocal<vm.a> {
        @Override // java.lang.ThreadLocal
        public final vm.a initialValue() {
            return new vm.a();
        }
    }

    public d() {
        new ConcurrentHashMap();
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f71577c = executorServiceNewCachedThreadPool;
        wm.e eVar = new wm.e();
        eVar.f72229a = null;
        eVar.f72230b = this;
        eVar.f72231c = executorServiceNewCachedThreadPool;
        wm.b bVar = new wm.b(eVar);
        bVar.f72232d = new LinkedBlockingQueue();
        bVar.f72233e = new AtomicBoolean(false);
        wm.c cVar = new wm.c(bVar);
        cVar.f72234d = new LinkedBlockingQueue();
        cVar.f72235e = new AtomicBoolean(false);
        wm.d dVar = new wm.d(cVar);
        dVar.f72236d = new LinkedBlockingQueue();
        dVar.f72237e = dVar.new a(Looper.getMainLooper());
        this.f71578d = dVar;
        this.f71579e = new ConcurrentHashMap<>();
        this.f71580f = new ConcurrentHashMap<>();
        this.f71581g = new zm.a();
        this.f71582h = true;
        this.f71583i = true;
        this.f71584j = true;
        this.f71585k = new a();
    }

    public final void a(Object obj) {
        HashMap map;
        Subscribe subscribe;
        Object obj2 = obj;
        ConcurrentHashMap<Object, Map<String, Collection<b>>> concurrentHashMap = this.f71580f;
        if (concurrentHashMap.contains(obj2)) {
            return;
        }
        zm.a aVar = this.f71581g;
        aVar.getClass();
        Class<?> cls = obj2.getClass();
        WeakHashMap<Class<?>, Collection<zm.a.C1128a>> weakHashMap = aVar.f75501a;
        Collection<zm.a.C1128a> collection = weakHashMap.get(cls);
        if (collection == null) {
            map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            char c12 = 0;
            int i12 = 0;
            while (i12 < length) {
                Method method = declaredMethods[i12];
                if (!method.isBridge() && (subscribe = (Subscribe) method.getAnnotation(Subscribe.class)) != null) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if ((method.getModifiers() & 1) == 0) {
                        throw new IllegalSubscriberException("the binder listener must be public");
                    }
                    if (parameterTypes.length != 1) {
                        throw new IllegalSubscriberException("the binder listener method [" + method + "] signature is not illegal：must be EventStatus method(Object e)");
                    }
                    Class<?> cls2 = parameterTypes[c12];
                    int iThread = subscribe.thread();
                    int iPriority = subscribe.priority();
                    String strFilter = subscribe.filter();
                    int iStatus = subscribe.status();
                    subscribe.group();
                    zm.a.C1128a c1128a = new zm.a.C1128a();
                    c1128a.f75507f = cls2;
                    c1128a.f75503b = iThread;
                    c1128a.f75504c = iPriority;
                    c1128a.f75502a = method;
                    c1128a.f75505d = strFilter;
                    c1128a.f75506e = iStatus;
                    arrayList.add(c1128a);
                    Collection arrayList2 = (Collection) map.get(cls2.getName());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map.put(cls2.getName(), arrayList2);
                    }
                    int iPriority2 = subscribe.priority();
                    int iThread2 = subscribe.thread();
                    String strFilter2 = subscribe.filter();
                    int iStatus2 = subscribe.status();
                    subscribe.group();
                    arrayList2.add(zm.a.a(this, cls2, obj2, method, iPriority2, iThread2, strFilter2, iStatus2));
                }
                i12++;
                c12 = 0;
                obj2 = obj;
            }
            weakHashMap.put(cls, arrayList);
        } else {
            map = new HashMap();
            for (zm.a.C1128a c1128a2 : collection) {
                Collection arrayList3 = (Collection) map.get(c1128a2.f75507f.getName());
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map.put(c1128a2.f75507f.getName(), arrayList3);
                }
                arrayList3.add(zm.a.a(this, c1128a2.f75507f, obj, c1128a2.f75502a, c1128a2.f75504c, c1128a2.f75503b, c1128a2.f75505d, c1128a2.f75506e));
            }
        }
        if (concurrentHashMap.putIfAbsent(obj, map) != null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Collection<? extends b> collection2 = (Collection) entry.getValue();
            ConcurrentHashMap<String, Set<b>> concurrentHashMap2 = this.f71579e;
            Set<b> set = concurrentHashMap2.get(str);
            if (set == null) {
                PriorityBlockingArraySet priorityBlockingArraySet = new PriorityBlockingArraySet(this.f71576b);
                priorityBlockingArraySet.addAll(collection2);
                Set<b> setPutIfAbsent = concurrentHashMap2.putIfAbsent(str, priorityBlockingArraySet);
                if (setPutIfAbsent != null) {
                    setPutIfAbsent.addAll(collection2);
                }
            } else {
                set.addAll(collection2);
            }
        }
    }

    public final void b(b bVar) {
        if (bVar == null || bVar.f71569a != -1 || bVar.f71574f == null) {
            return;
        }
        ConcurrentHashMap<String, Set<b>> concurrentHashMap = this.f71579e;
        String str = bVar.f71570b;
        Set<b> set = concurrentHashMap.get(str);
        bVar.f71569a = this.f71575a.incrementAndGet();
        if (set != null) {
            set.add(bVar);
            return;
        }
        PriorityBlockingArraySet priorityBlockingArraySet = new PriorityBlockingArraySet(this.f71576b);
        priorityBlockingArraySet.add(bVar);
        Set<b> setPutIfAbsent = concurrentHashMap.putIfAbsent(str, priorityBlockingArraySet);
        if (setPutIfAbsent != null) {
            setPutIfAbsent.add(bVar);
        }
    }

    public final void c(Object obj) {
        EventMode eventMode = EventMode.BROADCAST;
        Class<?> cls = obj.getClass();
        xm.a aVar = new xm.a();
        aVar.f73227a = cls.getName();
        aVar.f73228b = obj;
        e(aVar, eventMode);
    }

    public final void d(xm.a aVar) {
        e(aVar, EventMode.BROADCAST);
    }

    public final void e(xm.a aVar, EventMode eventMode) {
        if (!this.f71582h) {
            return;
        }
        SystemClock.elapsedRealtime();
        vm.a aVar2 = this.f71585k.get();
        aVar2.f71568a.offer(aVar);
        while (true) {
            LinkedList linkedList = aVar2.f71568a;
            if (linkedList.isEmpty()) {
                return;
            }
            xm.a aVar3 = (xm.a) linkedList.poll();
            if (aVar3 != null) {
                Set<b> set = this.f71579e.get(aVar3.f73227a);
                boolean z12 = false;
                if (set != null) {
                    for (b bVar : set) {
                        if (bVar.f71573e != 1) {
                            int i12 = dn.b.f51405a;
                            EventStatus eventStatusC = this.f71578d.c(aVar3, bVar);
                            if (eventStatusC == EventStatus.SUCCESS) {
                                z12 = true;
                            }
                            if (eventMode == EventMode.FIRST_ONE && eventStatusC != EventStatus.ABORT) {
                                break;
                            }
                        }
                    }
                }
                if (!z12 && this.f71583i && !(aVar3 instanceof xm.c) && !(aVar3 instanceof xm.b)) {
                    d(new xm.c(aVar3));
                }
            }
        }
    }

    public final void f(Object obj) {
        ConcurrentHashMap<String, Set<b>> concurrentHashMap;
        Set<b> set;
        Map<String, Collection<b>> mapRemove = this.f71580f.remove(obj);
        if (mapRemove == null) {
            return;
        }
        for (Map.Entry<String, Collection<b>> entry : mapRemove.entrySet()) {
            String key = entry.getKey();
            Collection<b> value = entry.getValue();
            if (value != null && (set = (concurrentHashMap = this.f71579e).get(key)) != null) {
                set.removeAll(value);
                if (set.isEmpty()) {
                    concurrentHashMap.remove(key);
                }
            }
        }
    }

    public final void g(b bVar) {
        ConcurrentHashMap<String, Set<b>> concurrentHashMap = this.f71579e;
        Set<b> set = concurrentHashMap.get(bVar.f71570b);
        if (set != null) {
            set.remove(bVar);
            if (set.isEmpty()) {
                concurrentHashMap.remove(bVar.f71570b);
            }
        }
    }
}
