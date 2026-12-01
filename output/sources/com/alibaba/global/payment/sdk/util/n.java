package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.NetworkAbilitySpanImpl;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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
    public long f13276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f13279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public MtopResponse f13280e;

    @NotNull
    public final Map<String, String> a() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095949028")) {
            return (Map) iSurgeon.surgeon$dispatch("-1095949028", new Object[]{this});
        }
        long j12 = this.f13277b;
        long j13 = this.f13276a;
        long j14 = j12 - j13;
        long j15 = this.f13278c;
        long j16 = j15 - j12;
        long j17 = j15 - j13;
        MtopResponse mtopResponse = this.f13280e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "439291560")) {
            str = (String) iSurgeon2.surgeon$dispatch("439291560", new Object[]{this, mtopResponse});
        } else {
            str = null;
            if (mtopResponse != null) {
                Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
                List<String> list = headerFields != null ? headerFields.get("s-rt") : null;
                if ((list != null ? list.size() : 0) > 0 && list != null) {
                    str = list.get(0);
                }
            }
        }
        this.f13279d = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(NetworkAbilitySpanImpl.SERVER_RT, this.f13279d);
        linkedHashMap.put("requestRT", String.valueOf(j14));
        linkedHashMap.put("parseDataRT", String.valueOf(j16));
        linkedHashMap.put("totalRT", String.valueOf(j17));
        String str2 = sj.f.f68317c;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(ProtocolConst.KEY_BIZNAME, str2);
        return linkedHashMap;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890853474")) {
            iSurgeon.surgeon$dispatch("-890853474", new Object[]{this});
        } else {
            this.f13278c = System.currentTimeMillis();
        }
    }

    public final void c(@NotNull MtopResponse mtopResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368455343")) {
            iSurgeon.surgeon$dispatch("-368455343", new Object[]{this, mtopResponse});
        } else {
            this.f13277b = System.currentTimeMillis();
            this.f13280e = mtopResponse;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196295380")) {
            iSurgeon.surgeon$dispatch("-196295380", new Object[]{this});
        } else {
            this.f13276a = System.currentTimeMillis();
        }
    }
}
