package com.alibaba.snsauth.user.klarna;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    void handleActivityResult(@Nullable Intent intent, @Nullable SnsAuthErrorInfo snsAuthErrorInfo);

    void initApplication(@NotNull Context context);

    void logout();

    void snsAuthLogin(@Nullable Activity activity, @Nullable im.a aVar);
}
