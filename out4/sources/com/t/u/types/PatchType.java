package com.t.u.types;

import com.etao.feimagesearch.model.ModelConstant;
import dr1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum PatchType {
    INSTANTPATCH(0, h.a),
    CPPINLINEPATCH(1, h.b),
    MAIN(2, "main"),
    DYNAMICUPDATE(3, "dynamicupdate"),
    TESTURL(4, "testurl"),
    PRELOAD(5, ModelConstant.KEY_PRELOAD_KEY);

    private String key;
    private int priority;

    PatchType(int i, String str) {
        this.priority = i;
        this.key = str;
    }

    public String getKey() {
        return this.key;
    }

    public int getPriority() {
        return this.priority;
    }
}
