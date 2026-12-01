package com.aliexpress.module.settings.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UpdateInfoResult {
    public boolean available;
    public UpdateInfo2 newVersionInfo;
    public UpdateInfo updateInfo;

    public static class UpdateInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String apkName;
        public String appName;
        public String channel;
        public long fileSize;
        public String md5;
        public String newFeature;
        public String platform;
        public String schema;
        public String updateMethod;
        public String url;
        public int verCode;
        public String verName;

        public boolean isBeta() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "955423289")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("955423289", new Object[]{this})).booleanValue();
            }
            return x.f(this.verName) && this.verName.split("\\.").length > 3;
        }

        public boolean isForceUpdate() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1332875595")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1332875595", new Object[]{this})).booleanValue();
            }
            return this.updateMethod.equals("force");
        }
    }
}
