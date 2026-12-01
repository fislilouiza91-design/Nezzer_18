package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/content/Context;", "ctx", "Landroid/os/Bundle;", "bundle", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Lkotlin/l;", "invoke", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ProductAHEFloorViewModel$shippingNavigator$1 extends Lambda implements q<Context, Bundle, String, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ProductAHEFloorViewModel$shippingNavigator$1 INSTANCE = new ProductAHEFloorViewModel$shippingNavigator$1();

    public ProductAHEFloorViewModel$shippingNavigator$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Context) obj, (Bundle) obj2, (String) obj3);
        return l.a;
    }

    public final void invoke(@NotNull Context context, @NotNull Bundle bundle, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810507703")) {
            iSurgeon.surgeon$dispatch("-810507703", new Object[]{this, context, bundle, str});
            return;
        }
        kotlin.jvm.internal.i.f(context, "ctx");
        kotlin.jvm.internal.i.f(bundle, "bundle");
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        Nav.d(context).C(bundle).z(str);
    }
}
