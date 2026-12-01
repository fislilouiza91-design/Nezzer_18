package as;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import androidx.annotation.MainThread;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g extends i, cs.b {
    void addJsBridge(@NotNull Object obj, @NotNull String str);

    boolean canGoBack();

    void destroy();

    @MainThread
    void evaluateJavaScript(@Nullable String str);

    @MainThread
    void evaluateJavaScript(@Nullable String str, @Nullable ValueCallback<String> valueCallback);

    @Nullable
    String getInjectJS();

    @Nullable
    vp.f getJSBridge();

    @Nullable
    String getUrl();

    @Nullable
    String getUserAgentString();

    @NotNull
    View getView();

    void goBack();

    void injectJsEarly(@Nullable String str);

    void loadDataWithBaseURL(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5);

    void loadUrl(@Nullable String str, @Nullable Map<String, String> map);

    void onActivityResult(int i12, int i13, @Nullable Intent intent);

    void onConfigurationChange(@Nullable Configuration configuration);

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onVisibilityChange(boolean z12);

    void preloadInject(@Nullable String str, @Nullable com.aliexpress.adc.monitor.g gVar);

    void reload();

    void setAttached(boolean z12);

    void setContext(@NotNull Context context);

    void setDownloadListener(@Nullable DownloadListener downloadListener);

    void setOnScrollChangeListener(@Nullable l lVar);
}
