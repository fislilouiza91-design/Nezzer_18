package com.lazada.msg.ui.util;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImTapMtopJumpEventHandler;
import com.lazada.msg.ui.data.model.ActionResult;
import com.lazada.msg.ui.data.model.ActionResultMsg;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.constant.NetworkConstants;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.MessageSyncFacade;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final q f48231a = new q();

    public static void a(int i12, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486293031")) {
            iSurgeon.surgeon$dispatch("-486293031", new Object[]{Boolean.TRUE, Integer.valueOf(i12), map});
            return;
        }
        f48231a.c(i12, map);
        if (200 == i12) {
            MessageSyncFacade.getInstance().syncByIdentifier(ConfigManager.getInstance().getLoginAdapter().getIdentifier(), 0);
        }
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357526218")) {
            iSurgeon.surgeon$dispatch("1357526218", new Object[]{this, str, str2, Boolean.TRUE});
            return;
        }
        if (str == null || str2 == null) {
            MessageLog.e(AHEImTapMtopJumpEventHandler.TAG, "actionParams is null");
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("apiName", str, "apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        mapA.put(NetworkConstants.RequestDataKey.NEED_ECODE_KEY, bool);
        mapA.put(NetworkConstants.RequestDataKey.NEED_SESSION_KEY, bool);
        mapA.put("requestData", str2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mapA, new p());
    }

    public final void c(int i12, @Nullable Map<String, ? extends Object> map) {
        Object objM197constructorimpl;
        ActionResult actionResult;
        ActionResultMsg actionResultMsg;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233231781")) {
            iSurgeon.surgeon$dispatch("-233231781", new Object[]{this, Integer.valueOf(i12), map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (i12 != 200) {
            if (i12 != 2000) {
                return;
            }
            Object obj = map.get("retMsg");
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ToastUtil.b(Env.getApplication(), 0, string);
            return;
        }
        try {
            String str = (String) map.get(NetworkConstants.ResponseDataKey.RESPONSE_DATA);
            kotlin.l lVar = null;
            if (str != null && (actionResult = (ActionResult) JSON.parseObject(str, ActionResult.class)) != null && (actionResultMsg = actionResult.result) != null) {
                if (!TextUtils.isEmpty(actionResultMsg.toastMsg)) {
                    ToastUtil.b(Env.getApplication(), 0, actionResultMsg.toastMsg);
                }
                lVar = kotlin.l.f58020a;
            }
            objM197constructorimpl = Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            yr0.b.f74869a.a("showNetworkResultTip", "exception:" + thM200exceptionOrNullimpl);
        }
    }
}
