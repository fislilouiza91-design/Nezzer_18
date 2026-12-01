package com.taobao.message.ripple.network.getconfig;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImSettingServiceGetSettingsResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MtopImSettingServiceGetSettingsResponseData data;

    public void setData(MtopImSettingServiceGetSettingsResponseData mtopImSettingServiceGetSettingsResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409189343")) {
            iSurgeon.surgeon$dispatch("-1409189343", new Object[]{this, mtopImSettingServiceGetSettingsResponseData});
        } else {
            this.data = mtopImSettingServiceGetSettingsResponseData;
        }
    }

    /* JADX INFO: renamed from: getData, reason: merged with bridge method [inline-methods] */
    public MtopImSettingServiceGetSettingsResponseData m10getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1500869873") ? (MtopImSettingServiceGetSettingsResponseData) iSurgeon.surgeon$dispatch("-1500869873", new Object[]{this}) : this.data;
    }
}
