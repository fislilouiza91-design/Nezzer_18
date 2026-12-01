package com.aliexpress.w.counter.signup.model;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import eg0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/counter/signup/model/StateEvent;", "Leg0/a;", "Lzd1/a;", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "obj", "<init>", "(Ljava/lang/String;Lzd1/a;)V", "Companion", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StateEvent extends a<zd1.a> {

    @NotNull
    public static final String LOADING = "LOADING";

    @NotNull
    public static final String NORMAL = "NORMAL";

    @NotNull
    public static final String QUIT = "QUIT";

    @NotNull
    public static final String SWITCH = "SWITCH";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateEvent(@NotNull String str, @Nullable zd1.a aVar) {
        super(str, aVar);
        i.f(str, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
    }

    public /* synthetic */ StateEvent(String str, zd1.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : aVar);
    }
}
