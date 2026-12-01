package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$vetoable$1\n+ 2 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n1#1,52:1\n61#2,6:53\n*E\n"})
public final class w extends nv1.b<Object> {
    public final /* synthetic */ x b;

    /* JADX WARN: Multi-variable type inference failed */
    public w(Object obj, x xVar) {
        this.b = xVar;
        this.a = obj;
    }

    @Override // nv1.b
    public final void c(kotlin.reflect.l property) {
        kotlin.jvm.internal.i.f(property, "property");
        if (this.b.a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }
}
