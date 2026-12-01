package mn1;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.NullFilterConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.lazada.msg.ui.util.b.a g;
    public final /* synthetic */ a.f h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a.f fVar, h hVar, Handler handler, NullFilterConcurrentHashMap nullFilterConcurrentHashMap, Map map, String str, com.lazada.msg.ui.util.b.a aVar) {
        super(hVar, handler, nullFilterConcurrentHashMap, map, str);
        this.h = fVar;
        this.g = aVar;
    }

    @Override // mn1.l
    public final void b() {
        com.lazada.msg.ui.util.b.a aVar = this.g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927287524")) {
            iSurgeon.surgeon$dispatch("-1927287524", new Object[]{this});
            return;
        }
        try {
            this.h.c.b();
        } finally {
            aVar.b();
        }
    }

    @Override // mn1.l
    public final void c(@NonNull Exception exc) {
        com.lazada.msg.ui.util.b.a aVar = this.g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910281074")) {
            iSurgeon.surgeon$dispatch("-910281074", new Object[]{this, exc});
            return;
        }
        try {
            this.h.c.a(exc);
        } finally {
            aVar.a();
        }
    }

    @Override // mn1.l
    public final void d(HashMap map, HashMap map2) {
        com.lazada.msg.ui.util.b.a aVar = this.g;
        a.f fVar = this.h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303445394")) {
            iSurgeon.surgeon$dispatch("303445394", new Object[]{this, map, map2});
            return;
        }
        try {
            a aVar2 = a.this;
            a aVar3 = a.this;
            aVar2.b.clear();
            aVar3.b.putAll(map);
            aVar3.c.clear();
            aVar3.c.putAll(aVar3.a);
            aVar3.c.putAll(map);
            fVar.c.c(map2);
        } finally {
            aVar.b();
        }
    }
}
