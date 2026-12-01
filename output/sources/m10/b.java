package m10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$gabReader$1;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665438127")) {
            return (String) iSurgeon.surgeon$dispatch("-1665438127", new Object[]{this, num});
        }
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num.intValue() > 99 ? "99+" : num.toString();
    }

    public final boolean b(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457071941")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1457071941", new Object[]{this, num})).booleanValue();
        }
        return num != null && num.intValue() > 0;
    }

    public final boolean c(@NotNull ShoppingCartFloatingModule$onCreate$gabReader$1 shoppingCartFloatingModule$onCreate$gabReader$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637675598")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1637675598", new Object[]{this, shoppingCartFloatingModule$onCreate$gabReader$1})).booleanValue();
        }
        try {
            String strInvoke = shoppingCartFloatingModule$onCreate$gabReader$1.invoke();
            return i.a(strInvoke, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || i.a(strInvoke, "1");
        } catch (Throwable unused) {
        }
    }
}
