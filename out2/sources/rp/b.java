package rp;

import android.net.Uri;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.ReactPreInjectServiceImpl;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterRequest;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static InjectFilterResult a(@NotNull ReactPreInjectServiceImpl reactPreInjectServiceImpl, @NotNull View view, @NotNull InjectFilterRequest injectFilterRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "515714186")) {
                return (InjectFilterResult) iSurgeon.surgeon$dispatch("515714186", new Object[]{reactPreInjectServiceImpl, view, injectFilterRequest});
            }
            kotlin.jvm.internal.i.f(view, "view");
            return null;
        }
    }

    void a(@NotNull Uri uri);

    @Nullable
    InjectFilterResult b(@NotNull View view, @NotNull InjectFilterRequest injectFilterRequest);

    void c(@NotNull Uri uri, @NotNull as.g gVar, @NotNull g gVar2);

    int getCacheSize();
}
