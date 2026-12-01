package com.alibaba.arch;

import androidx.p002lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"ResultType", "RequestType", "Lcom/alibaba/arch/c;", "response", "Lkotlin/l;", "invoke", "(Lcom/alibaba/arch/c;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class NetworkBoundResource$fetchFromNetwork$2 extends Lambda implements l<c<Object>, kotlin.l> {
    final /* synthetic */ LiveData $apiResponse;
    final /* synthetic */ LiveData $dbSource;
    final /* synthetic */ g this$0;

    /* JADX INFO: renamed from: com.alibaba.arch.NetworkBoundResource$fetchFromNetwork$2$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"ResultType", "RequestType", "newData", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass3 extends Lambda implements l<Object, kotlin.l> {
        final /* synthetic */ c $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar) {
            super(1);
            this.$response = cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m198invoke(obj);
            return kotlin.l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m198invoke(@Nullable Object obj) {
            NetworkBoundResource$fetchFromNetwork$2.this.getClass();
            b bVar = (b) this.$response;
            String str = bVar.f9317b;
            Exception exc = bVar.f9318c;
            h hVar = h.f9324d;
            h.a.a(str, exc);
            throw null;
        }
    }

    public static final class a implements Runnable {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkBoundResource$fetchFromNetwork$2(g gVar, LiveData liveData, LiveData liveData2) {
        super(1);
        this.$apiResponse = liveData;
        this.$dbSource = liveData2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((c<Object>) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable c<Object> cVar) {
        throw null;
    }
}
