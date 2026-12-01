package com.uc.webview.base.cyclone;

import com.uc.webview.base.cyclone.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BSPatch {
    @Api
    public static BSPatchResult patch(String str, String str2, String str3, String str4) {
        return patch(str, null, str2, str3, str4, null);
    }

    private static native int[] patchImpl(String str, String str2, String str3, String str4, String str5, String str6);

    @Api
    public static BSPatchResult patch(String str, String str2, String str3, String str4, String str5, String str6) {
        int i12 = Cyclone.sLibLoadResult;
        return i12 != -1000 ? new BSPatchResult(i12) : new BSPatchResult(patchImpl(str, str2, str3, str4, str5, str6));
    }
}
