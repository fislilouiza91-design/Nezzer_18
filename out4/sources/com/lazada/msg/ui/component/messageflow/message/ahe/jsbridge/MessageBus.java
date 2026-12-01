package com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nMessageBus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageBus.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/jsbridge/MessageBus\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class MessageBus {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final e<MessageBus> c = f.b(new kv1.a<MessageBus>() { // from class: com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge.MessageBus$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final MessageBus m69invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-204879039") ? (MessageBus) iSurgeon.surgeon$dispatch("-204879039", new Object[]{this}) : new MessageBus();
        }
    });

    @Nullable
    public androidx.collection.f<String, String> a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final MessageBus a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1291413495") ? (MessageBus) iSurgeon.surgeon$dispatch("1291413495", new Object[]{this}) : (MessageBus) MessageBus.c.getValue();
        }
    }

    @NotNull
    public static final MessageBus c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1585652881") ? (MessageBus) iSurgeon.surgeon$dispatch("-1585652881", new Object[0]) : b.a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867875454")) {
            iSurgeon.surgeon$dispatch("1867875454", new Object[]{this});
            return;
        }
        androidx.collection.f<String, String> fVar = this.a;
        if (fVar != null) {
            fVar.evictAll();
        }
        this.a = null;
    }

    @Nullable
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556847583")) {
            return (String) iSurgeon.surgeon$dispatch("1556847583", new Object[]{this, str});
        }
        androidx.collection.f<String, String> fVar = this.a;
        if (fVar != null) {
            return (String) fVar.get(str);
        }
        return null;
    }

    public final void d(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599109981")) {
            iSurgeon.surgeon$dispatch("599109981", new Object[]{this, str, str2});
            return;
        }
        androidx.collection.f<String, String> fVar = this.a;
        if (fVar == null) {
            fVar = new androidx.collection.f<>(6);
            this.a = fVar;
        }
        if (str2 != null) {
            fVar.put(str, str2);
        } else {
            fVar.remove(str);
        }
    }
}
