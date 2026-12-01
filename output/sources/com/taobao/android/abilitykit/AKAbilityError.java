package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKAbilityError {
    private int ErrorId;
    private String errorMsg;

    public AKAbilityError(int i12, String str) {
        this.ErrorId = i12;
        this.errorMsg = str;
    }

    public int getErrorId() {
        return this.ErrorId;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorId(int i12) {
        this.ErrorId = i12;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
