package com.taobao.android.abilitykit.mega;

import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.m;
import kotlin.reflect.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/taobao/android/abilitykit/mega/MegaHubBuilder;", "", "DATA", "Lcom/taobao/android/abilitykit/AKIBuilderAbility;", "", "megaName", "megaApi", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "data", "Lcom/taobao/android/abilitykit/AKBaseAbility;", "build", "(Ljava/lang/Object;)Lcom/taobao/android/abilitykit/AKBaseAbility;", "Lcom/taobao/android/abilitykit/mega/MegaWrapper;", "wrapper$delegate", "Lkotlin/e;", "getWrapper", "()Lcom/taobao/android/abilitykit/mega/MegaWrapper;", "wrapper", "Ljava/lang/String;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class MegaHubBuilder<DATA> implements AKIBuilderAbility<DATA> {
    static final /* synthetic */ l[] $$delegatedProperties;
    private final String megaApi;
    private final String megaName;

    /* JADX INFO: renamed from: wrapper$delegate, reason: from kotlin metadata */
    private final e wrapper;

    static {
        m mVar = kotlin.jvm.internal.l.a;
        $$delegatedProperties = new l[]{mVar.property1(new PropertyReference1Impl(mVar.getOrCreateKotlinClass(MegaHubBuilder.class), "wrapper", "getWrapper()Lcom/taobao/android/abilitykit/mega/MegaWrapper;"))};
    }

    public MegaHubBuilder(@NotNull String str, @NotNull String str2) {
        i.g(str, "megaName");
        i.g(str2, "megaApi");
        this.megaName = str;
        this.megaApi = str2;
        this.wrapper = f.b(new a<MegaWrapper>() { // from class: com.taobao.android.abilitykit.mega.MegaHubBuilder$wrapper$2
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MegaWrapper m125invoke() {
                return new MegaWrapper(null, this.this$0.megaName, this.this$0.megaApi);
            }
        });
    }

    private final MegaWrapper getWrapper() {
        e eVar = this.wrapper;
        l lVar = $$delegatedProperties[0];
        return (MegaWrapper) eVar.getValue();
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @NotNull
    public AKBaseAbility<?> build(@Nullable DATA data) {
        return getWrapper();
    }
}
