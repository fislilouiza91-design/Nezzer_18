package com.google.firebase.messaging;

import androidx.annotation.GuardedBy;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class RequestDeduplicator {
    private final Executor executor;

    @GuardedBy("this")
    private final Map<String, xi1.g<String>> getTokenRequests = new androidx.collection.a();

    public interface GetTokenRequest {
        xi1.g<String> start();
    }

    public RequestDeduplicator(Executor executor) {
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xi1.g lambda$getOrStartGetTokenRequest$0(String str, xi1.g gVar) throws Exception {
        synchronized (this) {
            this.getTokenRequests.remove(str);
        }
        return gVar;
    }

    public synchronized xi1.g<String> getOrStartGetTokenRequest(final String str, GetTokenRequest getTokenRequest) {
        xi1.g<String> gVar = this.getTokenRequests.get(str);
        if (gVar != null) {
            return gVar;
        }
        xi1.g gVarI = getTokenRequest.start().i(this.executor, new xi1.a() { // from class: com.google.firebase.messaging.w
            @Override // xi1.a
            public final Object a(xi1.g gVar2) {
                return this.f46599a.lambda$getOrStartGetTokenRequest$0(str, gVar2);
            }
        });
        this.getTokenRequests.put(str, (xi1.g<String>) gVarI);
        return gVarI;
    }
}
