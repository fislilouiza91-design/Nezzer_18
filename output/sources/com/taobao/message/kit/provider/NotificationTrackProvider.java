package com.taobao.message.kit.provider;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.notification.agoo.notification.CommonNotificationOperationReceiver;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.taobao.message.kit.monitor.utim.IMUTConstant;
import java.io.Serializable;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface NotificationTrackProvider {

    public enum BizType {
        IM("im"),
        IMBA("imba"),
        MSG_BOX("msgBox"),
        UNKOWN("unknown");

        private String name;

        BizType(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public enum NoticeChannel {
        ACCS("accs"),
        AGOO_TRANSPARENT("agooTransparent"),
        AGOO_SYS_DELEGATE("agooSysDelegate");

        private String name;

        NoticeChannel(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class NoticeEvent implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private BizType bizType;
        private NoticeChannel channel;
        private HashMap<String, String> extras;
        private Phase phase;
        private String subBizType;
        private String subPhase;

        public static class Builder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private NoticeEvent mNoticeEvent = new NoticeEvent();

            public NoticeEvent build() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1898005663") ? (NoticeEvent) iSurgeon.surgeon$dispatch("1898005663", new Object[]{this}) : this.mNoticeEvent;
            }

            public Builder copyFrom(NoticeEvent noticeEvent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1346870087")) {
                    return (Builder) iSurgeon.surgeon$dispatch("1346870087", new Object[]{this, noticeEvent});
                }
                if (noticeEvent != null) {
                    setChannel(noticeEvent.channel);
                    setPhase(noticeEvent.phase);
                    setBizType(noticeEvent.bizType);
                    setSubBizType(noticeEvent.getSubBizType());
                    setSubPhase(noticeEvent.getSubPhase());
                    this.mNoticeEvent.getExtras().putAll(noticeEvent.getExtras());
                }
                return this;
            }

            public Builder setBizType(BizType bizType) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "134427336")) {
                    return (Builder) iSurgeon.surgeon$dispatch("134427336", new Object[]{this, bizType});
                }
                this.mNoticeEvent.bizType = bizType;
                return this;
            }

            public Builder setChannel(NoticeChannel noticeChannel) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1662745856")) {
                    return (Builder) iSurgeon.surgeon$dispatch("-1662745856", new Object[]{this, noticeChannel});
                }
                this.mNoticeEvent.channel = noticeChannel;
                return this;
            }

            public Builder setPhase(Phase phase) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2123141512")) {
                    return (Builder) iSurgeon.surgeon$dispatch("2123141512", new Object[]{this, phase});
                }
                this.mNoticeEvent.phase = phase;
                return this;
            }

            public Builder setSubBizType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "79081073")) {
                    return (Builder) iSurgeon.surgeon$dispatch("79081073", new Object[]{this, str});
                }
                this.mNoticeEvent.subBizType = str;
                return this;
            }

            public Builder setSubPhase(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1443500963")) {
                    return (Builder) iSurgeon.surgeon$dispatch("1443500963", new Object[]{this, str});
                }
                this.mNoticeEvent.subPhase = str;
                return this;
            }
        }

        public BizType getBizType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-156871254") ? (BizType) iSurgeon.surgeon$dispatch("-156871254", new Object[]{this}) : this.bizType;
        }

        public NoticeChannel getChannel() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2010355594") ? (NoticeChannel) iSurgeon.surgeon$dispatch("-2010355594", new Object[]{this}) : this.channel;
        }

        public HashMap<String, String> getExtras() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-252119052") ? (HashMap) iSurgeon.surgeon$dispatch("-252119052", new Object[]{this}) : this.extras;
        }

        public Phase getPhase() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1597658418") ? (Phase) iSurgeon.surgeon$dispatch("-1597658418", new Object[]{this}) : this.phase;
        }

        public String getSubBizType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1026489497") ? (String) iSurgeon.surgeon$dispatch("1026489497", new Object[]{this}) : this.subBizType;
        }

        public String getSubPhase() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1160386663") ? (String) iSurgeon.surgeon$dispatch("1160386663", new Object[]{this}) : this.subPhase;
        }

        private NoticeEvent() {
            this.extras = new HashMap<>();
        }
    }

    public enum Phase {
        RECEIVE(DataflowMonitorModel.METHOD_NAME_RECEIVE),
        POP(AgooConstants.MESSAGE_POPUP),
        CLICK(CommonNotificationOperationReceiver.TYPE_CLICK),
        DELETE("delete");

        private String name;

        Phase(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public enum SubPhase {
        START("start"),
        SUCCESS(IMUTConstant.KEY_SYNC_PHASE_SUC),
        ERROR("err");

        private String name;

        SubPhase(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    void onAgooClickMsg(@NonNull Context context, @NonNull String str, @Nullable String str2);

    void onAgooDismissMsg(@NonNull Context context, @NonNull String str, @Nullable String str2);

    void onAgooExposureMsg(@NonNull Context context, @NonNull String str, @Nullable String str2);

    void onTrackEvent(@NonNull NoticeEvent noticeEvent);
}
