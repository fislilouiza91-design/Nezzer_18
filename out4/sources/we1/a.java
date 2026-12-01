package we1;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.service.WalletSchemaBridgeActivity;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: we1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0138a {
        void onResult(int i, @Nullable Map<String, String> map);
    }

    public final void a(@NotNull Context context, @Nullable Map<String, String> map, @NotNull InterfaceC0138a interfaceC0138a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011356500")) {
            iSurgeon.surgeon$dispatch("1011356500", new Object[]{this, context, map, interfaceC0138a});
        } else {
            i.g(context, "context");
            WalletSchemaBridgeActivity.INSTANCE.a(context, map, interfaceC0138a);
        }
    }
}
