package com.aliexpress.adc.sdk.pullrefresh;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$pullRefreshListener$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IPullRefreshLayout {

    public enum ColorScheme {
        LIGHT,
        DARK,
        NORMAL
    }

    public interface a {
        IPullRefreshLayout a(Context context);
    }

    void a(@NonNull ColorScheme colorScheme);

    void b(boolean z12);

    void c(PullRefreshDelegate$pullRefreshListener$2.a aVar);

    ViewGroup getView();

    void setBackgroundColor(int i12);

    void setEnabled(boolean z12);
}
