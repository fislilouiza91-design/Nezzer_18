package com.taobao.message.kit.network;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Request {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final String api;
    public Map<String, String> headers;
    public Map<String, String> params;

    @NonNull
    public final String version;

    public Request(@NonNull String str) {
        this(str, "1.0");
    }

    public void addHeader(@NonNull String str, @NonNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788101673")) {
            iSurgeon.surgeon$dispatch("1788101673", new Object[]{this, str, str2});
            return;
        }
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(str, str2);
    }

    public void addHeaders(@NonNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138884931")) {
            iSurgeon.surgeon$dispatch("2138884931", new Object[]{this, map});
            return;
        }
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.putAll(map);
    }

    public void addParam(@NonNull String str, @NonNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174910959")) {
            iSurgeon.surgeon$dispatch("174910959", new Object[]{this, str, str2});
            return;
        }
        if (this.params == null) {
            this.params = new HashMap();
        }
        this.params.put(str, str2);
    }

    public void addParams(@NonNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405381623")) {
            iSurgeon.surgeon$dispatch("-1405381623", new Object[]{this, map});
            return;
        }
        if (this.params == null) {
            this.params = new HashMap();
        }
        this.params.putAll(map);
    }

    public Request(@NonNull String str, @NonNull String str2) {
        this.api = str;
        this.version = str2;
    }
}
