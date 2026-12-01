package n30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public int H;
    public final long I;
    public long J;
    public boolean K;
    public String L;
    public boolean M;
    public final int m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public b(BaseConfigItem baseConfigItem, Event event, String str, int i) {
        try {
            this.a = baseConfigItem.uuid;
            this.b = baseConfigItem.indexID;
            this.c = event.curPage;
            String strSubstring = event.curPageUrl;
            if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 1024) {
                strSubstring = strSubstring.substring(0, 1024);
            }
            this.d = strSubstring;
            this.e = Event.b.b(event.source);
            String str2 = "none_value";
            this.f = TextUtils.isEmpty(baseConfigItem.sceneId) ? "none_value" : baseConfigItem.sceneId;
            this.g = TextUtils.isEmpty(baseConfigItem.bizId) ? "none_value" : baseConfigItem.bizId;
            this.h = TextUtils.isEmpty(baseConfigItem.configVersion) ? "none_value" : baseConfigItem.configVersion;
            this.i = String.valueOf(baseConfigItem.embed);
            this.j = str;
            this.k = String.valueOf(event.triggerMainProcess);
            if (!TextUtils.isEmpty(baseConfigItem.abGroupID)) {
                str2 = baseConfigItem.abGroupID;
            }
            this.l = str2;
        } catch (Throwable th) {
            f.h("BaseModule.init.error.", th);
        }
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = 0L;
        this.H = 0;
        this.I = 0L;
        this.J = 0L;
        this.K = true;
        this.M = false;
        this.m = i;
        this.I = PopLayer.m().g(false);
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-58672640") ? (String) iSurgeon.surgeon$dispatch("-58672640", new Object[]{this}) : JSON.toJSONString(this);
    }
}
