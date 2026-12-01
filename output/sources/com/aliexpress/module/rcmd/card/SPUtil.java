package com.aliexpress.module.rcmd.card;

import ab0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.e;
import kotlin.f;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SPUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final SPUtil f35034b = new SPUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f35033a = f.b(new a<c>() { // from class: com.aliexpress.module.rcmd.card.SPUtil$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final c invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-24345587") ? (c) iSurgeon.surgeon$dispatch("-24345587", new Object[]{this}) : new c(com.aidc.immortal.a.f8351a, "channel-sp");
        }
    });

    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129667011")) {
            return (String) iSurgeon.surgeon$dispatch("2129667011", new Object[]{this, str, ""});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return ((c) (InstrumentAPI.support(iSurgeon2, "-55937051") ? iSurgeon2.surgeon$dispatch("-55937051", new Object[]{this}) : f35033a.getValue())).getString(str, "");
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005940892")) {
            iSurgeon.surgeon$dispatch("-1005940892", new Object[]{this, str, str2});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            ((c) (InstrumentAPI.support(iSurgeon2, "-55937051") ? iSurgeon2.surgeon$dispatch("-55937051", new Object[]{this}) : f35033a.getValue())).putString(str, str2);
        }
    }
}
