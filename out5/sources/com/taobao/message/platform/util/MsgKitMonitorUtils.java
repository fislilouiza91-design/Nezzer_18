package com.taobao.message.platform.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.IMMonitorInfo;
import com.taobao.message.kit.monitor.ImOperationScene;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.platform.dataprovider.ImOperationContext;
import com.taobao.message.platform.dataprovider.ImOperationSceneList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgKitMonitorUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String buildAndCacheChainId(ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151091640")) {
            return (String) iSurgeon.surgeon$dispatch("-1151091640", new Object[]{imOperationContext});
        }
        String chainId = MsgKitMonitor.getChainId();
        MsgKitMonitor.putMonitorInCache(chainId);
        if (imOperationContext == null) {
            imOperationContext = ImOperationContext.generateDefaultBuilder();
        }
        IMMonitorInfo monitor = IMMonitorCacheManager.getInstance().getMonitor(chainId);
        if (monitor != null) {
            ImOperationScene scene = imOperationContext.getScene();
            if (scene == null) {
                scene = ImOperationSceneList.UNKOWN.DEFAULT;
            }
            monitor.getDimensionMap().put("chainScene", scene.getName());
        }
        return chainId;
    }
}
