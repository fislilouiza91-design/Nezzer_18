package com.lazada.msg.ui.component.conversationlist.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chatsetting.colortags.ColorTagInfo;
import com.lazada.msg.ui.model.TypeData;
import java.util.Objects;
import u1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ConversationViewModel implements TypeData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int MESSAGE_SUMMARY_OPT = 1;
    public ColorTagInfo colorTagInfo;
    public String content;
    public String dateFormatStr;
    private CharSequence htmlLastMessageTitle;
    public String iconUrl;
    public String lastMessageContent;
    public String lastMessageIcon;
    public int lastMessageStyle;
    public String lastMessageTitle;
    public String lastMessageUrl;
    public long lastMsgTimeMs;
    public Object obj;
    public long sellerId;
    public String storeTag;
    public String storeTagIcon;
    public String storeTagType;
    public String title;
    public int unReadNum;
    public boolean isMergeAccount = false;
    public boolean isRemind = true;
    public boolean officialAccount = false;
    public boolean stickyAccount = false;
    public boolean hasTags = false;

    @Override // com.lazada.msg.ui.model.TypeData
    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109086812")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-109086812", new Object[]{this})).intValue();
        }
        return 1;
    }

    public CharSequence getHtmlLastMessageTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419444087")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1419444087", new Object[]{this});
        }
        if (this.htmlLastMessageTitle == null) {
            String str = this.lastMessageTitle;
            if (str == null) {
                this.htmlLastMessageTitle = "";
            } else {
                this.htmlLastMessageTitle = b.a(str);
            }
        }
        return this.htmlLastMessageTitle;
    }

    public ConversationViewModel newCopy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090661077")) {
            return (ConversationViewModel) iSurgeon.surgeon$dispatch("-2090661077", new Object[]{this});
        }
        ConversationViewModel conversationViewModel = new ConversationViewModel();
        conversationViewModel.iconUrl = this.iconUrl;
        conversationViewModel.title = this.title;
        conversationViewModel.content = this.content;
        conversationViewModel.lastMessageTitle = this.lastMessageTitle;
        conversationViewModel.lastMessageContent = this.lastMessageContent;
        conversationViewModel.lastMessageIcon = this.lastMessageIcon;
        conversationViewModel.isMergeAccount = this.isMergeAccount;
        conversationViewModel.isRemind = this.isRemind;
        conversationViewModel.unReadNum = this.unReadNum;
        conversationViewModel.dateFormatStr = this.dateFormatStr;
        conversationViewModel.lastMsgTimeMs = this.lastMsgTimeMs;
        conversationViewModel.obj = this.obj;
        conversationViewModel.officialAccount = this.officialAccount;
        conversationViewModel.stickyAccount = this.stickyAccount;
        conversationViewModel.hasTags = this.hasTags;
        conversationViewModel.colorTagInfo = this.colorTagInfo;
        conversationViewModel.sellerId = this.sellerId;
        conversationViewModel.storeTag = this.storeTag;
        conversationViewModel.storeTagType = this.storeTagType;
        conversationViewModel.storeTagIcon = this.storeTagIcon;
        conversationViewModel.lastMessageStyle = this.lastMessageStyle;
        conversationViewModel.lastMessageUrl = this.lastMessageUrl;
        conversationViewModel.htmlLastMessageTitle = this.htmlLastMessageTitle;
        return conversationViewModel;
    }

    public boolean updateStoreTagInfo(@NonNull StoreInfo storeInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710158224") ? ((Boolean) iSurgeon.surgeon$dispatch("710158224", new Object[]{this, storeInfo})).booleanValue() : updateStoreTagInfo(storeInfo.storeTag, storeInfo.storeTagType, storeInfo.storeTagIcon);
    }

    @Deprecated
    public void updateTagInfo(ConversationViewModel conversationViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404196247")) {
            iSurgeon.surgeon$dispatch("1404196247", new Object[]{this, conversationViewModel});
            return;
        }
        this.storeTag = conversationViewModel == null ? null : conversationViewModel.storeTag;
        this.storeTagType = conversationViewModel == null ? null : conversationViewModel.storeTagType;
        this.storeTagIcon = conversationViewModel != null ? conversationViewModel.storeTagIcon : null;
    }

    public boolean updateStoreTagInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022924977")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1022924977", new Object[]{this, str, str2, str3})).booleanValue();
        }
        if (!Objects.equals(this.storeTag, str)) {
            this.storeTag = str;
            z12 = true;
        }
        if (!Objects.equals(this.storeTagType, str2)) {
            this.storeTagType = str2;
            z12 = true;
        }
        if (Objects.equals(this.storeTagIcon, str3)) {
            return z12;
        }
        this.storeTagIcon = str3;
        return true;
    }
}
