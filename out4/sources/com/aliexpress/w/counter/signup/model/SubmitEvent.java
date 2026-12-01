package com.aliexpress.w.counter.signup.model;

import com.facebook.AuthenticationTokenClaims;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import zd1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/w/counter/signup/model/SubmitEvent;", "Lcom/aliexpress/w/counter/signup/model/AsyncRequestEvent;", "", AuthenticationTokenClaims.JSON_KEY_NAME, "Lzd1/a;", "obj", "<init>", "(Ljava/lang/String;Lzd1/a;)V", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SubmitEvent extends AsyncRequestEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitEvent(@NotNull String str, @NotNull a aVar) {
        super(str, aVar);
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        i.f(aVar, "obj");
    }
}
