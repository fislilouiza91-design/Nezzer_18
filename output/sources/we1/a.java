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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72008a = new a();

    /* JADX INFO: renamed from: we1.a$a, reason: collision with other inner class name */
    public interface InterfaceC1036a {
        void onResult(int i12, @Nullable Map<String, String> map);
    }

    public final void a(@NotNull Context context, @Nullable Map<String, String> map, @NotNull InterfaceC1036a interfaceC1036a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011356500")) {
            iSurgeon.surgeon$dispatch("1011356500", new Object[]{this, context, map, interfaceC1036a});
        } else {
            i.g(context, "context");
            WalletSchemaBridgeActivity.INSTANCE.a(context, map, interfaceC1036a);
        }
    }
}
