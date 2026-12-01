package com.taobao.message.profile.datasource.dataobject;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountQueryDTO {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    private String userId;
    private int userType;

    public AccountQueryDTO(int i12, @NonNull String str) {
        this.userType = i12;
        this.userId = str;
    }

    public static String getUniqueKey(@NonNull String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728473302")) {
            return (String) iSurgeon.surgeon$dispatch("-1728473302", new Object[]{str, Integer.valueOf(i12)});
        }
        return i12 + BaseParamBuilder.DIVIDER + str;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144479676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1144479676", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof AccountQueryDTO) {
            return this.userId.equals(((AccountQueryDTO) obj).userId);
        }
        return false;
    }

    @NonNull
    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362794381") ? (String) iSurgeon.surgeon$dispatch("362794381", new Object[]{this}) : this.userId;
    }

    public int getUserType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1252955815") ? ((Integer) iSurgeon.surgeon$dispatch("1252955815", new Object[]{this})).intValue() : this.userType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517139085") ? ((Integer) iSurgeon.surgeon$dispatch("-1517139085", new Object[]{this})).intValue() : this.userId.hashCode();
    }

    public void setUserId(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1261599217")) {
            iSurgeon.surgeon$dispatch("1261599217", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }

    public void setUserType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097706971")) {
            iSurgeon.surgeon$dispatch("1097706971", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.userType = i12;
        }
    }
}
