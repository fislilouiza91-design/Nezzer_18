package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.procotol.ProtocolInfo;
import com.taobao.message.kit.procotol.ProtocolParser;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.sessionid.DigestChatSwitch;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.sessionid.SessionIdWireProtocol;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.ripple.channel.MessagePushReceiver;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.network.opensession.OpenSessionRequest;
import com.taobao.message.ripple.network.opensession.OpenSessionResponseData;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OpenSessionAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ERROR_CODE_DB = "error_openSession_db";
    private static final String ERROR_CODE_MTOP = "error_openSession_mtop";
    private static final String ERROR_CODE_OPENSESSION = "error_openSession";
    private SessionDatasource sessionDatasource;

    public OpenSessionAction(SessionDatasource sessionDatasource) {
        this.sessionDatasource = sessionDatasource;
    }

    public void action(int i, String str, int i2, GetResultListener<Session, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616687412")) {
            iSurgeon.surgeon$dispatch("1616687412", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2), getResultListener, callContext});
        } else {
            action(i, str, i2, null, getResultListener, callContext);
        }
    }

    public void action(int i, String str, int i2, String str2, final GetResultListener<Session, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345903850")) {
            iSurgeon.surgeon$dispatch("345903850", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2), str2, getResultListener, callContext});
            return;
        }
        final SessionIdPolicy.Mode modeModeFor = (!SessionIdSwitch.isEnabled() || callContext == null) ? null : SessionIdSyncDataFilter.modeFor(callContext.getIdentifier());
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        boolean z = DigestChatSwitch.isEnabled() && !zIsEmpty && modeModeFor == SessionIdPolicy.Mode.CIPHER;
        if (!zIsEmpty && !z && TextUtils.isEmpty(str)) {
            SessionIdDiagnostics.record("open_session", "DIGEST_DISABLED_WITHOUT_TARGET");
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_OPENSESSION, "digest unavailable", callContext);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str) && !z) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("toAccountId is null");
            }
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_OPENSESSION, "toAccountId is null", callContext);
                return;
            }
            return;
        }
        List<Session> sessionsWithTargetAccountInfo = z ? null : this.sessionDatasource.getSessionsWithTargetAccountInfo(i, str, i2, callContext);
        if (sessionsWithTargetAccountInfo != null && sessionsWithTargetAccountInfo.size() == 1) {
            if (getResultListener != null) {
                getResultListener.onSuccess(sessionsWithTargetAccountInfo.get(0), callContext);
                return;
            }
            return;
        }
        if (sessionsWithTargetAccountInfo != null && sessionsWithTargetAccountInfo.size() > 1) {
            if (Env.isDebug()) {
                throw new IllegalStateException("localSessions => " + sessionsWithTargetAccountInfo.toString());
            }
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_OPENSESSION, "localSessions size bigger than 1 ", callContext);
                return;
            }
            return;
        }
        String str3 = (String) a.b("open_session_api_key");
        if (TextUtils.isEmpty(str3)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("api name not registered");
            }
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_OPENSESSION, "api name not registered", callContext);
                return;
            }
            return;
        }
        if (ConfigManager.getInstance().getConfigurableInfoProvider().isDowngrade()) {
            if (getResultListener != null) {
                getResultListener.onError(ERROR_CODE_OPENSESSION, "message is downgrade", callContext);
                return;
            }
            return;
        }
        OpenSessionRequest openSessionRequest = new OpenSessionRequest();
        openSessionRequest.setAPI_NAME(str3);
        openSessionRequest.setToAccountType(i);
        openSessionRequest.setToAccountId(str);
        if (z) {
            openSessionRequest.setDigest(str2);
        }
        openSessionRequest.setSessionType(i2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(openSessionRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.ripple.datasource.impl.OpenSessionAction.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onResult(int i3, Map<String, Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1556154460")) {
                    iSurgeon2.surgeon$dispatch("-1556154460", new Object[]{this, Integer.valueOf(i3), map});
                    return;
                }
                if (200 == i3 && map != null && !map.isEmpty()) {
                    String str4 = (String) map.get("responseData");
                    if (!TextUtils.isEmpty(str4)) {
                        try {
                            String str5 = ((OpenSessionResponseData) JSON.parseObject(str4, OpenSessionResponseData.class)).session;
                            SessionIdPolicy.Mode mode = modeModeFor;
                            if (mode == SessionIdPolicy.Mode.CIPHER) {
                                Result resultNormalize = SessionIdWireProtocol.normalize(str5, mode);
                                str5 = resultNormalize.isSuccess() ? (String) resultNormalize.getData() : null;
                            }
                            Result resultProcess = ProtocolParser.process(str5);
                            if (resultProcess.isSuccess() && resultProcess.getData() != null && ((ProtocolInfo) resultProcess.getData()).bodyEntity != null && (((ProtocolInfo) resultProcess.getData()).bodyEntity instanceof Session)) {
                                Session session = (Session) ((ProtocolInfo) resultProcess.getData()).bodyEntity;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(session);
                                DBDataResult<List<Session>> dBDataResultAddSessions = OpenSessionAction.this.sessionDatasource.addSessions(arrayList, false, callContext);
                                if (dBDataResultAddSessions == null || !dBDataResultAddSessions.success) {
                                    GetResultListener getResultListener2 = getResultListener;
                                    if (getResultListener2 != null) {
                                        getResultListener2.onError(OpenSessionAction.ERROR_CODE_DB, "save to DB error", callContext);
                                        return;
                                    }
                                    return;
                                }
                                GetResultListener getResultListener3 = getResultListener;
                                if (getResultListener3 != null) {
                                    getResultListener3.onSuccess(session, callContext);
                                }
                                MsgMonitor.commitSuccess("im", RippleMonitorConstants.MONITOR_POINT_CREATE_SESSION);
                                return;
                            }
                        } catch (Exception e) {
                            MessageLog.e(MessagePushReceiver.TAG, e, new Object[0]);
                        }
                    }
                }
                GetResultListener getResultListener4 = getResultListener;
                if (getResultListener4 != null) {
                    getResultListener4.onError(OpenSessionAction.ERROR_CODE_MTOP, "mtop return failed", callContext);
                }
            }
        });
    }
}
