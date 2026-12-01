package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKAbilityExecuteResult<T> {
    private final T result;

    public AKAbilityExecuteResult(T t7) {
        this.result = t7;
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
