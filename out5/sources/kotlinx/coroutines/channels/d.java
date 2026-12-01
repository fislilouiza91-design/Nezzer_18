package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,41:1\n706#2,2:42\n706#2,2:44\n706#2,2:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n21#1:42,2\n26#1:44,2\n32#1:46,2\n*E\n"})
public class d<E> extends kotlinx.coroutines.a<kotlin.l> implements c<E> {

    @NotNull
    public final BufferedChannel d;

    public d(@NotNull kotlin.coroutines.h hVar, @NotNull BufferedChannel bufferedChannel) {
        super(hVar, true);
        this.d = bufferedChannel;
    }

    @Override // kotlinx.coroutines.channels.p
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) throws Throwable {
        BufferedChannel bufferedChannel = this.d;
        bufferedChannel.getClass();
        Object objH = BufferedChannel.H(bufferedChannel, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objH;
    }

    @Override // kotlinx.coroutines.channels.q
    public final void b(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.d.b(lVar);
    }

    @Override // kotlinx.coroutines.channels.q
    @NotNull
    public Object d(E e) {
        return this.d.d(e);
    }

    @Override // kotlinx.coroutines.n1, kotlinx.coroutines.i1, kotlinx.coroutines.channels.p
    public final void f(@Nullable CancellationException cancellationException) {
        if (f0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(D(), null, this);
        }
        x(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final e<E> iterator() {
        BufferedChannel bufferedChannel = this.d;
        bufferedChannel.getClass();
        return new BufferedChannel.a();
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final kotlinx.coroutines.selects.e j() {
        return this.d.j();
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final kotlinx.coroutines.selects.e l() {
        return this.d.l();
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final Object m() {
        return this.d.m();
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean o(@Nullable Throwable th) {
        return this.d.q(false, th);
    }

    @Override // kotlinx.coroutines.channels.q
    @Nullable
    public Object p(E e, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        return this.d.p(e, eVar);
    }

    @Override // kotlinx.coroutines.n1
    public final void x(@NotNull CancellationException cancellationException) {
        this.d.n(cancellationException);
        w(cancellationException);
    }
}
