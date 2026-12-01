package com.taobao.wireless.security.sdk.pkgvaliditycheck;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "misc")
@Deprecated
public interface IPkgValidityCheckComponent extends IComponent {
    public static final int VALID_TYPE_PACKAGE = 0;
    public static final int VALID_TYPE_PATCH = 1;

    int checkEnvAndFiles(String... strArr);

    boolean generateValidPackage(String str, String str2, String str3);

    String getDexHash(String str, String str2, int i12);

    boolean isPackageValid(String str);

    boolean isPackageValidEx(String str, String str2, int i12);
}
