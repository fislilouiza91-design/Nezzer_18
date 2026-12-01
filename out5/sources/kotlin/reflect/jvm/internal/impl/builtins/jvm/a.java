package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import tv1.q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends nw1.f {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f e = kotlin.reflect.jvm.internal.impl.name.f.i("clone");

    @Override // nw1.f
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.t> h() {
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.DECLARATION;
        u0.a aVar = u0.a;
        kotlin.reflect.jvm.internal.impl.name.f fVar = e;
        tv1.a aVar2 = this.b;
        q0 q0VarN0 = q0.N0(aVar2, fVar, kind, aVar);
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarC0 = aVar2.C0();
        EmptyList emptyList = EmptyList.INSTANCE;
        q0VarN0.G0(null, q0VarC0, emptyList, emptyList, emptyList, DescriptorUtilsKt.e(aVar2).e(), Modality.OPEN, kotlin.reflect.jvm.internal.impl.descriptors.p.c);
        return kotlin.collections.q.b(q0VarN0);
    }
}
