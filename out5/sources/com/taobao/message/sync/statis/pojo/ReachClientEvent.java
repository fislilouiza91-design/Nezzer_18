package com.taobao.message.sync.statis.pojo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReachClientEvent {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accsDataId;
    private String accsTraceId;
    private DataFrom dataFrom;
    private String handleTime;
    private List<ReachClientItem> itemList;
    private PhaseType phaseType;
    private TriggerType triggerType;

    public static class Builder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ReachClientEvent event;

        public Builder() {
            this.event = null;
            this.event = new ReachClientEvent();
        }

        public Builder accsDataId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "713071566")) {
                return (Builder) iSurgeon.surgeon$dispatch("713071566", new Object[]{this, str});
            }
            this.event.accsDataId = str;
            return this;
        }

        public Builder accsTraceId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1169355511")) {
                return (Builder) iSurgeon.surgeon$dispatch("1169355511", new Object[]{this, str});
            }
            this.event.accsTraceId = str;
            return this;
        }

        public Builder addItem(ReachClientItem reachClientItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-334260172")) {
                return (Builder) iSurgeon.surgeon$dispatch("-334260172", new Object[]{this, reachClientItem});
            }
            this.event.itemList.add(reachClientItem);
            return this;
        }

        public Builder addItems(List<ReachClientItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-621474673")) {
                return (Builder) iSurgeon.surgeon$dispatch("-621474673", new Object[]{this, list});
            }
            if (list != null && !list.isEmpty()) {
                this.event.itemList.addAll(list);
            }
            return this;
        }

        public ReachClientEvent build() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-665056680") ? (ReachClientEvent) iSurgeon.surgeon$dispatch("-665056680", new Object[]{this}) : this.event;
        }

        public Builder dataFrom(DataFrom dataFrom) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1950707601")) {
                return (Builder) iSurgeon.surgeon$dispatch("1950707601", new Object[]{this, dataFrom});
            }
            this.event.dataFrom = dataFrom;
            return this;
        }

        public Builder handleTime(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1125540940")) {
                return (Builder) iSurgeon.surgeon$dispatch("1125540940", new Object[]{this, str});
            }
            this.event.handleTime = str;
            return this;
        }

        public Builder phaseType(PhaseType phaseType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1728467193")) {
                return (Builder) iSurgeon.surgeon$dispatch("1728467193", new Object[]{this, phaseType});
            }
            this.event.phaseType = phaseType;
            return this;
        }

        public Builder triggerType(TriggerType triggerType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1416518733")) {
                return (Builder) iSurgeon.surgeon$dispatch("-1416518733", new Object[]{this, triggerType});
            }
            this.event.triggerType = triggerType;
            return this;
        }
    }

    public enum DataFrom {
        ACCS(AgooConstants.MESSAGE_SOURCE_ACCS),
        MTOP("mtop"),
        ACCS_2_MTOP("accs_2_mtop"),
        ACCS_DIRECT_CLOSE("accs_direct_close");


        @NonNull
        private String typeStr;

        DataFrom(String str) {
            this.typeStr = str;
        }

        @NonNull
        public String getTypeStr() {
            return this.typeStr;
        }
    }

    public enum PhaseType {
        SYNC_CMD_RECEIVE("sync_cmd_receive"),
        DETAIL_DATA_RECEIVE("detail_data_receive"),
        INSERT_DB("insert_db");


        @NonNull
        private String typeStr;

        PhaseType(String str) {
            this.typeStr = str;
        }

        @NonNull
        public String getTypeStr() {
            return this.typeStr;
        }
    }

    public enum TriggerType {
        SERVER_SYNC_PUSH("server_sync_push"),
        CLIENT_SYNC_PULL("auto_refresh"),
        CLIENT_SESSION_MSG_PULL("client_session_msg_pull");


        @NonNull
        private String typeStr;

        TriggerType(String str) {
            this.typeStr = str;
        }

        @NonNull
        public String getTypeStr() {
            return this.typeStr;
        }
    }

    public String getAccsDataId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1108588056") ? (String) iSurgeon.surgeon$dispatch("1108588056", new Object[]{this}) : this.accsDataId;
    }

    @Nullable
    public String getAccsTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "605940131") ? (String) iSurgeon.surgeon$dispatch("605940131", new Object[]{this}) : this.accsTraceId;
    }

    @Nullable
    public DataFrom getDataFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965771213") ? (DataFrom) iSurgeon.surgeon$dispatch("-965771213", new Object[]{this}) : this.dataFrom;
    }

    @Nullable
    public String getHandleTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "350242582") ? (String) iSurgeon.surgeon$dispatch("350242582", new Object[]{this}) : this.handleTime;
    }

    @NonNull
    public List<ReachClientItem> getItemList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1293485561") ? (List) iSurgeon.surgeon$dispatch("1293485561", new Object[]{this}) : this.itemList;
    }

    @Nullable
    public PhaseType getPhaseType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160748815") ? (PhaseType) iSurgeon.surgeon$dispatch("160748815", new Object[]{this}) : this.phaseType;
    }

    @Nullable
    public TriggerType getTriggerType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1383384431") ? (TriggerType) iSurgeon.surgeon$dispatch("1383384431", new Object[]{this}) : this.triggerType;
    }

    private ReachClientEvent() {
        this.itemList = new ArrayList(20);
    }
}
