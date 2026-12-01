package com.taobao.android.abilitykit.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/taobao/android/abilitykit/utils/AKConst;", "", "()V", "DEFAULT_BIZ_ID", "", "DEFAULT_NAMESPACE", "KEY_IS_MAIN", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class AKConst {

    @NotNull
    public static final String DEFAULT_BIZ_ID = "AbilityKit";

    @NotNull
    public static final String DEFAULT_NAMESPACE = "AbilityKit";
    public static final AKConst INSTANCE = new AKConst();

    @NotNull
    public static final String KEY_IS_MAIN = "isMainThread";

    private AKConst() {
    }
}
