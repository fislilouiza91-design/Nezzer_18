package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKAbilityErrorResult extends AKAbilityExecuteResult<AKAbilityError> {
    private boolean isInterrupted;

    public AKAbilityErrorResult(AKAbilityError aKAbilityError) {
        super(aKAbilityError);
    }

    @Override // com.taobao.android.abilitykit.AKAbilityExecuteResult
    public boolean hasError() {
        return true;
    }

    @Override // com.taobao.android.abilitykit.AKAbilityExecuteResult
    public boolean isInterrupt() {
        return this.isInterrupted;
    }

    public AKAbilityErrorResult(AKAbilityError aKAbilityError, boolean z12) {
        super(aKAbilityError);
        this.isInterrupted = z12;
    }
}
