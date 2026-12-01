package com.lazada.msg.ui.component.messageflow.cmd.content;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.abilitykit.ability.ModalAbility;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class MetaData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -484398459414016697L;
    public final boolean displayState;

    @Nullable
    public final Tip unsupportedTip;
    public final long version;

    @Keep
    public static class Tip implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 4041183009102050598L;

        @Nullable
        public final String cancel;

        @Nullable
        public final String confirm;

        @Nullable
        public final String content;

        @Nullable
        public final String title;

        public Tip() {
            this(null, null, null, null);
        }

        public static Tip parser(Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1061605829") ? (Tip) iSurgeon.surgeon$dispatch("1061605829", new Object[]{map}) : new Tip(TypeUtils.castToString(map.get("title")), TypeUtils.castToString(map.get("content")), TypeUtils.castToString(map.get(FalcoSpanStatus.CANCEL)), TypeUtils.castToString(map.get(ModalAbility.API_CONFIRM)));
        }

        private Tip(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.content = str2;
            this.cancel = str3;
            this.confirm = str4;
        }
    }

    public MetaData() {
        this(1L, false, null);
    }

    public static MetaData parser(Map<String, Object> map) {
        Long lCastToLong;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508065421")) {
            return (MetaData) iSurgeon.surgeon$dispatch("-508065421", new Object[]{map});
        }
        try {
            lCastToLong = TypeUtils.castToLong(map.get("version"));
        } catch (Exception e) {
            e.printStackTrace();
            lCastToLong = null;
        }
        if (lCastToLong == null) {
            lCastToLong = 1L;
        }
        Boolean boolCastToBoolean = TypeUtils.castToBoolean(map.get("displayState"));
        if (boolCastToBoolean == null) {
            boolCastToBoolean = Boolean.TRUE;
        }
        Object obj = map.get("unsupportedTip");
        return obj instanceof Map ? new MetaData(lCastToLong.longValue(), boolCastToBoolean.booleanValue(), Tip.parser((Map) obj)) : new MetaData(lCastToLong.longValue(), boolCastToBoolean.booleanValue(), null);
    }

    private MetaData(long j, boolean z, @Nullable Tip tip) {
        this.version = j;
        this.displayState = z;
        this.unsupportedTip = tip;
    }
}
