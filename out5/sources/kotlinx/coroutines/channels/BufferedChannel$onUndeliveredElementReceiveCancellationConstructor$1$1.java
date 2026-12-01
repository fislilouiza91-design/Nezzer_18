package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u0010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"E", "Lkotlinx/coroutines/selects/i;", "select", "", "<anonymous parameter 1>", "element", "Lkotlin/Function1;", "", "Lkotlin/l;", "invoke", "(Lkotlinx/coroutines/selects/i;Ljava/lang/Object;Ljava/lang/Object;)Lkv1/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1 extends Lambda implements kv1.q<kotlinx.coroutines.selects.i<?>, Object, Object, kv1.l<? super Throwable, ? extends kotlin.l>> {
    final /* synthetic */ BufferedChannel<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1(BufferedChannel<Object> bufferedChannel) {
        super(3);
        this.this$0 = bufferedChannel;
    }

    @Override // kv1.q
    @NotNull
    public final kv1.l<Throwable, kotlin.l> invoke(@NotNull final kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj, @Nullable final Object obj2) {
        final BufferedChannel<Object> bufferedChannel = this.this$0;
        return new kv1.l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                invoke2(th);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable th) {
                Object obj3 = obj2;
                if (obj3 != b.l) {
                    bufferedChannel.getClass();
                    v.a(null, obj3, iVar.getContext());
                }
            }
        };
    }
}
