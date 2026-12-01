package com.taobao.tao.powermsg.managers;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO;
import com.taobao.tao.messagekit.base.monitor.IMonitorInfo;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Monitor;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.model.ReportInfo;
import io.reactivex.disposables.b;
import io.reactivex.internal.operators.observable.h;
import uu1.l;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MonitorDAOIMPL extends BaseMonitorDAO {
    private final int MAX_SIZE = 5000;

    @Override // com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO
    @Nullable
    public IMonitorInfo fromJson(long j, @NonNull String str, @Nullable String str2) {
        JSONObject object = JSON.parseObject(str2);
        if (object == null) {
            return null;
        }
        ReportInfo reportInfo = new ReportInfo(str, object.getIntValue("type"), object.getIntValue("bizCode"), object.getString("topic"), object.getString(ReportInfo.COL_BTAG), object.getIntValue("code"), object.getIntValue("mode"));
        reportInfo.source = object.getIntValue("source");
        reportInfo.taskId = object.getString(ReportInfo.COL_TASK);
        reportInfo.time = object.getLong("time").longValue();
        reportInfo.mtopTime = object.getLong(ReportInfo.COL_M_TIME).longValue();
        reportInfo.serverTime = object.getLong("serverTime").longValue();
        reportInfo.mark = object.getIntValue(ReportInfo.COL_MARK);
        reportInfo.key = j;
        return reportInfo;
    }

    @Override // com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO
    public int max() {
        return 5000;
    }

    @Override // com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO
    @NonNull
    public String nullColumnHack() {
        return ReportInfo.COL_TASK;
    }

    @Override // com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO
    public void reportAckByMtop(String str, final IResultCallback iResultCallback) {
        if (TextUtils.isEmpty(str)) {
            MsgLog.e(MonitorManager.TAG, "reportAckByMtop data is empty");
            return;
        }
        final Monitor monitorCreate = Monitor.create();
        monitorCreate.setData(str);
        new h(l.f(new Package(monitorCreate)), new g<b>() { // from class: com.taobao.tao.powermsg.managers.MonitorDAOIMPL.1
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(monitorCreate.header.messageId, iResultCallback);
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
    }

    @Override // com.taobao.tao.messagekit.base.model.INeedSysCode
    public int sysCode() {
        return 2;
    }
}
