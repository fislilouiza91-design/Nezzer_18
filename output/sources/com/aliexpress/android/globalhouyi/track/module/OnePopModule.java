package com.aliexpress.android.globalhouyi.track.module;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OnePopModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public OnePopLoseReasonCode B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20454a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20455b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20456c = "false";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20457d = "false";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f20458e = "false";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f20459f = "false";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f20460g = "false";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f20461h = "false";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f20462i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f20463j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f20464k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f20465l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f20466m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f20467n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f20468o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f20469p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f20470q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f20471r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f20472s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f20473t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f20474u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f20475v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f20476w = "0";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f20477x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f20478y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f20479z = "false";
    public String A = null;
    public String C = null;
    public String D = null;
    public String E = null;
    public long F = 0;
    public long G = 0;
    public long H = 0;
    public long I = 0;
    public long J = 0;
    public long K = 0;
    public long L = 0;
    public final JSONObject M = new JSONObject();

    public enum OnePopLoseReasonCode {
        ConfigCheckFail("配置检查未通过"),
        LMLifeCycleEnqueue("在队列中持续等待弹出"),
        LMLifeCycleDrop("配置为不入队被丢弃"),
        LMLifeCycleForceDrop("被强制弹出且优先级更高的其他pop移除"),
        LMLifeCycleCheckFail("配置二次检查未通过"),
        CrowdPreCheckCancel("人群预判过程中被页面切换等原因被取消"),
        CrowdPreCheckFail("人群预判失败则关闭"),
        CrowdPreCheckNoPop("人群预判结果为不弹出"),
        MtopPreCheckCancel("Mtop预判过程中被页面切换等原因被取消"),
        MtopPreCheckFail("Mtop预判失败则关闭"),
        MtopPreCheckNoPop("Mtop预判结果为不弹出"),
        OnViewPageSwitchClose("页面切换被关闭"),
        OnViewErrorClose("pop加载容器抛错关闭"),
        OnViewJSClose("页面调用Close接口关闭"),
        other("其他原因");

        private String description;

        OnePopLoseReasonCode(String str) {
            this.description = str;
        }

        public String getDescription() {
            return this.description;
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1681694144") ? ((Integer) iSurgeon.surgeon$dispatch("1681694144", new Object[]{this})).intValue() : this.f20477x;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876675228") ? (String) iSurgeon.surgeon$dispatch("1876675228", new Object[]{this}) : this.f20478y;
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726103642")) {
            iSurgeon.surgeon$dispatch("726103642", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || str.startsWith("poplayer")) {
                return;
            }
            this.f20477x++;
            this.f20478y = str;
        }
    }
}
