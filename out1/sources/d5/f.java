package d5;

import anet.channel.session.h;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHETemplateItem f12788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f12789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12791d;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840434725")) {
            return (String) iSurgeon.surgeon$dispatch("840434725", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHETemplateUpdateRequest{item=");
        sb2.append(this.f12788a);
        sb2.append(", data=");
        sb2.append(this.f12789b);
        sb2.append(", reason='");
        sb2.append(this.f12790c);
        sb2.append("', AHEUserContext=");
        return h.c(sb2, this.f12791d, '}');
    }
}
