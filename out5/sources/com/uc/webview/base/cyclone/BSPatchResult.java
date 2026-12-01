package com.uc.webview.base.cyclone;

import com.uc.webview.base.cyclone.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class BSPatchResult {
    public int ec;
    public int oldDecTime;
    public int patchDecTime;
    public int patchTime;
    public int res;

    public BSPatchResult() {
    }

    public boolean success() {
        return this.res == 0;
    }

    public String toString() {
        return "res: " + this.res + ", ec: " + this.ec;
    }

    public BSPatchResult(int i) {
        this.res = i;
    }

    public BSPatchResult(int[] iArr) {
        if (iArr != null && iArr.length == 5) {
            this.res = iArr[0];
            this.ec = iArr[1];
            this.oldDecTime = iArr[2];
            this.patchDecTime = iArr[3];
            this.patchTime = iArr[4];
            return;
        }
        this.res = Errno.Call_Jni_Patch_Failed;
    }
}
