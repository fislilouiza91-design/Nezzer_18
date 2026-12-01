package androidx.fragment.app;

import androidx.p002lifecycle.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/v0;", "VM", "Li2/a;", "invoke", "()Li2/a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
public final class FragmentViewModelLazyKt$viewModels$7 extends Lambda implements kv1.a<i2.a> {
    final /* synthetic */ kv1.a<i2.a> $extrasProducer;
    final /* synthetic */ kotlin.e<f1> $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$7(kv1.a<? extends i2.a> aVar, kotlin.e<? extends f1> eVar) {
        super(0);
        this.$extrasProducer = aVar;
        this.$owner$delegate = eVar;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final i2.a m75invoke() {
        i2.a aVar;
        kv1.a<i2.a> aVar2 = this.$extrasProducer;
        if (aVar2 != null && (aVar = (i2.a) aVar2.invoke()) != null) {
            return aVar;
        }
        f1 f1Var = (f1) this.$owner$delegate.getValue();
        androidx.p002lifecycle.o oVar = f1Var instanceof androidx.p002lifecycle.o ? (androidx.p002lifecycle.o) f1Var : null;
        return oVar != null ? oVar.getDefaultViewModelCreationExtras() : i2.a.C0134a.f13862b;
    }
}
