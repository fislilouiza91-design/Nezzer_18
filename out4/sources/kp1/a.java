package kp1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.lazada.msg.ui.chattingReport.bean.RemoteExtendTool;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.lazada.msg.ui.util.h;
import com.lazada.msg.ui.util.r;
import com.lazada.msg.ui.util.z;
import com.taobao.accs.common.Constants;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.helper.TwoWeekHelper;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nIMTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IMTrackHelper.kt\ncom/lazada/msg/ui/track/IMTrackHelper\n*L\n1#1,439:1\n84#1,13:440\n104#1:453\n84#1,31:454\n98#1,7:485\n84#1,31:492\n84#1,13:523\n78#1,19:536\n84#1,13:555\n189#1,13:568\n184#1,18:581\n189#1,13:599\n189#1,13:612\n*S KotlinDebug\n*F\n+ 1 IMTrackHelper.kt\ncom/lazada/msg/ui/track/IMTrackHelper\n*L\n104#1:440,13\n122#1:453\n122#1:454,31\n135#1:485,7\n135#1:492,31\n148#1:523,13\n160#1:536,19\n174#1:555,13\n205#1:568,13\n220#1:581,18\n234#1:599,13\n261#1:612,13\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245659397")) {
            iSurgeon.surgeon$dispatch("245659397", new Object[]{str, str2, Boolean.valueOf(z)});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        aVar.put("toShow", String.valueOf(z));
        r.g("Page_IM_ChatDetail", "Emoji_Click_Event", "imconversation", null, null, aVar, 24);
    }

    @JvmStatic
    public static final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400193279")) {
            iSurgeon.surgeon$dispatch("-1400193279", new Object[]{str, str2});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        r.g("Page_IM_ChatDetail", "Input_Click_Event", "imconversation", null, null, aVar, 24);
    }

    @JvmStatic
    public static final void c(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454775175")) {
            iSurgeon.surgeon$dispatch("454775175", new Object[]{str, str2, Boolean.valueOf(z)});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        aVar.put("toShow", String.valueOf(z));
        r.g("Page_IM_ChatDetail", "Menu_Plus_Clk", "imconversation", null, null, aVar, 24);
    }

    @JvmStatic
    public static final void d(@Nullable String str, @Nullable String str2, @NotNull ExtendVO extendVO) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893935759")) {
            iSurgeon.surgeon$dispatch("1893935759", new Object[]{str, str2, extendVO});
            return;
        }
        i.f(extendVO, "extend");
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        if (extendVO.isLocalData) {
            aVar.put("actionId", extendVO.action);
            str3 = RemoteExtendTool.TYPE_LOCAL;
        } else {
            RemoteExtendTool remoteExtendTool = extendVO.remoteExtendTool;
            String str4 = remoteExtendTool != null ? remoteExtendTool.type : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = remoteExtendTool != null ? remoteExtendTool.actionId : null;
            aVar.put("actionId", str5 != null ? str5 : "");
            str3 = str4;
        }
        aVar.put("type", str3);
        r.g("Page_IM_ChatDetail", "Extend_Tool_Clk", "imconversation", str3, null, aVar, 16);
    }

    @JvmStatic
    public static final void e(@Nullable String str, @Nullable String str2, @NotNull QuickReplyInfo quickReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992585885")) {
            iSurgeon.surgeon$dispatch("-992585885", new Object[]{str, str2, quickReplyInfo});
            return;
        }
        i.f(quickReplyInfo, "info");
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        String actionCode = quickReplyInfo.getActionCode();
        if (actionCode == null) {
            actionCode = "";
        }
        aVar.put("actionCode", actionCode);
        String href = quickReplyInfo.getHref();
        aVar.put("actionUrl", href != null ? href : "");
        r.g("Page_IM_ChatDetail", "Button_Keyword_Clk", "imconversation", quickReplyInfo.getActionType(), null, aVar, 16);
    }

    @JvmStatic
    public static final void f(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063963967")) {
            iSurgeon.surgeon$dispatch("1063963967", new Object[]{str, str2});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        r.g("Page_IM_ChatDetail", "Send_Click_Event", "imconversation", null, null, aVar, 24);
    }

    @JvmStatic
    public static final void g(@NotNull ConversationViewModel conversationViewModel, @NotNull ConversationDO conversationDO, @Nullable TwoWeekHelper twoWeekHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171640279")) {
            iSurgeon.surgeon$dispatch("-1171640279", new Object[]{conversationViewModel, conversationDO, twoWeekHelper});
            return;
        }
        i.f(conversationViewModel, Constants.KEY_MODEL);
        androidx.collection.a aVar = new androidx.collection.a(5);
        h.b(conversationDO, aVar);
        aVar.put("unreadCount", String.valueOf(conversationViewModel.unReadNum));
        aVar.put("remindType", conversationViewModel.isRemind ? "number" : "dot");
        if (twoWeekHelper != null) {
            aVar.put("blockType", twoWeekHelper.isOver2Weeks(conversationViewModel) ? "largerThan2Weeks" : "lessThan2Weeks");
        }
        r.g("Page_IM_ChatList", (twoWeekHelper == null || !twoWeekHelper.isOver2Weeks(conversationViewModel)) ? "Conv_In_N_Clk" : "Conv_Out_N_Clk", "im", null, null, aVar, 24);
    }

    @JvmStatic
    public static final void h(@Nullable String str, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "680633480")) {
            iSurgeon.surgeon$dispatch("680633480", new Object[]{map, str});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (map != null) {
            aVar.putAll(map);
        }
        aVar.put("text", str);
        r.g("Page_IM_ChatDetail", "Message_Input_Window_Positive_Click", "imconversation", null, null, aVar, 24);
    }

    @JvmStatic
    @JvmOverloads
    public static final void i(@Nullable MessageVO messageVO, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006983467")) {
            iSurgeon.surgeon$dispatch("1006983467", new Object[]{messageVO, str, "item"});
        } else {
            j(messageVO, str, "item", null);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void j(@Nullable MessageVO<?> messageVO, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864674869")) {
            iSurgeon.surgeon$dispatch("1864674869", new Object[]{messageVO, str, str2, str3});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (messageVO == null) {
            aVar.put("eventName", str2);
            if (str3 != null) {
                aVar.put("points", str3);
            }
            r.e("Page_IM_ChatDetail", "Msg_Clk", "imconversation", "null", str, aVar);
            return;
        }
        Object obj = messageVO.tag;
        MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
        if (messageDO != null) {
            z.b(messageDO, aVar);
        }
        aVar.put("renderType", str == null ? "unknown" : str);
        String str4 = messageVO.type;
        if (str4 == null) {
            str4 = "";
        }
        aVar.put("messageType", str4);
        aVar.put("eventName", str2);
        if (str3 != null) {
            aVar.put("points", str3);
        }
        r.e("Page_IM_ChatDetail", "Msg_Clk", "imconversation", String.valueOf(Integer.valueOf(messageVO.dataType)), str, aVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void k(@Nullable MessageVO messageVO, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762320185")) {
            iSurgeon.surgeon$dispatch("-762320185", new Object[]{messageVO, "ahe", str, str2, str3});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        if (messageVO == null) {
            aVar.put("eventName", str);
            JSONObject jSONObject = new JSONObject(2);
            if (str2 != null) {
                jSONObject.put("errorType", str2);
            }
            if (str3 != null) {
                jSONObject.put("errorMsg", str3);
            }
            String string = jSONObject.toString();
            i.e(string, "point.toString()");
            aVar.put("points", string);
            aVar.put(CommonConstant.KEY_STATUS, "error");
            r.e("Page_IM_ChatDetail", "Msg_Clk", "imconversation", null, "ahe", aVar);
            return;
        }
        Object obj = messageVO.tag;
        MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
        if (messageDO != null) {
            z.b(messageDO, aVar);
        }
        aVar.put("renderType", "ahe");
        String str4 = messageVO.type;
        if (str4 == null) {
            str4 = "";
        }
        aVar.put("messageType", str4);
        aVar.put("eventName", str);
        JSONObject jSONObject2 = new JSONObject(2);
        if (str2 != null) {
            jSONObject2.put("errorType", str2);
        }
        if (str3 != null) {
            jSONObject2.put("errorMsg", str3);
        }
        String string2 = jSONObject2.toString();
        i.e(string2, "point.toString()");
        aVar.put("points", string2);
        aVar.put(CommonConstant.KEY_STATUS, "error");
        r.e("Page_IM_ChatDetail", "Msg_Clk", "imconversation", Integer.valueOf(messageVO.dataType).toString(), "ahe", aVar);
    }

    @JvmStatic
    public static final void l(@Nullable MessageDO<?> messageDO, @NotNull String str) {
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968246645")) {
            iSurgeon.surgeon$dispatch("1968246645", new Object[]{messageDO, str});
        } else {
            r.g("Page_IM_ChatDetail", "MessageOperator_Dialog_Click_Event", "imconversation", (messageDO == null || (code = messageDO.messageCode) == null) ? null : code.getId(), str, null, 32);
        }
    }

    @JvmStatic
    public static final void m(@NotNull ConversationViewModel conversationViewModel, @NotNull ConversationDO conversationDO) {
        String string;
        Object obj;
        Object obj2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801606202")) {
            iSurgeon.surgeon$dispatch("-801606202", new Object[]{conversationViewModel, conversationDO});
            return;
        }
        i.f(conversationViewModel, Constants.KEY_MODEL);
        androidx.collection.a aVar = new androidx.collection.a(5);
        h.b(conversationDO, aVar);
        aVar.put("unreadCount", String.valueOf(conversationViewModel.unReadNum));
        aVar.put("remindType", conversationViewModel.isRemind ? "number" : "dot");
        Map<String, Object> map = conversationDO.sessionData;
        String str = (map == null || (obj2 = map.get("publicAccountId")) == null || (string2 = obj2.toString()) == null) ? "" : string2;
        Map<String, Object> map2 = conversationDO.sessionData;
        if (map2 == null || (obj = map2.get("publicAccountType")) == null || (string = obj.toString()) == null) {
            string = "";
        }
        String str2 = conversationDO.latestMessageId;
        String str3 = str2 != null ? str2 : "";
        aVar.put("publicAccountId", str);
        aVar.put("publicAccountType", string);
        aVar.put("hasUnread", String.valueOf(conversationViewModel.unReadNum > 0));
        aVar.put(RemoteMessageConst.MSGID, str3);
        r.g("Page_IM_ChatList", conversationViewModel.isMergeAccount ? "im_list_merged_imba_clk" : "im_list_imba_clk", "im", str, null, aVar, 16);
    }

    @JvmStatic
    public static final void n(@NotNull String str, @NotNull String str2, @NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352722059")) {
            iSurgeon.surgeon$dispatch("-1352722059", new Object[]{str, str2, "()", exc});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        aVar.put("methodParameters", "()");
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        aVar.put(ErrorResponseData.JSON_ERROR_MESSAGE, message);
        aVar.put("errorStack", kotlin.b.b(exc));
        com.lazada.msg.ui.util.a.a(str, str2, exc.getClass().getSimpleName(), aVar);
    }

    @JvmStatic
    public static final void o(@NotNull MessageVO<?> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240957833")) {
            iSurgeon.surgeon$dispatch("-1240957833", new Object[]{messageVO});
            return;
        }
        androidx.collection.a aVar = new androidx.collection.a();
        Object obj = messageVO.tag;
        MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
        if (messageDO != null) {
            z.b(messageDO, aVar);
        }
        aVar.put("renderType", "unknown");
        String str = messageVO.type;
        if (str == null) {
            str = "";
        }
        aVar.put("messageType", str);
        r.b("Page_IM_ChatDetail", "im_msg_card_error_display", "imconversation", String.valueOf(messageVO.dataType), null, aVar, 16);
    }

    @JvmStatic
    public static final void p(@Nullable String str, @Nullable String str2, @NotNull ExtendVO extendVO) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028121526")) {
            iSurgeon.surgeon$dispatch("-1028121526", new Object[]{str, str2, extendVO});
            return;
        }
        i.f(extendVO, "extend");
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        if (extendVO.isLocalData) {
            aVar.put("actionId", extendVO.action);
            str3 = RemoteExtendTool.TYPE_LOCAL;
        } else {
            RemoteExtendTool remoteExtendTool = extendVO.remoteExtendTool;
            String str4 = remoteExtendTool != null ? remoteExtendTool.type : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = remoteExtendTool != null ? remoteExtendTool.actionId : null;
            aVar.put("actionId", str5 != null ? str5 : "");
            str3 = str4;
        }
        aVar.put("type", str3);
        r.d("Page_IM_ChatDetail", "Extend_Tool_Exp", "imconversation", str3, null, aVar, 80);
    }

    @JvmStatic
    public static final void q(@Nullable String str, @Nullable String str2, @NotNull QuickReplyInfo quickReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158711160")) {
            iSurgeon.surgeon$dispatch("-158711160", new Object[]{str, str2, quickReplyInfo});
            return;
        }
        i.f(quickReplyInfo, "info");
        androidx.collection.a aVar = new androidx.collection.a();
        if (str == null) {
            str = "";
        }
        aVar.put("targetAccountId", str);
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("conversationId", str2);
        String actionCode = quickReplyInfo.getActionCode();
        if (actionCode == null) {
            actionCode = "";
        }
        aVar.put("actionCode", actionCode);
        String href = quickReplyInfo.getHref();
        aVar.put("actionUrl", href != null ? href : "");
        r.d("Page_IM_ChatDetail", "Button_Keyword_Exp", "imconversation", quickReplyInfo.getActionType(), null, aVar, 80);
    }

    @JvmStatic
    public static final void r(@NotNull ConversationViewModel conversationViewModel, @NotNull ConversationDO conversationDO, @NotNull TwoWeekHelper twoWeekHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248271012")) {
            iSurgeon.surgeon$dispatch("248271012", new Object[]{conversationViewModel, conversationDO, twoWeekHelper});
            return;
        }
        i.f(conversationViewModel, Constants.KEY_MODEL);
        i.f(conversationDO, "conversationDO");
        i.f(twoWeekHelper, "twoWeekHelper");
        androidx.collection.a aVar = new androidx.collection.a(5);
        h.b(conversationDO, aVar);
        aVar.put("unreadCount", String.valueOf(conversationViewModel.unReadNum));
        aVar.put("remindType", conversationViewModel.isRemind ? "number" : "dot");
        aVar.put("blockType", twoWeekHelper.isOver2Weeks(conversationViewModel) ? "largerThan2Weeks" : "lessThan2Weeks");
        r.d("Page_IM_ChatList", twoWeekHelper.isOver2Weeks(conversationViewModel) ? "Conv_Out_N_Exp" : "Conv_In_N_Exp", "im", null, null, aVar, 88);
    }

    @JvmStatic
    public static final void s(@NotNull ConversationViewModel conversationViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044220191")) {
            iSurgeon.surgeon$dispatch("2044220191", new Object[]{conversationViewModel});
            return;
        }
        i.f(conversationViewModel, Constants.KEY_MODEL);
        Object obj = conversationViewModel.obj;
        ConversationDO conversationDO = obj instanceof ConversationDO ? (ConversationDO) obj : null;
        androidx.collection.a aVar = new androidx.collection.a(5);
        if (conversationDO != null) {
            h.b(conversationDO, aVar);
        }
        aVar.put("unreadCount", String.valueOf(conversationViewModel.unReadNum));
        aVar.put("remindType", conversationViewModel.isRemind ? "number" : "dot");
        String str = conversationViewModel.storeTag;
        i.e(str, "model.storeTag");
        aVar.put("tagType", str);
        String str2 = conversationViewModel.storeTagType;
        i.e(str2, "model.storeTagType");
        aVar.put("storeTagType", str2);
        r.d("Page_IM_ChatList", "ShopState_Exposure_Event", "im", null, null, aVar, 88);
    }

    @JvmStatic
    public static final void t(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183196768")) {
            iSurgeon.surgeon$dispatch("1183196768", new Object[]{map});
        } else {
            r.d("Page_IM_ChatDetail", "Message_Input_Window_Exp", "imconversation", null, null, map, 88);
        }
    }

    @JvmStatic
    public static final void u(@NotNull MessageVO<?> messageVO, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743862022")) {
            iSurgeon.surgeon$dispatch("743862022", new Object[]{messageVO, str});
            return;
        }
        i.f(messageVO, "messageVO");
        androidx.collection.a aVar = new androidx.collection.a();
        Object obj = messageVO.tag;
        MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
        if (messageDO != null) {
            z.b(messageDO, aVar);
        }
        aVar.put("renderType", str == null ? "unknown" : str);
        String str2 = messageVO.type;
        if (str2 == null) {
            str2 = "";
        }
        aVar.put("messageType", str2);
        String str3 = messageVO.templateData;
        aVar.put("tempData", str3 != null ? str3 : "");
        r.d("Page_IM_ChatDetail", "Msg_Exp", "imconversation", String.valueOf(messageVO.dataType), str, aVar, 64);
    }

    @JvmStatic
    public static final void v(@Nullable MessageDO<?> messageDO) {
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075475600")) {
            iSurgeon.surgeon$dispatch("2075475600", new Object[]{messageDO});
        } else {
            r.d("Page_IM_ChatDetail", "MessageOperator_Dialog_Exposure_Event", "imconversation", (messageDO == null || (code = messageDO.messageCode) == null) ? null : code.getId(), null, null, 112);
        }
    }

    @JvmStatic
    public static final void w(@NotNull ConversationViewModel conversationViewModel, @Nullable ConversationDO conversationDO, @Nullable TwoWeekHelper twoWeekHelper) {
        String string;
        Map<String, Object> map;
        Object obj;
        Map<String, Object> map2;
        Object obj2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513513809")) {
            iSurgeon.surgeon$dispatch("-1513513809", new Object[]{conversationViewModel, conversationDO, twoWeekHelper});
            return;
        }
        i.f(conversationViewModel, Constants.KEY_MODEL);
        androidx.collection.a aVar = new androidx.collection.a(5);
        if (conversationDO != null) {
            h.b(conversationDO, aVar);
        }
        aVar.put("unreadCount", String.valueOf(conversationViewModel.unReadNum));
        aVar.put("remindType", conversationViewModel.isRemind ? "number" : "dot");
        if (twoWeekHelper != null) {
            aVar.put("blockType", twoWeekHelper.isOver2Weeks(conversationViewModel) ? "largerThan2Weeks" : "lessThan2Weeks");
        }
        String str = (conversationDO == null || (map2 = conversationDO.sessionData) == null || (obj2 = map2.get("publicAccountId")) == null || (string2 = obj2.toString()) == null) ? "" : string2;
        if (conversationDO == null || (map = conversationDO.sessionData) == null || (obj = map.get("publicAccountType")) == null || (string = obj.toString()) == null) {
            string = "";
        }
        String str2 = conversationDO != null ? conversationDO.latestMessageId : null;
        String str3 = str2 != null ? str2 : "";
        aVar.put("publicAccountId", str);
        aVar.put("publicAccountType", string);
        aVar.put("hasUnread", String.valueOf(conversationViewModel.unReadNum > 0));
        aVar.put(RemoteMessageConst.MSGID, str3);
        r.d("Page_IM_ChatList", conversationViewModel.isMergeAccount ? "im_list_merged_imba_exp" : "im_list_imba_exp", "im", str, null, aVar, 80);
    }
}
