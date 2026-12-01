package com.aliexpress.anc.adapter.multitype;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00050\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n"}, d2 = {"T", InitSecurityBridge.BLANK_STRING, "position", "item", "Ljava/lang/Class;", "Lcom/aliexpress/anc/adapter/multitype/c;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
public final class OneToManyEndpoint$withKotlinClassLinker$2 extends Lambda implements p<Integer, Object, Class<? extends c<Object, ?>>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ p<Integer, Object, kotlin.reflect.d<? extends c<Object, ?>>> $classLinker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OneToManyEndpoint$withKotlinClassLinker$2(p<? super Integer, Object, ? extends kotlin.reflect.d<? extends c<Object, ?>>> pVar) {
        super(2);
        this.$classLinker = pVar;
    }

    @NotNull
    public final Class<? extends c<Object, ?>> invoke(int i, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1919335030") ? (Class) iSurgeon.surgeon$dispatch("1919335030", new Object[]{this, Integer.valueOf(i), obj}) : jv1.a.b((kotlin.reflect.d) this.$classLinker.invoke(Integer.valueOf(i), obj));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), obj2);
    }
}
