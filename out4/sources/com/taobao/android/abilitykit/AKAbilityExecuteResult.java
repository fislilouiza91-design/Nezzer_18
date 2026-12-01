package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKAbilityExecuteResult<T> {
    private final T result;

    public AKAbilityExecuteResult(T t) {
        this.result = t;
    }

    public T getResult() {
        return this.result;
    }

    public boolean hasError() {
        return false;
    }

    public boolean isInterrupt() {
        return false;
    }
}
