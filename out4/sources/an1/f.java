package an1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.lazada.msg.ui.data.model.ActionResult;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IBaseConnectionAdapter;
import com.taobao.message.opensdk.component.BasePresenter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class f implements BasePresenter, b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = false;

    @Override // an1.b
    public final void a(@NonNull ReqInfo reqInfo, @Nullable Map map, @Nullable oo1.b bVar, @Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038814267")) {
            iSurgeon.surgeon$dispatch("2038814267", new Object[]{this, reqInfo, map, bVar, dVar});
            return;
        }
        Map<String, Object> map2 = reqInfo.params;
        if (map == null || map.isEmpty()) {
            c(reqInfo.apiName, reqInfo.apiVersion, map2, bVar, dVar);
            return;
        }
        if (map2 == null || map2.isEmpty()) {
            c(reqInfo.apiName, reqInfo.apiVersion, map, bVar, dVar);
            return;
        }
        HashMap map3 = new HashMap(map.size() + map2.size());
        map3.putAll(map2);
        map3.putAll(map);
        c(reqInfo.apiName, reqInfo.apiVersion, map3, bVar, dVar);
    }

    public final void b(@NonNull ReqInfo reqInfo, @Nullable Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649751593")) {
            iSurgeon.surgeon$dispatch("-1649751593", new Object[]{this, reqInfo, map, null});
        } else {
            a(reqInfo, map, null, null);
        }
    }

    public void c(@NonNull String str, @Nullable String str2, @Nullable Map map, @Nullable oo1.b bVar, @Nullable b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724848305")) {
            iSurgeon.surgeon$dispatch("-724848305", new Object[]{this, str, str2, map, bVar, aVar});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "1.0";
        }
        IBaseConnectionAdapter connection = ConnectionAdapterManager.instance().getConnection(1);
        if (connection != null) {
            wo1.a aVar2 = new wo1.a(str, ActionResult.class, str2);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        aVar2.addParam((String) entry.getKey(), value.toString());
                    }
                }
            }
            connection.asyncRequest(aVar2, new a(aVar, this, bVar, true));
        }
    }

    public final void d(@Nullable HashMap map, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401058467")) {
            iSurgeon.surgeon$dispatch("-401058467", new Object[]{this, "mtop.global.im.app.buyer.action", map, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1464713979")) {
            iSurgeon2.surgeon$dispatch("-1464713979", new Object[]{this, "mtop.global.im.app.buyer.action", map, bVar, null});
        } else {
            c("mtop.global.im.app.buyer.action", "1.0", map, bVar, null);
        }
    }

    public final /* synthetic */ void destroy() {
        tr1.a.a(this);
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639243003") ? ((Boolean) iSurgeon.surgeon$dispatch("639243003", new Object[]{this})).booleanValue() : this.a;
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323563512")) {
            iSurgeon.surgeon$dispatch("1323563512", new Object[]{this});
        }
    }

    public void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360149650")) {
            iSurgeon.surgeon$dispatch("-360149650", new Object[]{this});
        } else {
            this.a = true;
        }
    }
}
