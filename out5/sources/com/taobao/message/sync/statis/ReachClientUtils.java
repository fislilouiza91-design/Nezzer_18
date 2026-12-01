package com.taobao.message.sync.statis;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.ConfigurableInfoProvider;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.sync.statis.pojo.ReachClientEvent;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReachClientUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String KEY_TYPE_MSG = "msg";
    public static final String KEY_TYPE_SESSION = "session";

    @NonNull
    public static String buildSessionUniqueId(@Nullable String str, @Nullable long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815758092")) {
            return (String) iSurgeon.surgeon$dispatch("815758092", new Object[]{str, Long.valueOf(j)});
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + "$" + j;
    }

    public static boolean enableCollect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913888531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1913888531", new Object[0])).booleanValue();
        }
        try {
            ConfigurableInfoProvider configurableInfoProvider = ConfigManager.getInstance().getConfigurableInfoProvider();
            if (configurableInfoProvider != null) {
                return Boolean.parseBoolean(configurableInfoProvider.getOrangeSpConfig("im_conv_enable_collect_reach_client", String.valueOf(true), "im_collect_features", "enableCollectReachClient"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public static void onReachClient(@Nullable ReachClientEvent reachClientEvent) {
        UTTrackProvider utTrackProvider;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176856079")) {
            iSurgeon.surgeon$dispatch("-176856079", new Object[]{reachClientEvent});
            return;
        }
        if (reachClientEvent == null || (utTrackProvider = ConfigManager.getInstance().getUtTrackProvider()) == null) {
            return;
        }
        HashMap map = new HashMap(16);
        map.put("accs_traceId", reachClientEvent.getAccsTraceId());
        map.put("accs_dataId", reachClientEvent.getAccsDataId());
        map.put("handle_time", reachClientEvent.getHandleTime());
        map.put("trigger_type", reachClientEvent.getTriggerType() == null ? "unknown" : reachClientEvent.getTriggerType().getTypeStr());
        map.put("phase", reachClientEvent.getPhaseType() != null ? reachClientEvent.getPhaseType().getTypeStr() : "unknown");
        map.put("data_from_v4", (reachClientEvent.getDataFrom() == null ? ReachClientEvent.DataFrom.MTOP : reachClientEvent.getDataFrom()).getTypeStr());
        try {
            map.put("collect_result", JSON.toJSONString(reachClientEvent.getItemList()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        utTrackProvider.commitCustomEvent("im_client_statis_collection", map);
    }
}
