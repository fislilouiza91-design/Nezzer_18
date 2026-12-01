package bs;

import android.content.Context;
import android.taobao.windvane.webview.g;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b extends g {
    @NotNull
    c getPreRenderInfo();

    void setCallback(@NotNull PreRenderCallback preRenderCallback);

    void setIsPreRender(boolean z);

    void setOuterContext(@NotNull Context context);

    void setRealUrl(@Nullable String str);
}
