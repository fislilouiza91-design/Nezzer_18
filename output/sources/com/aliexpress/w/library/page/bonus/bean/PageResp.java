package com.aliexpress.w.library.page.bonus.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/bean/PageResp;", "Ljava/io/Serializable;", "()V", "pageNum", "", "getPageNum", "()Ljava/lang/String;", "setPageNum", "(Ljava/lang/String;)V", PowerMsg4WW.KEY_SIZE, "getPageSize", "setPageSize", "startNumber", "getStartNumber", "setStartNumber", "totalCount", "getTotalCount", "setTotalCount", "totalPage", "getTotalPage", "setTotalPage", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PageResp implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String pageNum;

    @Nullable
    private String pageSize;

    @Nullable
    private String startNumber;

    @Nullable
    private String totalCount;

    @Nullable
    private String totalPage;

    @Nullable
    public final String getPageNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451419589") ? (String) iSurgeon.surgeon$dispatch("1451419589", new Object[]{this}) : this.pageNum;
    }

    @Nullable
    public final String getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "644738136") ? (String) iSurgeon.surgeon$dispatch("644738136", new Object[]{this}) : this.pageSize;
    }

    @Nullable
    public final String getStartNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661511143") ? (String) iSurgeon.surgeon$dispatch("-661511143", new Object[]{this}) : this.startNumber;
    }

    @Nullable
    public final String getTotalCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1969706643") ? (String) iSurgeon.surgeon$dispatch("1969706643", new Object[]{this}) : this.totalCount;
    }

    @Nullable
    public final String getTotalPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-628163967") ? (String) iSurgeon.surgeon$dispatch("-628163967", new Object[]{this}) : this.totalPage;
    }

    public final void setPageNum(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428080721")) {
            iSurgeon.surgeon$dispatch("428080721", new Object[]{this, str});
        } else {
            this.pageNum = str;
        }
    }

    public final void setPageSize(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370282106")) {
            iSurgeon.surgeon$dispatch("-1370282106", new Object[]{this, str});
        } else {
            this.pageSize = str;
        }
    }

    public final void setStartNumber(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331960195")) {
            iSurgeon.surgeon$dispatch("-1331960195", new Object[]{this, str});
        } else {
            this.startNumber = str;
        }
    }

    public final void setTotalCount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178519637")) {
            iSurgeon.surgeon$dispatch("-1178519637", new Object[]{this, str});
        } else {
            this.totalCount = str;
        }
    }

    public final void setTotalPage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36548629")) {
            iSurgeon.surgeon$dispatch("36548629", new Object[]{this, str});
        } else {
            this.totalPage = str;
        }
    }
}
