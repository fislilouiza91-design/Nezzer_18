package com.aliexpress.android.aesearch.recommend.module.home;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "ctx", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Lkotlin/l;", "invoke", "(Landroid/content/Context;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1 extends Lambda implements p<Context, String, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1 INSTANCE = new HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1();

    public HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Context) obj, (String) obj2);
        return l.a;
    }

    public final void invoke(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37960945")) {
            iSurgeon.surgeon$dispatch("-37960945", new Object[]{this, context, str});
            return;
        }
        i.f(context, "ctx");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        Nav.d(context).z(str);
    }
}
