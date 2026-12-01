package com.alibaba.global.payment.cards;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AuthCardPollingResultFragment2$urlString$1 extends Lambda implements l<Map.Entry<? extends String, ? extends String>, CharSequence> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AuthCardPollingResultFragment2$urlString$1 INSTANCE = new AuthCardPollingResultFragment2$urlString$1();

    public AuthCardPollingResultFragment2$urlString$1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final CharSequence invoke2(@NotNull Map.Entry<String, String> it) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530428915")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-530428915", new Object[]{this, it});
        }
        i.f(it, "it");
        return it.getKey() + '=' + URLEncoder.encode(it.getValue(), "UTF-8");
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends String> entry) {
        return invoke2((Map.Entry<String, String>) entry);
    }
}
