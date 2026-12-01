package com.taobao.message.opensdk.component.msgflow;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FeaturePresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Host mContainer;

    public interface Host {
        k<MessageDO> getMessageList();

        MessageVO getMessageVO(Code code);

        MessageFlowView getView();

        void removeMessages(List<MessageDO> list);
    }

    public Host getHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784604341") ? (Host) iSurgeon.surgeon$dispatch("784604341", new Object[]{this}) : this.mContainer;
    }

    public void onCache(int i12, List<MessageDO> list, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141466678")) {
            iSurgeon.surgeon$dispatch("1141466678", new Object[]{this, Integer.valueOf(i12), list, Integer.valueOf(i13), str});
        }
    }

    public void onCreate(Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599329680")) {
            iSurgeon.surgeon$dispatch("-1599329680", new Object[]{this, host});
        } else {
            this.mContainer = host;
        }
    }

    public void onListScrolled(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493170495")) {
            iSurgeon.surgeon$dispatch("-493170495", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
    }

    public void onMessageDeleted(MessageDO messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952934042")) {
            iSurgeon.surgeon$dispatch("-952934042", new Object[]{this, messageDO});
        }
    }

    public void onMessageHandleBefore(int i12, List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635972637")) {
            iSurgeon.surgeon$dispatch("-635972637", new Object[]{this, Integer.valueOf(i12), list});
        }
    }

    public void onMessageLoad(int i12, List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762769790")) {
            iSurgeon.surgeon$dispatch("-1762769790", new Object[]{this, Integer.valueOf(i12), list});
        }
    }

    public void onMessageLoadFail(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020056999")) {
            iSurgeon.surgeon$dispatch("-2020056999", new Object[]{this, Integer.valueOf(i12), str});
        }
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231140291")) {
            iSurgeon.surgeon$dispatch("-231140291", new Object[]{this});
        }
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934322039")) {
            iSurgeon.surgeon$dispatch("-1934322039", new Object[]{this});
        }
    }
}
