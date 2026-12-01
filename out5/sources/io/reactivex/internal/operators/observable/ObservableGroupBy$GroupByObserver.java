package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    final uu1.q<? super o> downstream;
    final yu1.h<? super T, ? extends K> keySelector;
    io.reactivex.disposables.b upstream;
    final yu1.h<? super T, ? extends V> valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final Map<Object, o<K, V>> groups = new ConcurrentHashMap();

    public ObservableGroupBy$GroupByObserver(uu1.q<? super o> qVar, yu1.h<? super T, ? extends K> hVar, yu1.h<? super T, ? extends V> hVar2, int i, boolean z) {
        this.downstream = qVar;
        this.keySelector = hVar;
        this.valueSelector = hVar2;
        this.bufferSize = i;
        this.delayError = z;
        lazySet(1);
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // uu1.q
    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((o) it.next()).b.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((o) it.next()).b.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // uu1.q
    public void onNext(T t) {
        try {
            K kApply = this.keySelector.apply(t);
            Object obj = kApply != null ? kApply : NULL_KEY;
            o<K, V> oVar = this.groups.get(obj);
            if (oVar == null) {
                if (this.cancelled.get()) {
                    return;
                }
                oVar = new o<>(kApply, new ObservableGroupBy$State(this.bufferSize, this, kApply, this.delayError));
                this.groups.put(obj, oVar);
                getAndIncrement();
                this.downstream.onNext(oVar);
            }
            try {
                V vApply = this.valueSelector.apply(t);
                io.reactivex.internal.functions.a.b(vApply, "The value supplied is null");
                oVar.b.onNext(vApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.upstream.dispose();
                onError(th);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
