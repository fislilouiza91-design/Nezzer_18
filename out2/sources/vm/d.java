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
    public final AtomicLong a = new AtomicLong();
    public final c b = new c();
    public final ExecutorService c;
    public final wm.d d;
    public final ConcurrentHashMap<String, Set<b>> e;
    public final ConcurrentHashMap<Object, Map<String, Collection<b>>> f;
    public final zm.a g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final a k;

    public class a extends ThreadLocal<vm.a> {
        @Override // java.lang.ThreadLocal
        public final vm.a initialValue() {
            return new vm.a();
        }
    }

    public d() {
        new ConcurrentHashMap();
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.c = executorServiceNewCachedThreadPool;
        wm.e eVar = new wm.e();
        eVar.a = null;
        eVar.b = this;
        eVar.c = executorServiceNewCachedThreadPool;
        wm.b bVar = new wm.b(eVar);
        bVar.d = new LinkedBlockingQueue();
        bVar.e = new AtomicBoolean(false);
        wm.c cVar = new wm.c(bVar);
        cVar.d = new LinkedBlockingQueue();
        cVar.e = new AtomicBoolean(false);
        wm.d dVar = new wm.d(cVar);
        dVar.d = new LinkedBlockingQueue();
        dVar.e = dVar.new a(Looper.getMainLooper());
        this.d = dVar;
        this.e = new ConcurrentHashMap<>();
        this.f = new ConcurrentHashMap<>();
        this.g = new zm.a();
        this.h = true;
        this.i = true;
        this.j = true;
        this.k = new a();
    }

    public final void a(Object obj) {
        HashMap map;
        Subscribe subscribe;
        Object obj2 = obj;
        ConcurrentHashMap<Object, Map<String, Collection<b>>> concurrentHashMap = this.f;
        if (concurrentHashMap.contains(obj2)) {
            return;
        }
        zm.a aVar = this.g;
        aVar.getClass();
        Class<?> cls = obj2.getClass();
        WeakHashMap<Class<?>, Collection<zm.a.C0252a>> weakHashMap = aVar.a;
        Collection<zm.a.C0252a> collection = weakHashMap.get(cls);
        if (collection == null) {
            map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            char c = 0;
            int i = 0;
            while (i < length) {
                Method method = declaredMethods[i];
                if (!method.isBridge() && (subscribe = (Subscribe) method.getAnnotation(Subscribe.class)) != null) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if ((method.getModifiers() & 1) == 0) {
                        throw new IllegalSubscriberException("the binder listener must be public");
                    }
                    if (parameterTypes.length != 1) {
                        throw new IllegalSubscriberException("the binder listener method [" + method + "] signature is not illegal：must be EventStatus method(Object e)");
                    }
                    Class<?> cls2 = parameterTypes[c];
                    int iThread = subscribe.thread();
                    int iPriority = subscribe.priority();
                    String strFilter = subscribe.filter();
                    int iStatus = subscribe.status();
                    subscribe.group();
                    zm.a.C0252a c0252a = new zm.a.C0252a();
                    c0252a.f = cls2;
                    c0252a.b = iThread;
                    c0252a.c = iPriority;
                    c0252a.a = method;
                    c0252a.d = strFilter;
                    c0252a.e = iStatus;
                    arrayList.add(c0252a);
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
                i++;
                c = 0;
                obj2 = obj;
            }
            weakHashMap.put(cls, arrayList);
        } else {
            map = new HashMap();
            for (zm.a.C0252a c0252a2 : collection) {
                Collection arrayList3 = (Collection) map.get(c0252a2.f.getName());
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map.put(c0252a2.f.getName(), arrayList3);
                }
                arrayList3.add(zm.a.a(this, c0252a2.f, obj, c0252a2.a, c0252a2.c, c0252a2.b, c0252a2.d, c0252a2.e));
            }
        }
        if (concurrentHashMap.putIfAbsent(obj, map) != null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Collection<? extends b> collection2 = (Collection) entry.getValue();
            ConcurrentHashMap<String, Set<b>> concurrentHashMap2 = this.e;
            Set<b> set = concurrentHashMap2.get(str);
            if (set == null) {
                PriorityBlockingArraySet priorityBlockingArraySet = new PriorityBlockingArraySet(this.b);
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
        if (bVar == null || bVar.a != -1 || bVar.f == null) {
            return;
        }
        ConcurrentHashMap<String, Set<b>> concurrentHashMap = this.e;
        String str = bVar.b;
        Set<b> set = concurrentHashMap.get(str);
        bVar.a = this.a.incrementAndGet();
        if (set != null) {
            set.add(bVar);
            return;
        }
        PriorityBlockingArraySet priorityBlockingArraySet = new PriorityBlockingArraySet(this.b);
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
        aVar.a = cls.getName();
        aVar.b = obj;
        e(aVar, eventMode);
    }

    public final void d(xm.a aVar) {
        e(aVar, EventMode.BROADCAST);
    }

    public final void e(xm.a aVar, EventMode eventMode) {
        if (!this.h) {
            return;
        }
        SystemClock.elapsedRealtime();
        vm.a aVar2 = this.k.get();
        aVar2.a.offer(aVar);
        while (true) {
            LinkedList linkedList = aVar2.a;
            if (linkedList.isEmpty()) {
                return;
            }
            xm.a aVar3 = (xm.a) linkedList.poll();
            if (aVar3 != null) {
                Set<b> set = this.e.get(aVar3.a);
                boolean z = false;
                if (set != null) {
                    for (b bVar : set) {
                        if (bVar.e != 1) {
                            int i = dn.b.a;
                            EventStatus eventStatusC = this.d.c(aVar3, bVar);
                            if (eventStatusC == EventStatus.SUCCESS) {
                                z = true;
                            }
                            if (eventMode == EventMode.FIRST_ONE && eventStatusC != EventStatus.ABORT) {
                                break;
                            }
                        }
                    }
                }
                if (!z && this.i && !(aVar3 instanceof xm.c) && !(aVar3 instanceof xm.b)) {
                    d(new xm.c(aVar3));
                }
            }
        }
    }

    public final void f(Object obj) {
        ConcurrentHashMap<String, Set<b>> concurrentHashMap;
        Set<b> set;
        Map<String, Collection<b>> mapRemove = this.f.remove(obj);
        if (mapRemove == null) {
            return;
        }
        for (Map.Entry<String, Collection<b>> entry : mapRemove.entrySet()) {
            String key = entry.getKey();
            Collection<b> value = entry.getValue();
            if (value != null && (set = (concurrentHashMap = this.e).get(key)) != null) {
                set.removeAll(value);
                if (set.isEmpty()) {
                    concurrentHashMap.remove(key);
                }
            }
        }
    }

    public final void g(b bVar) {
        ConcurrentHashMap<String, Set<b>> concurrentHashMap = this.e;
        Set<b> set = concurrentHashMap.get(bVar.b);
        if (set != null) {
            set.remove(bVar);
            if (set.isEmpty()) {
                concurrentHashMap.remove(bVar.b);
            }
        }
    }
}
