package uu1;

import io.reactivex.BackpressureStrategy;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableZip;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l<T> implements o<T> {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T, R> l<R> a(o<? extends T>[] oVarArr, yu1.h<? super Object[], ? extends R> hVar) {
        int i = e.a;
        io.reactivex.internal.functions.a.c(i, "bufferSize");
        return oVarArr.length == 0 ? io.reactivex.internal.operators.observable.i.a : new ObservableCombineLatest(oVarArr, hVar, i << 1);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    @NonNull
    public static io.reactivex.internal.operators.observable.j d(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "exception is null");
        return new io.reactivex.internal.operators.observable.j(new Functions.f(th));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    @NonNull
    public static io.reactivex.internal.operators.observable.q f(Object obj) {
        io.reactivex.internal.functions.a.b(obj, "item is null");
        return new io.reactivex.internal.operators.observable.q(obj);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static ObservableZip l(o oVar, o oVar2, yu1.c cVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        Functions.a aVar = new Functions.a(cVar);
        int i = e.a;
        o[] oVarArr = {oVar, oVar2};
        io.reactivex.internal.functions.a.c(i, "bufferSize");
        return new ObservableZip(oVarArr, null, aVar, i);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> l<R> b(p<? super T, ? extends R> pVar) {
        io.reactivex.internal.functions.a.b(pVar, "composer is null");
        o<? extends R> oVarApply = pVar.apply(this);
        io.reactivex.internal.functions.a.b(oVarApply, "source is null");
        return oVarApply instanceof l ? (l) oVarApply : new io.reactivex.internal.operators.observable.n(oVarApply);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final io.reactivex.internal.operators.observable.g c(yu1.g gVar) {
        return new io.reactivex.internal.operators.observable.g(this, Functions.d, gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> l<R> e(yu1.h<? super T, ? extends o<? extends R>> hVar) throws Exception {
        int i = e.a;
        io.reactivex.internal.functions.a.c(Integer.MAX_VALUE, "maxConcurrency");
        io.reactivex.internal.functions.a.c(i, "bufferSize");
        if (!(this instanceof av1.e)) {
            return new ObservableFlatMap(this, hVar, i);
        }
        T tCall = ((av1.e) this).call();
        return tCall == null ? io.reactivex.internal.operators.observable.i.a : new ObservableScalarXMap.a(tCall, hVar);
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final ObservableObserveOn g(r rVar) {
        int i = e.a;
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.c(i, "bufferSize");
        return new ObservableObserveOn(this, rVar, i);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final io.reactivex.disposables.b h(yu1.g<? super T> gVar) {
        return i(gVar, Functions.e, Functions.c);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final LambdaObserver i(yu1.g gVar, yu1.g gVar2, yu1.a aVar) {
        Functions.c cVar = Functions.d;
        io.reactivex.internal.functions.a.b(gVar, "onNext is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, cVar);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public abstract void j(q<? super T> qVar);

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final ObservableSubscribeOn k(r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new ObservableSubscribeOn(this, rVar);
    }

    @Override // uu1.o
    @SchedulerSupport(SchedulerSupport.NONE)
    public final void subscribe(q<? super T> qVar) {
        io.reactivex.internal.functions.a.b(qVar, "observer is null");
        try {
            j(qVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            bv1.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
