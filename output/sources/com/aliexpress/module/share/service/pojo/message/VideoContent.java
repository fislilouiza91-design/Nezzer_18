package com.aliexpress.module.share.service.pojo.message;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class VideoContent implements MediaContent {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 5916383461521949266L;
    private List<String> filePathList;
    private List<String> urlPathList;

    public List<String> getFilePathList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "182415778") ? (List) iSurgeon.surgeon$dispatch("182415778", new Object[]{this}) : this.filePathList;
    }

    public List<String> getUrlPathList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1128917843") ? (List) iSurgeon.surgeon$dispatch("1128917843", new Object[]{this}) : this.urlPathList;
    }

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public boolean isParamsValid() {
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618281006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-618281006", new Object[]{this})).booleanValue();
        }
        List<String> list2 = this.filePathList;
        return ((list2 == null || list2.isEmpty()) && ((list = this.urlPathList) == null || list.isEmpty())) ? false : true;
    }

    public void setFilePathList(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155585130")) {
            iSurgeon.surgeon$dispatch("155585130", new Object[]{this, list});
        } else {
            this.filePathList = list;
        }
    }

    public void setUrlPathList(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422943375")) {
            iSurgeon.surgeon$dispatch("-422943375", new Object[]{this, list});
        } else {
            this.urlPathList = list;
        }
    }

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public VideoContent copy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011822727")) {
            return (VideoContent) iSurgeon.surgeon$dispatch("-2011822727", new Object[]{this});
        }
        VideoContent videoContent = new VideoContent();
        if (this.filePathList != null) {
            videoContent.setFilePathList(new ArrayList(this.filePathList));
        }
        if (this.urlPathList != null) {
            videoContent.setUrlPathList(new ArrayList(this.urlPathList));
        }
        return videoContent;
    }
}
