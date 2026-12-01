package com.lazada.msg.ui.search.bean;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SearchItemInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SEARCH_TYPE_FOOTER = 2;
    public static final int SEARCH_TYPE_IM = 1;
    private String category;
    private String content;
    private String headUrl;
    private int messageCount;
    private String nickName;
    private String searchItemId;
    private int searchType;

    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936438721")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1936438721", new Object[]{this, obj})).booleanValue();
        }
        if (obj != null && (obj instanceof SearchItemInfo) && TextUtils.equals(this.searchItemId, ((SearchItemInfo) obj).getSearchItemId())) {
            return true;
        }
        return super.equals(obj);
    }

    public String getCategory() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1971744184") ? (String) iSurgeon.surgeon$dispatch("-1971744184", new Object[]{this}) : this.category;
    }

    public String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1553541787") ? (String) iSurgeon.surgeon$dispatch("-1553541787", new Object[]{this}) : this.content;
    }

    public String getHeadUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1260895579") ? (String) iSurgeon.surgeon$dispatch("1260895579", new Object[]{this}) : this.headUrl;
    }

    public int getMessageCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1474815935") ? ((Integer) iSurgeon.surgeon$dispatch("-1474815935", new Object[]{this})).intValue() : this.messageCount;
    }

    public String getNickName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1615038936") ? (String) iSurgeon.surgeon$dispatch("1615038936", new Object[]{this}) : this.nickName;
    }

    public String getSearchItemId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828530976") ? (String) iSurgeon.surgeon$dispatch("828530976", new Object[]{this}) : this.searchItemId;
    }

    public int getSearchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163039367") ? ((Integer) iSurgeon.surgeon$dispatch("1163039367", new Object[]{this})).intValue() : this.searchType;
    }

    public void setCategory(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876855402")) {
            iSurgeon.surgeon$dispatch("-876855402", new Object[]{this, str});
        } else {
            this.category = str;
        }
    }

    public void setContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763558577")) {
            iSurgeon.surgeon$dispatch("1763558577", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public void setHeadUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183196293")) {
            iSurgeon.surgeon$dispatch("-1183196293", new Object[]{this, str});
        } else {
            this.headUrl = str;
        }
    }

    public void setMessageCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18351743")) {
            iSurgeon.surgeon$dispatch("-18351743", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.messageCount = i12;
        }
    }

    public void setNickName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355728378")) {
            iSurgeon.surgeon$dispatch("-1355728378", new Object[]{this, str});
        } else {
            this.nickName = str;
        }
    }

    public void setSearchItemId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312537534")) {
            iSurgeon.surgeon$dispatch("312537534", new Object[]{this, str});
        } else {
            this.searchItemId = str;
        }
    }

    public void setSearchType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754359035")) {
            iSurgeon.surgeon$dispatch("754359035", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.searchType = i12;
        }
    }
}
