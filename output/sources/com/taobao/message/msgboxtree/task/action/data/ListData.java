package com.taobao.message.msgboxtree.task.action.data;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.type.FetchType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListData implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int PAGING_MODE_ALL = 1;
    public static final int PAGING_MODE_SINGLE = 0;
    private boolean allPage;
    private long cursor;
    private String extData;
    private Bundle extData2;
    private FetchType fetchType;
    private boolean isFirstLoad;
    private boolean isFirstPage;
    private boolean onlyOfficial;
    private boolean onlyStared;
    private boolean onlyUnread;
    private int pageNum;
    private int pageSize;
    private int pagingMode;
    private int pagingNodeType;

    public ListData() {
        this.cursor = -1L;
        this.fetchType = FetchType.FetchTypeNew;
        this.pageSize = 15;
        this.pageNum = 1;
        this.pagingMode = 0;
        this.pagingNodeType = 2;
        this.onlyUnread = false;
        this.allPage = false;
        this.onlyStared = false;
        this.onlyOfficial = false;
        this.extData = null;
        this.extData2 = null;
    }

    public boolean getBooleanExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "23451015") ? ((Boolean) iSurgeon.surgeon$dispatch("23451015", new Object[]{this, str})).booleanValue() : getBooleanExtra(str, false);
    }

    public char getCharExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1237029894") ? ((Character) iSurgeon.surgeon$dispatch("1237029894", new Object[]{this, str})).charValue() : getCharExtra(str, (char) 0);
    }

    public long getCursor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-908342369") ? ((Long) iSurgeon.surgeon$dispatch("-908342369", new Object[]{this})).longValue() : this.cursor;
    }

    public double getDoubleExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1438168126") ? ((Double) iSurgeon.surgeon$dispatch("-1438168126", new Object[]{this, str})).doubleValue() : getDoubleExtra(str, 0.0d);
    }

    public String getExtData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-239176702") ? (String) iSurgeon.surgeon$dispatch("-239176702", new Object[]{this}) : this.extData;
    }

    @Deprecated
    public Bundle getExtData2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1903228802") ? (Bundle) iSurgeon.surgeon$dispatch("-1903228802", new Object[]{this}) : this.extData2;
    }

    public FetchType getFetchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945765467") ? (FetchType) iSurgeon.surgeon$dispatch("1945765467", new Object[]{this}) : this.fetchType;
    }

    public float getFloatExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2061249113") ? ((Float) iSurgeon.surgeon$dispatch("-2061249113", new Object[]{this, str})).floatValue() : getFloatExtra(str, 0.0f);
    }

    public int getIntExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1873792125") ? ((Integer) iSurgeon.surgeon$dispatch("1873792125", new Object[]{this, str})).intValue() : getIntExtra(str, 0);
    }

    public long getLongExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "891192243") ? ((Long) iSurgeon.surgeon$dispatch("891192243", new Object[]{this, str})).longValue() : getLongExtra(str, 0L);
    }

    public int getPageNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1330298939") ? ((Integer) iSurgeon.surgeon$dispatch("-1330298939", new Object[]{this})).intValue() : this.pageNum;
    }

    public int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523228292") ? ((Integer) iSurgeon.surgeon$dispatch("1523228292", new Object[]{this})).intValue() : this.pageSize;
    }

    public int getPagingMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1060670213") ? ((Integer) iSurgeon.surgeon$dispatch("1060670213", new Object[]{this})).intValue() : this.pagingMode;
    }

    public int getPagingNodeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1047515732") ? ((Integer) iSurgeon.surgeon$dispatch("-1047515732", new Object[]{this})).intValue() : this.pagingNodeType;
    }

    public String getStringExtra(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562951924")) {
            return (String) iSurgeon.surgeon$dispatch("-1562951924", new Object[]{this, str});
        }
        Bundle bundle = this.extData2;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }

    public boolean isAllPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1164494965") ? ((Boolean) iSurgeon.surgeon$dispatch("1164494965", new Object[]{this})).booleanValue() : this.allPage;
    }

    public boolean isFirstLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "720525263") ? ((Boolean) iSurgeon.surgeon$dispatch("720525263", new Object[]{this})).booleanValue() : this.isFirstLoad;
    }

    public boolean isFirstPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-419664506") ? ((Boolean) iSurgeon.surgeon$dispatch("-419664506", new Object[]{this})).booleanValue() : this.isFirstPage;
    }

    public boolean isOnlyOfficial() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2030543382") ? ((Boolean) iSurgeon.surgeon$dispatch("2030543382", new Object[]{this})).booleanValue() : this.onlyOfficial;
    }

    public boolean isOnlyStared() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1337572048") ? ((Boolean) iSurgeon.surgeon$dispatch("1337572048", new Object[]{this})).booleanValue() : this.onlyStared;
    }

    public boolean isOnlyUnread() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1977490642") ? ((Boolean) iSurgeon.surgeon$dispatch("1977490642", new Object[]{this})).booleanValue() : this.onlyUnread;
    }

    public void putExtra(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137506150")) {
            iSurgeon.surgeon$dispatch("1137506150", new Object[]{this, str, str2});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putString(str, str2);
    }

    public void setAllPage(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155610737")) {
            iSurgeon.surgeon$dispatch("-155610737", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.allPage = z12;
        }
    }

    public void setCursor(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614647675")) {
            iSurgeon.surgeon$dispatch("-1614647675", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cursor = j12;
        }
    }

    public void setExtData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440796748")) {
            iSurgeon.surgeon$dispatch("-440796748", new Object[]{this, str});
        } else {
            this.extData = str;
        }
    }

    public void setFetchType(FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297306213")) {
            iSurgeon.surgeon$dispatch("-297306213", new Object[]{this, fetchType});
        } else {
            this.fetchType = fetchType;
        }
    }

    public void setFirstLoad(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580901493")) {
            iSurgeon.surgeon$dispatch("580901493", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isFirstLoad = z12;
        }
    }

    public void setFirstPage(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405242978")) {
            iSurgeon.surgeon$dispatch("-405242978", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isFirstPage = z12;
        }
    }

    public void setOnlyOfficial(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742111094")) {
            iSurgeon.surgeon$dispatch("1742111094", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.onlyOfficial = z12;
        }
    }

    public void setOnlyStared(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593275140")) {
            iSurgeon.surgeon$dispatch("-1593275140", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.onlyStared = z12;
        }
    }

    public void setOnlyUnread(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064332090")) {
            iSurgeon.surgeon$dispatch("1064332090", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.onlyUnread = z12;
        }
    }

    public void setPageNum(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61300507")) {
            iSurgeon.surgeon$dispatch("-61300507", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageNum = i12;
        }
    }

    public void setPageSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886219166")) {
            iSurgeon.surgeon$dispatch("886219166", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageSize = i12;
        }
    }

    public void setPagingMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875882557")) {
            iSurgeon.surgeon$dispatch("1875882557", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pagingMode = i12;
        }
    }

    public void setPagingNodeType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128024182")) {
            iSurgeon.surgeon$dispatch("128024182", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pagingNodeType = i12;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ListData m186clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822356167")) {
            return (ListData) iSurgeon.surgeon$dispatch("-1822356167", new Object[]{this});
        }
        try {
            return (ListData) super.clone();
        } catch (CloneNotSupportedException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public boolean getBooleanExtra(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727027125")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("727027125", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? z12 : bundle.getBoolean(str, z12);
    }

    public char getCharExtra(String str, char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306754703")) {
            return ((Character) iSurgeon.surgeon$dispatch("-306754703", new Object[]{this, str, Character.valueOf(c12)})).charValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? c12 : bundle.getChar(str, c12);
    }

    public double getDoubleExtra(String str, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633513768")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1633513768", new Object[]{this, str, Double.valueOf(d12)})).doubleValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? d12 : bundle.getDouble(str);
    }

    public float getFloatExtra(String str, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525813977")) {
            return ((Float) iSurgeon.surgeon$dispatch("525813977", new Object[]{this, str, Float.valueOf(f12)})).floatValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? f12 : bundle.getFloat(str);
    }

    public int getIntExtra(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041956436")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2041956436", new Object[]{this, str, Integer.valueOf(i12)})).intValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? i12 : bundle.getInt(str, i12);
    }

    public long getLongExtra(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857186521")) {
            return ((Long) iSurgeon.surgeon$dispatch("1857186521", new Object[]{this, str, Long.valueOf(j12)})).longValue();
        }
        Bundle bundle = this.extData2;
        return bundle == null ? j12 : bundle.getLong(str, j12);
    }

    public void putExtra(String str, char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448915809")) {
            iSurgeon.surgeon$dispatch("1448915809", new Object[]{this, str, Character.valueOf(c12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putChar(str, c12);
    }

    public void putExtra(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448921575")) {
            iSurgeon.surgeon$dispatch("1448921575", new Object[]{this, str, Integer.valueOf(i12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putInt(str, i12);
    }

    public void putExtra(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448922536")) {
            iSurgeon.surgeon$dispatch("1448922536", new Object[]{this, str, Long.valueOf(j12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putLong(str, j12);
    }

    public void putExtra(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448937912")) {
            iSurgeon.surgeon$dispatch("1448937912", new Object[]{this, str, Boolean.valueOf(z12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putBoolean(str, z12);
    }

    public ListData(long j12, FetchType fetchType, int i12) {
        this.cursor = -1L;
        FetchType fetchType2 = FetchType.FetchTypeNew;
        this.pageNum = 1;
        this.pagingMode = 0;
        this.pagingNodeType = 2;
        this.onlyUnread = false;
        this.allPage = false;
        this.onlyStared = false;
        this.onlyOfficial = false;
        this.extData = null;
        this.extData2 = null;
        this.cursor = j12;
        this.fetchType = fetchType;
        this.pageSize = i12;
    }

    public void putExtra(String str, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448918692")) {
            iSurgeon.surgeon$dispatch("1448918692", new Object[]{this, str, Float.valueOf(f12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putFloat(str, f12);
    }

    public void putExtra(String str, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448916770")) {
            iSurgeon.surgeon$dispatch("1448916770", new Object[]{this, str, Double.valueOf(d12)});
            return;
        }
        if (this.extData2 == null) {
            this.extData2 = new Bundle();
        }
        this.extData2.putDouble(str, d12);
    }
}
