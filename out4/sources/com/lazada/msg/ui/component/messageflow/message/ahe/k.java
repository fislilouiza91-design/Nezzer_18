package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.app.Application;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.AuthenticationTokenClaims;
import com.lazada.msg.ui.util.r0;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Collections;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251288500")) {
            return (String) iSurgeon.surgeon$dispatch("-251288500", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, "cardType");
        return "im_ahe_".concat(str);
    }

    @JvmStatic
    @Nullable
    public static final AHETemplateItem c(@NotNull x0 x0Var, @NotNull String str, @Nullable h hVar, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376368142")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("376368142", new Object[]{x0Var, str, Boolean.TRUE, hVar, iVar});
        }
        kotlin.jvm.internal.i.f(x0Var, "engine");
        kotlin.jvm.internal.i.f(str, "msgType");
        MsgCardTemplateData msgCardTemplateDataH = mn1.a.g().h(str);
        if (msgCardTemplateDataH == null) {
            return null;
        }
        AHETemplateItem aHETemplateItemE = b.e(msgCardTemplateDataH);
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItemE);
        k kVar = a;
        if (aHETemplateItemF == null) {
            MessageLog.e("IMItemAHEHelper", "has " + msgCardTemplateDataH + " , but no template, maybe predownload error");
            HashMap map = new HashMap();
            String name = msgCardTemplateDataH.getName();
            kotlin.jvm.internal.i.e(name, "remoteTemplateData.name");
            map.put(AuthenticationTokenClaims.JSON_KEY_NAME, name);
            map.put("version", String.valueOf(msgCardTemplateDataH.getVersion()));
            String url = msgCardTemplateDataH.getUrl();
            kotlin.jvm.internal.i.e(url, "remoteTemplateData.url");
            map.put("url", url);
            r0.b("im_msg_ahe_no_template", map);
            kVar.b(aHETemplateItemE, x0Var, hVar, iVar);
            return null;
        }
        if (aHETemplateItemF.version < aHETemplateItemE.version) {
            MessageLog.e("IMItemAHEHelper", "has " + msgCardTemplateDataH + " , but template version[" + aHETemplateItemF.version + "] is low");
            HashMap map2 = new HashMap();
            String name2 = msgCardTemplateDataH.getName();
            kotlin.jvm.internal.i.e(name2, "remoteTemplateData.name");
            map2.put(AuthenticationTokenClaims.JSON_KEY_NAME, name2);
            map2.put("version", String.valueOf(msgCardTemplateDataH.getVersion()));
            String url2 = msgCardTemplateDataH.getUrl();
            kotlin.jvm.internal.i.e(url2, "remoteTemplateData.url");
            map2.put("url", url2);
            r0.b("im_msg_ahe_no_template", map2);
            kVar.b(aHETemplateItemE, x0Var, hVar, iVar);
        }
        return aHETemplateItemF;
    }

    @JvmStatic
    @Nullable
    public static final AHETemplateItem d(@NotNull x0 x0Var, @NotNull MessageVO messageVO, @Nullable h hVar, @Nullable i iVar) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099019331")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1099019331", new Object[]{x0Var, messageVO, Boolean.TRUE, hVar, iVar});
        }
        kotlin.jvm.internal.i.f(x0Var, "engine");
        kotlin.jvm.internal.i.f(messageVO, "message");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "402046510")) {
            strA = (String) iSurgeon2.surgeon$dispatch("402046510", new Object[]{messageVO});
        } else {
            String str = messageVO.type;
            kotlin.jvm.internal.i.e(str, "messageVO.type");
            strA = a(str);
        }
        return c(x0Var, strA, hVar, iVar);
    }

    public final void b(AHETemplateItem aHETemplateItem, x0 x0Var, h hVar, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991376269")) {
            iSurgeon.surgeon$dispatch("991376269", new Object[]{this, aHETemplateItem, x0Var, hVar, iVar});
            return;
        }
        Application application = Env.getApplication();
        if (application == null || com.aliexpress.service.utils.a.n(application)) {
            if (hVar == null || hVar.startDownloadForResult(aHETemplateItem)) {
                if (iVar != null) {
                    iVar.a(aHETemplateItem);
                    return;
                }
                MessageLog.d("IMItemAHEHelper", "download template: " + aHETemplateItem.name + ' ' + aHETemplateItem.version + ' ' + aHETemplateItem.templateUrl);
                x0Var.e(Collections.singletonList(aHETemplateItem));
            }
        }
    }
}
