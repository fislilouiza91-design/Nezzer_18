package androidx.p004work.multiprocess;

import android.content.Context;
import androidx.p004work.Data;
import androidx.p004work.DirectExecutor;
import androidx.p004work.ListenableWorker;
import androidx.p004work.WorkerParameters;
import androidx.p004work.impl.utils.futures.SettableFuture;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v0.b;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Landroidx/work/multiprocess/RemoteCoroutineWorker;", "Landroidx/work/multiprocess/RemoteListenableWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doRemoteWork", "(Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lyj1/a;", "startRemoteWork", "()Lyj1/a;", "Landroidx/work/Data;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "setProgress", "(Landroidx/work/Data;Lkotlin/coroutines/e;)Ljava/lang/Object;", "onStopped", "()V", "Lkotlinx/coroutines/r;", "job", "Lkotlinx/coroutines/r;", "Landroidx/work/impl/utils/futures/SettableFuture;", "future", "Landroidx/work/impl/utils/futures/SettableFuture;", "work-multiprocess_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RemoteCoroutineWorker extends RemoteListenableWorker {

    @NotNull
    private final SettableFuture<ListenableWorker.Result> future;

    @NotNull
    private final r job;

    /* JADX INFO: renamed from: androidx.work.multiprocess.RemoteCoroutineWorker$startRemoteWork$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.work.multiprocess.RemoteCoroutineWorker$startRemoteWork$1", f = "RemoteCoroutineWorker.kt", i = {}, l = {b.MEDIUM_LIMITED_MAX_APP_NUM}, m = "invokeSuspend", n = {}, s = {})
    public static final class C02531 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        int label;

        public C02531(e<? super C02531> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            return RemoteCoroutineWorker.this.new C02531(eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    g.b(obj);
                    RemoteCoroutineWorker remoteCoroutineWorker = RemoteCoroutineWorker.this;
                    this.label = 1;
                    obj = remoteCoroutineWorker.doRemoteWork(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.b(obj);
                }
                RemoteCoroutineWorker.this.future.set((ListenableWorker.Result) obj);
            } catch (Throwable th2) {
                RemoteCoroutineWorker.this.future.setException(th2);
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            return create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteCoroutineWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        i.f(context, "context");
        i.f(workerParameters, "parameters");
        this.job = l1.a();
        SettableFuture<ListenableWorker.Result> settableFutureCreate = SettableFuture.create();
        i.e(settableFutureCreate, "create()");
        this.future = settableFutureCreate;
        settableFutureCreate.addListener(new Runnable() { // from class: androidx.work.multiprocess.RemoteCoroutineWorker.1
            @Override // java.lang.Runnable
            public final void run() {
                if (RemoteCoroutineWorker.this.future.isCancelled()) {
                    RemoteCoroutineWorker.this.job.f((CancellationException) null);
                }
            }
        }, getTaskExecutor().getBackgroundExecutor());
    }

    @Nullable
    public abstract Object doRemoteWork(@NotNull e<? super ListenableWorker.Result> eVar);

    @Override // androidx.p004work.multiprocess.RemoteListenableWorker, androidx.p004work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(true);
    }

    @Nullable
    public final Object setProgress(@NotNull Data data, @NotNull e<? super l> eVar) throws Throwable {
        Object objP;
        final a<Void> progressAsync = setProgressAsync(data);
        i.e(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                objP = progressAsync.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                throw cause;
            }
        } else {
            final j jVar = new j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
            jVar.r();
            progressAsync.addListener(new Runnable() { // from class: androidx.work.multiprocess.RemoteCoroutineWorker$setProgress$$inlined$await$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        jVar.resumeWith(Result.constructor-impl(progressAsync.get()));
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            cause2 = th2;
                        }
                        if (th2 instanceof CancellationException) {
                            jVar.c(cause2);
                        } else {
                            jVar.resumeWith(Result.constructor-impl(g.a(cause2)));
                        }
                    }
                }
            }, DirectExecutor.INSTANCE);
            jVar.t(new kv1.l<Throwable, l>() { // from class: androidx.work.multiprocess.RemoteCoroutineWorker$setProgress$$inlined$await$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return l.a;
                }

                public final void invoke(@Nullable Throwable th2) {
                    progressAsync.cancel(false);
                }
            });
            objP = jVar.p();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : l.a;
    }

    @Override // androidx.p004work.multiprocess.RemoteListenableWorker
    @NotNull
    public a<ListenableWorker.Result> startRemoteWork() {
        ax1.b bVar = q0.a;
        r rVar = this.job;
        bVar.getClass();
        f.a(f0.a(h.a.a.b(rVar, bVar)), (z) null, (CoroutineStart) null, new C02531(null), 3);
        return this.future;
    }
}
