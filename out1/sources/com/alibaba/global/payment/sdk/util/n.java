package com.alibaba.global.payment.sdk.util;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f11168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public MtopResponse f11169e;

    @NotNull
    public final Map<String, String> a() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095949028")) {
            return (Map) iSurgeon.surgeon$dispatch("-1095949028", new Object[]{this});
        }
        long j10 = this.f11166b;
        long j11 = this.f11165a;
        long j12 = j10 - j11;
        long j13 = this.f11167c;
        long j14 = j13 - j10;
        long j15 = j13 - j11;
        MtopResponse mtopResponse = this.f11169e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "439291560")) {
            str = (String) iSurgeon2.surgeon$dispatch("439291560", new Object[]{this, mtopResponse});
        } else {
            str = null;
            if (mtopResponse != null) {
                Map headerFields = mtopResponse.getHeaderFields();
                List list = headerFields != null ? (List) headerFields.get("s-rt") : null;
                if ((list != null ? list.size() : 0) > 0 && list != null) {
                    str = (String) list.get(0);
                }
            }
        }
        this.f11168d = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("serverRT", this.f11168d);
        linkedHashMap.put("requestRT", String.valueOf(j12));
        linkedHashMap.put("parseDataRT", String.valueOf(j14));
        linkedHashMap.put("totalRT", String.valueOf(j15));
        String str2 = sj.f.f15911c;
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("bizName", str2);
        return linkedHashMap;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890853474")) {
            iSurgeon.surgeon$dispatch("-890853474", new Object[]{this});
        } else {
            this.f11167c = System.currentTimeMillis();
        }
    }

    public final void c(@NotNull MtopResponse mtopResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368455343")) {
            iSurgeon.surgeon$dispatch("-368455343", new Object[]{this, mtopResponse});
        } else {
            this.f11166b = System.currentTimeMillis();
            this.f11169e = mtopResponse;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196295380")) {
            iSurgeon.surgeon$dispatch("-196295380", new Object[]{this});
        } else {
            this.f11165a = System.currentTimeMillis();
        }
    }
}
