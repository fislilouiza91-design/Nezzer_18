package com.aliexpress.adc.ssr.debug;

import com.ahe.android.hybridengine.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DebugCollector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final boolean e = j.a.f();
    public boolean a;
    public boolean b;

    @Nullable
    public Map<String, ? extends List<String>> c;

    @NotNull
    public final e d = f.b(new a<ByteArrayOutputStream>() { // from class: com.aliexpress.adc.ssr.debug.DebugCollector$byteArrayOutputStream$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ByteArrayOutputStream m42invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-906766115") ? (ByteArrayOutputStream) iSurgeon.surgeon$dispatch("-906766115", new Object[]{this}) : new ByteArrayOutputStream();
        }
    });

    public final void a() {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112956487")) {
            iSurgeon.surgeon$dispatch("1112956487", new Object[]{this});
            return;
        }
        if (e && !this.b) {
            this.b = true;
            if (!this.a || (aVarA = q.a("invalid data")) == null || (aVarA2 = aVarA.a(JSON.toJSONString(this.c), "header")) == null || (aVarC = aVarA2.c()) == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            l.a aVarA3 = aVarC.a((InstrumentAPI.support(iSurgeon2, "2110843701") ? (ByteArrayOutputStream) iSurgeon2.surgeon$dispatch("2110843701", new Object[]{this}) : (ByteArrayOutputStream) this.d.getValue()).toString(StandardCharsets.UTF_8.name()), "content");
            if (aVarA3 != null) {
                aVarA3.d();
            }
        }
    }

    public final void b(@Nullable byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406626355")) {
            iSurgeon.surgeon$dispatch("406626355", new Object[]{this, bArr});
        } else if (e && bArr != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "2110843701") ? (ByteArrayOutputStream) iSurgeon2.surgeon$dispatch("2110843701", new Object[]{this}) : (ByteArrayOutputStream) this.d.getValue()).write(bArr);
        }
    }

    public final void c(int i, @Nullable Map<String, List<String>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253531098")) {
            iSurgeon.surgeon$dispatch("253531098", new Object[]{this, Integer.valueOf(i), map});
        } else if (i != 200) {
            this.a = true;
            this.c = map;
        }
    }
}
