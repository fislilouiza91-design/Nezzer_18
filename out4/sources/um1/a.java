package um1;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chatsetting.colortags.ColorTagInfo;
import com.lazada.msg.ui.component.conversationlist.model.ConversationMessageViewModel;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.util.h;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.type.MessageType;
import com.taobao.message.kit.util.Env;
import com.taobao.message.platform.util.SessionTagsUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static ConversationViewModel a(@Nullable MessageWrapper<ConversationDO> messageWrapper) {
        List<ColorTagInfo> listA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435442696")) {
            return (ConversationViewModel) iSurgeon.surgeon$dispatch("-435442696", new Object[]{messageWrapper});
        }
        ColorTagInfo colorTagInfo = null;
        if (messageWrapper != null) {
            System.currentTimeMillis();
            if (messageWrapper.getMessageType() == MessageType.Session) {
                ConversationViewModel conversationViewModel = new ConversationViewModel();
                conversationViewModel.title = TextUtils.isEmpty(messageWrapper.getData().title) ? Env.getApplication().getResources().getString(2131888918) : messageWrapper.getData().title;
                conversationViewModel.content = messageWrapper.getData().latestMessageContent;
                conversationViewModel.lastMessageTitle = messageWrapper.getData().latestMessageTitle;
                conversationViewModel.lastMessageContent = messageWrapper.getData().latestMessageFullContent;
                conversationViewModel.lastMessageIcon = messageWrapper.getData().latestMessageIcon;
                conversationViewModel.lastMessageStyle = messageWrapper.getData().lastMessageStyle;
                conversationViewModel.lastMessageUrl = messageWrapper.getData().lastMessageUrl;
                conversationViewModel.isMergeAccount = messageWrapper.getData().mergeAccount == 1;
                conversationViewModel.unReadNum = messageWrapper.getData().nonReadNumber;
                conversationViewModel.isRemind = messageWrapper.getData().remindType == 0;
                conversationViewModel.dateFormatStr = messageWrapper.getData().latestMessageTimeFormat;
                conversationViewModel.lastMsgTimeMs = messageWrapper.getData().latestMessageTime;
                conversationViewModel.stickyAccount = SessionTagsUtil.isStickyAccount(messageWrapper.getData());
                ConversationDO data = messageWrapper.getData();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "983599672")) {
                    colorTagInfo = (ColorTagInfo) iSurgeon2.surgeon$dispatch("983599672", new Object[]{data});
                } else if (data != null) {
                    String strCurSessionColorTag = SessionTagsUtil.curSessionColorTag(data);
                    if (!TextUtils.isEmpty(strCurSessionColorTag) && (listA = qm1.a.a()) != null && !listA.isEmpty()) {
                        for (int i = 0; i < listA.size(); i++) {
                            ColorTagInfo colorTagInfo2 = listA.get(i);
                            if (strCurSessionColorTag.indexOf(colorTagInfo2.getTagId()) >= 0) {
                                colorTagInfo = colorTagInfo2;
                                break;
                            }
                        }
                    }
                }
                conversationViewModel.colorTagInfo = colorTagInfo;
                conversationViewModel.hasTags = SessionTagsUtil.curSessionTagStar(messageWrapper.getData());
                conversationViewModel.officialAccount = messageWrapper.getData().officialAccount;
                try {
                    conversationViewModel.iconUrl = String.valueOf(messageWrapper.getData().sessionData.get("headUrl"));
                } catch (Exception unused) {
                }
                conversationViewModel.obj = messageWrapper.getData();
                String strG = h.g(messageWrapper.getData());
                if (!TextUtils.isEmpty(strG)) {
                    try {
                        conversationViewModel.sellerId = Long.parseLong(strG);
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                return conversationViewModel;
            }
            if (messageWrapper.getMessageType() == MessageType.Message) {
                return new ConversationMessageViewModel();
            }
            if (Env.isDebug()) {
                throw new IllegalStateException("data = " + messageWrapper);
            }
        }
        return null;
    }

    @Nullable
    public static List<ConversationViewModel> b(@Nullable List<MessageWrapper> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826483314")) {
            return (List) iSurgeon.surgeon$dispatch("826483314", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<MessageWrapper> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }
}
