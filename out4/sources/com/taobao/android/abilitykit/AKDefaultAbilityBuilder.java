package com.taobao.android.abilitykit;

import com.taobao.android.abilitykit.AKBaseAbility;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/taobao/android/abilitykit/AKDefaultAbilityBuilder;", "T", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/AKIBuilderAbility;", "abilityClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "build", "data", "(Lcom/taobao/android/abilitykit/AKBaseAbility;)Lcom/taobao/android/abilitykit/AKBaseAbility;", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class AKDefaultAbilityBuilder<T extends AKBaseAbility<?>> implements AKIBuilderAbility<T> {
    private final Class<T> abilityClass;

    public AKDefaultAbilityBuilder(@NotNull Class<T> cls) {
        i.g(cls, "abilityClass");
        this.abilityClass = cls;
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @Nullable
    public AKBaseAbility<?> build(@Nullable T data) {
        try {
            return this.abilityClass.newInstance();
        } catch (Exception unused) {
            return null;
        }
    }
}
