package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.type.FetchType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListSessionData implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int PAGING_MODE_ALL = 1;
    public static final int PAGING_MODE_SINGLE = 0;
    private boolean allPage;
    private long cursor;
    private FetchType fetchType;
    private boolean filterType;
    private int pageNum;
    private int pageSize;
    private int pagingMode;
    private int pagingNodeType;
    private int targetType;

    public ListSessionData() {
        this.cursor = -1L;
        this.fetchType = FetchType.FetchTypeNew;
        this.pageSize = 15;
        this.pageNum = 1;
        this.pagingMode = 0;
        this.pagingNodeType = 1;
        this.allPage = false;
    }

    public long getCursor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1991542695") ? ((Long) iSurgeon.surgeon$dispatch("1991542695", new Object[]{this})).longValue() : this.cursor;
    }

    public FetchType getFetchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-354539421") ? (FetchType) iSurgeon.surgeon$dispatch("-354539421", new Object[]{this}) : this.fetchType;
    }

    public int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "878999692") ? ((Integer) iSurgeon.surgeon$dispatch("878999692", new Object[]{this})).intValue() : this.pageSize;
    }

    public int getPagingMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "432276237") ? ((Integer) iSurgeon.surgeon$dispatch("432276237", new Object[]{this})).intValue() : this.pagingMode;
    }

    public int getPagingNodeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-99589708") ? ((Integer) iSurgeon.surgeon$dispatch("-99589708", new Object[]{this})).intValue() : this.pagingNodeType;
    }

    public int getTargetType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-451053455") ? ((Integer) iSurgeon.surgeon$dispatch("-451053455", new Object[]{this})).intValue() : this.targetType;
    }

    public boolean isAllPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-230587267") ? ((Boolean) iSurgeon.surgeon$dispatch("-230587267", new Object[]{this})).booleanValue() : this.allPage;
    }

    public boolean isFilterType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1422019603") ? ((Boolean) iSurgeon.surgeon$dispatch("1422019603", new Object[]{this})).booleanValue() : this.filterType;
    }

    public void setAllPage(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799839337")) {
            iSurgeon.surgeon$dispatch("-799839337", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.allPage = z12;
        }
    }

    public void setCursor(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912523907")) {
            iSurgeon.surgeon$dispatch("-1912523907", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cursor = j12;
        }
    }

    public void setFetchType(FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407686291")) {
            iSurgeon.surgeon$dispatch("1407686291", new Object[]{this, fetchType});
        } else {
            this.fetchType = fetchType;
        }
    }

    public void setFilterType(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647351031")) {
            iSurgeon.surgeon$dispatch("-647351031", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.filterType = z12;
        }
    }

    public void setPageSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904998250")) {
            iSurgeon.surgeon$dispatch("-1904998250", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageSize = i12;
        }
    }

    public void setPagingMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424461515")) {
            iSurgeon.surgeon$dispatch("-424461515", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pagingMode = i12;
        }
    }

    public void setPagingNodeType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551040146")) {
            iSurgeon.surgeon$dispatch("-551040146", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pagingNodeType = i12;
        }
    }

    public void setTargetType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037878191")) {
            iSurgeon.surgeon$dispatch("-2037878191", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.targetType = i12;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ListSessionData m188clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661586581")) {
            return (ListSessionData) iSurgeon.surgeon$dispatch("-1661586581", new Object[]{this});
        }
        try {
            return (ListSessionData) super.clone();
        } catch (CloneNotSupportedException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public ListSessionData(long j12, FetchType fetchType, int i12) {
        this.cursor = -1L;
        FetchType fetchType2 = FetchType.FetchTypeNew;
        this.pageNum = 1;
        this.pagingMode = 0;
        this.pagingNodeType = 1;
        this.allPage = false;
        this.cursor = j12;
        this.fetchType = fetchType;
        this.pageSize = i12;
    }
}
