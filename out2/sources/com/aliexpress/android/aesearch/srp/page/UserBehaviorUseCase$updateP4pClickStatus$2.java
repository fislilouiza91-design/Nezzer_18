package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/page/UserBehaviorUseCase$b;", "it", "invoke", "(Lcom/aliexpress/android/aesearch/srp/page/UserBehaviorUseCase$b;)Lcom/aliexpress/android/aesearch/srp/page/UserBehaviorUseCase$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class UserBehaviorUseCase$updateP4pClickStatus$2 extends Lambda implements l<UserBehaviorUseCase.b, UserBehaviorUseCase.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final UserBehaviorUseCase$updateP4pClickStatus$2 INSTANCE = new UserBehaviorUseCase$updateP4pClickStatus$2();

    public UserBehaviorUseCase$updateP4pClickStatus$2() {
        super(1);
    }

    @NotNull
    public final UserBehaviorUseCase.b invoke(@NotNull UserBehaviorUseCase.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855251385")) {
            return (UserBehaviorUseCase.b) iSurgeon.surgeon$dispatch("-855251385", new Object[]{this, bVar});
        }
        kotlin.jvm.internal.i.f(bVar, "it");
        return UserBehaviorUseCase.b.a(bVar);
    }
}
