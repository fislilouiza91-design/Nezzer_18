package fo1;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.ColorInt;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.nav.Nav;
import com.lazada.msg.ui.component.messageflow.message.system.SystemContent;
import com.lazada.msg.ui.component.messageflow.message.system.SystemContentPlaceholder;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.lazada.msg.ui.util.ActionType;
import com.lazada.msg.ui.util.q;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.panel.MessageInputStateEnum;
import com.taobao.message.uicommon.model.MessageVO;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nLinkClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkClickSpan.kt\ncom/lazada/msg/ui/component/messageflow/message/system/LinkClickSpan\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 ParamsHelper.kt\ncom/lazada/msg/ui/component/messageflow/action/ParamsHelper\n*L\n1#1,142:1\n470#2:143\n30#3,13:144\n30#3,13:157\n*S KotlinDebug\n*F\n+ 1 LinkClickSpan.kt\ncom/lazada/msg/ui/component/messageflow/message/system/LinkClickSpan\n*L\n42#1:143\n74#1:144,13\n86#1:157,13\n*E\n"})
public final class a extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final MessageVO<SystemContent> b;

    @NotNull
    public final SystemContentPlaceholder c;

    @NotNull
    public final tm1.a d;

    @NotNull
    public final MessageListFragment e;
    public final int f;
    public final boolean g;

    @NotNull
    public final String h;

    public a(@NotNull Context context, @NotNull MessageVO messageVO, @NotNull SystemContentPlaceholder systemContentPlaceholder, @NotNull tm1.a aVar, @NotNull MessageListFragment messageListFragment, @ColorInt int i, boolean z) {
        i.f(context, "context");
        i.f(aVar, "messagePanelPresenter");
        i.f(messageListFragment, "requestParamsProvider");
        this.a = context;
        this.b = messageVO;
        this.c = systemContentPlaceholder;
        this.d = aVar;
        this.e = messageListFragment;
        this.f = i;
        this.g = z;
        this.h = "ClickableSpan";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        Object obj;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882434266")) {
            iSurgeon.surgeon$dispatch("-882434266", new Object[]{this, view});
            return;
        }
        i.f(view, "widget");
        MessageVO<SystemContent> messageVO = this.b;
        String messageId = MessageCodeConverter.getMessageId(messageVO.code);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-92775481");
        String str = this.h;
        SystemContentPlaceholder systemContentPlaceholder = this.c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-92775481", new Object[]{this, messageVO, systemContentPlaceholder});
        } else {
            try {
                JSONObject jSONObject = systemContentPlaceholder.selectExtraInfo;
                String string = jSONObject != null ? jSONObject.getString("actionParams") : null;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("actionType", systemContentPlaceholder.selectType);
                jSONObject2.put("actionUrl", systemContentPlaceholder.actionUrlForAZ);
                jSONObject2.put("params", string);
                kp1.a.j(messageVO, "native", "link", jSONObject2.toString());
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
                MessageLog.e(str, "type: mtop_and_jump exception:" + th2);
            }
        }
        String str2 = systemContentPlaceholder.selectType;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            q qVar = q.a;
            Context context = this.a;
            MessageListFragment messageListFragment = this.e;
            tm1.a aVar = this.d;
            switch (iHashCode) {
                case -1348507020:
                    if (str2.equals("upload_photo")) {
                        aVar.p();
                        return;
                    }
                    break;
                case -1342947139:
                    if (str2.equals("upload_video")) {
                        aVar.q();
                        return;
                    }
                    break;
                case 3273774:
                    if (str2.equals(ActionType.JUMP)) {
                        if (systemContentPlaceholder.actionUrlForAZ != null) {
                            aVar.b(MessageInputStateEnum.VIEW_NONE);
                            Nav.d(context).z(systemContentPlaceholder.actionUrlForAZ);
                            return;
                        }
                        return;
                    }
                    break;
                case 3362248:
                    if (str2.equals("mtop")) {
                        try {
                            JSONObject jSONObject3 = systemContentPlaceholder.selectExtraInfo;
                            String string2 = jSONObject3 != null ? jSONObject3.getString("actionMtop") : null;
                            JSONObject jSONObject4 = systemContentPlaceholder.selectExtraInfo;
                            JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("actionParams") : null;
                            if (jSONObject5 == null) {
                                jSONObject5 = new JSONObject();
                            }
                            String strD1 = messageListFragment.D1();
                            if (messageId != null && messageId.length() != 0) {
                                jSONObject5.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageId);
                            }
                            if (strD1 != null && strD1.length() != 0) {
                                jSONObject5.put("targetAccountId", strD1);
                            }
                            qVar.b(string2, jSONObject5.toJSONString());
                            obj2 = Result.constructor-impl(l.a);
                            break;
                        } catch (Throwable th3) {
                            obj2 = Result.constructor-impl(g.a(th3));
                        }
                        Throwable th4 = Result.exceptionOrNull-impl(obj2);
                        if (th4 != null) {
                            th4.printStackTrace();
                            MessageLog.e(str, "type: mtop exception:" + th4);
                            return;
                        }
                        return;
                    }
                    break;
                case 767237923:
                    if (str2.equals("upload_camera")) {
                        aVar.o();
                        return;
                    }
                    break;
                case 1179231789:
                    if (str2.equals(ActionType.MTOP_JUMP)) {
                        try {
                            JSONObject jSONObject6 = systemContentPlaceholder.selectExtraInfo;
                            String string3 = jSONObject6 != null ? jSONObject6.getString("actionMtop") : null;
                            JSONObject jSONObject7 = systemContentPlaceholder.selectExtraInfo;
                            JSONObject jSONObject8 = jSONObject7 != null ? jSONObject7.getJSONObject("actionParams") : null;
                            if (jSONObject8 == null) {
                                jSONObject8 = new JSONObject();
                            }
                            String strD2 = messageListFragment.D1();
                            if (messageId != null && messageId.length() != 0) {
                                jSONObject8.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageId);
                            }
                            if (strD2 != null && strD2.length() != 0) {
                                jSONObject8.put("targetAccountId", strD2);
                            }
                            qVar.b(string3, jSONObject8.toJSONString());
                            obj3 = Result.constructor-impl(l.a);
                            break;
                        } catch (Throwable th5) {
                            obj3 = Result.constructor-impl(g.a(th5));
                        }
                        Throwable th6 = Result.exceptionOrNull-impl(obj3);
                        if (th6 != null) {
                            th6.printStackTrace();
                            MessageLog.e(str, "type: mtop_and_jump exception:" + th6);
                        }
                        if (systemContentPlaceholder.actionUrlForAZ != null) {
                            aVar.b(MessageInputStateEnum.VIEW_NONE);
                            Nav.d(context).z(systemContentPlaceholder.actionUrlForAZ);
                            return;
                        }
                        return;
                    }
                    break;
                case 1544803905:
                    if (str2.equals("default")) {
                        return;
                    }
                    break;
            }
        }
        if (systemContentPlaceholder.clickUnknownTip != null) {
            ToastUtil.b(Env.getApplication(), 0, systemContentPlaceholder.clickUnknownTip);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647617967")) {
            iSurgeon.surgeon$dispatch("-1647617967", new Object[]{this, textPaint});
            return;
        }
        i.f(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f);
        textPaint.setUnderlineText(this.g);
    }
}
