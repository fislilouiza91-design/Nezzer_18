package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class SwitcherLocalFile$putAll$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Map<String, String> $configMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitcherLocalFile$putAll$1(Map<String, String> map) {
        super(0);
        this.$configMap = map;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m149invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m149invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949202742")) {
            iSurgeon.surgeon$dispatch("949202742", new Object[]{this});
            return;
        }
        c.a();
        for (Map.Entry<String, String> entry : this.$configMap.entrySet()) {
            kotlin.io.d.c(new File(c.b, entry.getKey()), entry.getValue());
        }
    }
}
