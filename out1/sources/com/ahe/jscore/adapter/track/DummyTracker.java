package com.ahe.jscore.adapter.track;

import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fJ5\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ahe/jscore/adapter/track/DummyTracker;", "Lcom/ahe/jscore/adapter/track/ITrackAdapter;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "pageName", "eventName", "spm", CodeInputView.EMPTY_TEXT, "args", "Lkotlin/l;", "exposure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "click", "customEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DummyTracker implements ITrackAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.jscore.adapter.track.ITrackAdapter
    public void click(@NotNull String pageName, @NotNull String eventName, @Nullable String spm, @Nullable Map<String, String> args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111800434")) {
            iSurgeon.surgeon$dispatch("-1111800434", new Object[]{this, pageName, eventName, spm, args});
            return;
        }
        i.f(pageName, "pageName");
        i.f(eventName, "eventName");
        StringBuilder sb2 = new StringBuilder("click: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, pageName, ", ", eventName, ", ");
        sb2.append((Object) spm);
        sb2.append(", ");
        sb2.append(args);
        LogUtil.i("DummyTracker", sb2.toString());
    }

    @Override // com.ahe.jscore.adapter.track.ITrackAdapter
    public void customEvent(@NotNull String pageName, @NotNull String eventName, @Nullable Map<String, String> args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327985081")) {
            iSurgeon.surgeon$dispatch("1327985081", new Object[]{this, pageName, eventName, args});
            return;
        }
        i.f(pageName, "pageName");
        i.f(eventName, "eventName");
        StringBuilder sb2 = new StringBuilder("customEvent: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, pageName, ", ", eventName, ", ");
        sb2.append(args);
        LogUtil.i("DummyTracker", sb2.toString());
    }

    @Override // com.ahe.jscore.adapter.track.ITrackAdapter
    public void exposure(@NotNull String pageName, @NotNull String eventName, @Nullable String spm, @Nullable Map<String, String> args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134258523")) {
            iSurgeon.surgeon$dispatch("-134258523", new Object[]{this, pageName, eventName, spm, args});
            return;
        }
        i.f(pageName, "pageName");
        i.f(eventName, "eventName");
        StringBuilder sb2 = new StringBuilder("exposure: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, pageName, ", ", eventName, ", ");
        sb2.append((Object) spm);
        sb2.append(", ");
        sb2.append(args);
        LogUtil.i("DummyTracker", sb2.toString());
    }
}
