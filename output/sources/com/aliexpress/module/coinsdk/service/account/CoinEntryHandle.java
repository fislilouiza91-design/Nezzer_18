package com.aliexpress.module.coinsdk.service.account;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface CoinEntryHandle {
    void dispose();

    @Nullable
    View getView();

    void refreshOnAssetChanged();

    void setRedDotEnabled(boolean z12);

    void syncOnPageEnter();

    void updateBackgroundColor(@ColorInt int i12);

    void updateIconUrl(@Nullable String str);

    void updatePillHeight(int i12);
}
