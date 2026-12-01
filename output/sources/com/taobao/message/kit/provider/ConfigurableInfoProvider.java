package com.taobao.message.kit.provider;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ConfigurableInfoProvider {
    String getConfig(String str, String str2);

    String getOrangeConfig(String str, String str2);

    String getOrangeConfig(String str, String str2, String str3);

    String getOrangeSpConfig(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4);

    boolean isBurnableEnabled();

    boolean isCMDMessageEnabled();

    boolean isDowngrade();
}
