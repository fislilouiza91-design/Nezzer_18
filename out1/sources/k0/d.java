package k0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f14285a;

    public d(e eVar) {
        this.f14285a = eVar;
    }

    public final void a(String str, long j10, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4151926")) {
            iSurgeon.surgeon$dispatch("-4151926", new Object[]{this, Long.valueOf(j10), str, map});
            return;
        }
        RVLBuilder rVLBuilderEvent = RVLLog.build(RVLLevel.Info, "WindVane/NetworkSSR").event("request", String.valueOf(j10));
        this.f14285a.getClass();
        rVLBuilderEvent.parentId(CodeInputView.EMPTY_TEXT).append("url", str).append(hc.a.HEADER_KEY, map).done();
    }

    public final void b(long j10, long j11, String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611317833")) {
            iSurgeon.surgeon$dispatch("1611317833", new Object[]{this, Long.valueOf(j10), str, Long.valueOf(j11), Boolean.valueOf(z10)});
            return;
        }
        RVLBuilder rVLBuilderEvent = RVLLog.build(RVLLevel.Info, "WindVane/NetworkSSR").event("finish", String.valueOf(j10));
        this.f14285a.getClass();
        rVLBuilderEvent.parentId(CodeInputView.EMPTY_TEXT).append("url", str).append("dataSize", Long.valueOf(j11)).append("isSuccess", Boolean.valueOf(z10)).done();
    }

    public final void c(String str, Map map, int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142571017")) {
            iSurgeon.surgeon$dispatch("142571017", new Object[]{this, Long.valueOf(j10), str, Integer.valueOf(i10), map});
            return;
        }
        RVLLevel rVLLevel = (i10 < 200 || i10 > 300) ? RVLLevel.Warn : RVLLevel.Info;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == null || ((List) entry.getValue()).size() <= 0) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                if (entry.getKey() != null) {
                    jSONObject.put((String) entry.getKey(), (Object) jSONArray);
                }
            }
        }
        RVLBuilder rVLBuilderEvent = RVLLog.build(rVLLevel, "WindVane/NetworkSSR").event("response", String.valueOf(j10));
        this.f14285a.getClass();
        rVLBuilderEvent.parentId(CodeInputView.EMPTY_TEXT).append("url", str).append("statusCode", Integer.valueOf(i10)).append(hc.a.HEADER_KEY, jSONObject).done();
    }
}
