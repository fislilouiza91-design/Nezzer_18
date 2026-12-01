package retrofit2;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import okhttp3.e0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class m<ResponseT, ReturnT> extends a0<ReturnT> {
    public final y a;
    public final okhttp3.f.a b;
    public final h<e0, ResponseT> c;

    public static final class a<ResponseT, ReturnT> extends m<ResponseT, ReturnT> {
        public final retrofit2.c<ResponseT, ReturnT> d;

        public a(y yVar, okhttp3.f.a aVar, h<e0, ResponseT> hVar, retrofit2.c<ResponseT, ReturnT> cVar) {
            super(yVar, aVar, hVar);
            this.d = cVar;
        }

        @Override // retrofit2.m
        public final Object c(q qVar, Object[] objArr) {
            return this.d.b(qVar);
        }
    }

    public static final class b<ResponseT> extends m<ResponseT, Object> {
        public final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> d;

        public b(y yVar, okhttp3.f.a aVar, h hVar, retrofit2.c cVar) {
            super(yVar, aVar, hVar);
            this.d = cVar;
        }

        @Override // retrofit2.m
        public final Object c(q qVar, Object[] objArr) {
            final retrofit2.b bVar = (retrofit2.b) this.d.b(qVar);
            kotlin.coroutines.e eVar = (kotlin.coroutines.e) objArr[objArr.length - 1];
            try {
                kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
                jVar.t(new kv1.l<Throwable, kotlin.l>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1
                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                        invoke2(th);
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Throwable th) {
                        bVar.cancel();
                    }
                });
                bVar.s(new o(jVar));
                Object objP = jVar.p();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return objP;
            } catch (Exception e) {
                return KotlinExtensions.a(e, eVar);
            }
        }
    }

    public static final class c<ResponseT> extends m<ResponseT, Object> {
        public final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> d;

        public c(y yVar, okhttp3.f.a aVar, h<e0, ResponseT> hVar, retrofit2.c<ResponseT, retrofit2.b<ResponseT>> cVar) {
            super(yVar, aVar, hVar);
            this.d = cVar;
        }

        @Override // retrofit2.m
        public final Object c(q qVar, Object[] objArr) {
            final retrofit2.b bVar = (retrofit2.b) this.d.b(qVar);
            kotlin.coroutines.e eVar = (kotlin.coroutines.e) objArr[objArr.length - 1];
            try {
                kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
                jVar.t(new kv1.l<Throwable, kotlin.l>() { // from class: retrofit2.KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1
                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                        invoke2(th);
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Throwable th) {
                        bVar.cancel();
                    }
                });
                bVar.s(new p(jVar));
                Object objP = jVar.p();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return objP;
            } catch (Exception e) {
                return KotlinExtensions.a(e, eVar);
            }
        }
    }

    public m(y yVar, okhttp3.f.a aVar, h<e0, ResponseT> hVar) {
        this.a = yVar;
        this.b = aVar;
        this.c = hVar;
    }

    @Override // retrofit2.a0
    @javax.annotation.Nullable
    public final ReturnT a(Object[] objArr) {
        return (ReturnT) c(new q(this.a, objArr, this.b, this.c), objArr);
    }

    @javax.annotation.Nullable
    public abstract Object c(q qVar, Object[] objArr);
}
