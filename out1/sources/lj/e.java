package lj;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAEVerifyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEVerifyHelper.kt\ncom/alibaba/global/aeverify/AEVerifyHelper$initPerhaps$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627031004")) {
            iSurgeon.surgeon$dispatch("-627031004", new Object[]{this, context, str, null, bundle});
            return;
        }
        i.f(context, "context");
        i.f(str, "url");
        Nav navD = Nav.d(context);
        navD.C(bundle);
        navD.z(str);
    }
}
