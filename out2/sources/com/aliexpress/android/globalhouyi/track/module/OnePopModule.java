package com.aliexpress.android.globalhouyi.track.module;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OnePopModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public OnePopLoseReasonCode B;
    public boolean a = false;
    public boolean b = false;
    public String c = "false";
    public String d = "false";
    public String e = "false";
    public String f = "false";
    public String g = "false";
    public String h = "false";
    public long i = 0;
    public String j = null;
    public String k = null;
    public String l = null;
    public String m = null;
    public String n = null;
    public String o = null;
    public String p = null;
    public String q = null;
    public String r = null;
    public String s = null;
    public String t = null;
    public String u = null;
    public String v = null;
    public String w = "0";
    public int x = 0;
    public String y = null;
    public String z = "false";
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
        return InstrumentAPI.support(iSurgeon, "1681694144") ? ((Integer) iSurgeon.surgeon$dispatch("1681694144", new Object[]{this})).intValue() : this.x;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876675228") ? (String) iSurgeon.surgeon$dispatch("1876675228", new Object[]{this}) : this.y;
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726103642")) {
            iSurgeon.surgeon$dispatch("726103642", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || str.startsWith("poplayer")) {
                return;
            }
            this.x++;
            this.y = str;
        }
    }
}
