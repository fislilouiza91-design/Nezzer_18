package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "ctx", "", "url", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Landroid/content/Context;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class EmptyCartAHEFloorUseCase$navigator$1 extends Lambda implements kv1.p<Context, String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final EmptyCartAHEFloorUseCase$navigator$1 INSTANCE = new EmptyCartAHEFloorUseCase$navigator$1();

    public EmptyCartAHEFloorUseCase$navigator$1() {
        super(2);
    }

    @Override // kv1.p
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Context context, String str) {
        invoke2(context, str);
        return kotlin.l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Context ctx, @NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901672301")) {
            iSurgeon.surgeon$dispatch("901672301", new Object[]{this, ctx, url});
            return;
        }
        kotlin.jvm.internal.i.f(ctx, "ctx");
        kotlin.jvm.internal.i.f(url, "url");
        Nav.d(ctx).z(url);
    }
}
