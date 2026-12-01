package com.aliexpress.adc.adapter.inject.pojo;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.g;
import com.aliexpress.adc.utils.h;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/adc/adapter/inject/pojo/InjectFilterRequest;", InitSecurityBridge.BLANK_STRING, "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "getUrl", "()Ljava/lang/String;", "getComboUrls", InitSecurityBridge.BLANK_STRING, "getModulePathAsNotCombo", "isCombo", InitSecurityBridge.BLANK_STRING, "adc-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InjectFilterRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String url;

    public InjectFilterRequest(@NotNull Uri uri) {
        i.f(uri, "uri");
        String string = uri.toString();
        i.e(string, "uri.toString()");
        this.url = string;
    }

    @NotNull
    public final List<String> getComboUrls() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1440769372") ? (List) iSurgeon.surgeon$dispatch("1440769372", new Object[]{this}) : h.a(this.url);
    }

    @NotNull
    public final String getModulePathAsNotCombo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "949578257") ? (String) iSurgeon.surgeon$dispatch("949578257", new Object[]{this}) : g.c(this.url);
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "626042322") ? (String) iSurgeon.surgeon$dispatch("626042322", new Object[]{this}) : this.url;
    }

    public final boolean isCombo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220737853") ? ((Boolean) iSurgeon.surgeon$dispatch("-220737853", new Object[]{this})).booleanValue() : h.e(this.url);
    }
}
