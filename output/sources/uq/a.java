package uq;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.adc.module.embedview.search.AEAdcSearchbarProxy;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    boolean a(@Nullable String str, @Nullable String str2, @NotNull AEAdcSearchbarProxy.a aVar);

    @NotNull
    View b(@Nullable Context context, @NotNull Map<String, ? extends Object> map, @NotNull ViewGroup viewGroup);

    @NotNull
    Bitmap getSnapShot();

    void onAttachedToWebView();

    void onDestroy();

    void onDetachedFromWebView();

    void onParamChanged(@Nullable String[] strArr, @Nullable String[] strArr2);

    void onVisibilityChanged(int i12);
}
