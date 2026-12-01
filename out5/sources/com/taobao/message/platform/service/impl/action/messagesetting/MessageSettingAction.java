package com.taobao.message.platform.service.impl.action.messagesetting;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageSettingDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.platform.mtop.getswitchlist.GetSwitchListRequest;
import com.taobao.message.platform.mtop.getswitchlist.GetSwitchListResponse;
import com.taobao.message.platform.mtop.getswitchlist.GetSwitchListResponseData;
import com.taobao.message.platform.mtop.pushswitch.PushSwitchListRequest;
import com.taobao.message.platform.mtop.pushswitch.PushSwitchListResponse;
import com.taobao.message.platform.mtop.pushswitch.PushSwitchListResponseData;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSettingAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ALL_SWITCH_TYPE = "all";
    private static final String ERROR_CODE_API_NOT_REGISTERED = "402";
    private static final String ERROR_CODE_NET_ERROR = "401";
    private static final String ERROR_CODE_NO_IDENTIFIER = "403";
    private static final String ERROR_CODE_NO_LOGIN = "400";
    private static final String ERROR_MSG_API_NOT_REGISTERED = "Api not registered";
    private static final String ERROR_MSG_NET_ERROR = "Network response error";
    private static final String ERROR_MSG_NO_IDENTIFIER = "You need set identifier in CallContext";
    private static final String ERROR_MSG_NO_LOGIN = "You need login first";
    public static final String NOTIFICATION_SWITCH_TYPE = "notification";
    public static final String ORDER_SWITCH_TYPE = "order";
    public static final String PROMOTION_SWITCH_TYPE = "promotion";
    private Map<String, List<MessageSettingDO>> memCacheDatas = new HashMap();

    private List<MessageSettingDO> getLocalDatas(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597681995")) {
            return (List) iSurgeon.surgeon$dispatch("1597681995", new Object[]{this, str});
        }
        String string = MessageSettingPreference.getString(Env.getApplication(), str + "_setting_data_key", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                List<MessageSettingDO> array = JSON.parseArray(string, MessageSettingDO.class);
                this.memCacheDatas.put(str, array);
                return array;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<MessageSettingDO> getMemCacheDatas(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-760620769") ? (List) iSurgeon.surgeon$dispatch("-760620769", new Object[]{this, str}) : this.memCacheDatas.get(str);
    }

    private MessageSettingDO getSwitchTypeEqualData(MessageSettingDO messageSettingDO, List<MessageSettingDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798607803")) {
            return (MessageSettingDO) iSurgeon.surgeon$dispatch("1798607803", new Object[]{this, messageSettingDO, list});
        }
        for (MessageSettingDO messageSettingDO2 : list) {
            if (TextUtils.equals(messageSettingDO.switchType, messageSettingDO2.switchType)) {
                return messageSettingDO2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveCacheDatas(List<MessageSettingDO> list, String str) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481535995")) {
            iSurgeon.surgeon$dispatch("481535995", new Object[]{this, list, str});
            return;
        }
        List<MessageSettingDO> list2 = this.memCacheDatas.get(str);
        if (list2 == null) {
            this.memCacheDatas.put(str, list);
            try {
                MessageSettingPreference.putString(Env.getApplication(), str + "_setting_data_key", JSON.toJSONString(list));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        for (MessageSettingDO messageSettingDO : list) {
            MessageSettingDO switchTypeEqualData = getSwitchTypeEqualData(messageSettingDO, list2);
            if (switchTypeEqualData == null) {
                list2.add(messageSettingDO);
            } else if (TextUtils.equals(messageSettingDO.switchType, ALL_SWITCH_TYPE) || messageSettingDO.version >= switchTypeEqualData.version) {
                int iIndexOf = list2.indexOf(switchTypeEqualData);
                list2.remove(switchTypeEqualData);
                list2.add(iIndexOf, messageSettingDO);
            }
            z = true;
        }
        if (z) {
            try {
                MessageSettingPreference.putString(Env.getApplication(), str + "_" + MessageSettingPreference.SETTING_DATA, JSON.toJSONString(list2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public Map<String, List<MessageSettingDO>> getMemCacheObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1328132039") ? (Map) iSurgeon.surgeon$dispatch("-1328132039", new Object[]{this}) : this.memCacheDatas;
    }

    public boolean getPushStatusBySwitchType(String str, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752326459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1752326459", new Object[]{this, str, Boolean.valueOf(z), callContext})).booleanValue();
        }
        String identifier = callContext.getIdentifier();
        List<MessageSettingDO> memCacheDatas = getMemCacheDatas(identifier);
        if (memCacheDatas == null) {
            memCacheDatas = getLocalDatas(identifier);
        }
        if (memCacheDatas != null && !memCacheDatas.isEmpty()) {
            for (MessageSettingDO messageSettingDO : memCacheDatas) {
                if (TextUtils.equals(messageSettingDO.switchType, str)) {
                    return messageSettingDO.pushStatus;
                }
            }
        }
        return z;
    }

    public void getPushSwitchData(final GetResultCacheListener<List<MessageSettingDO>, Object> getResultCacheListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337295883")) {
            iSurgeon.surgeon$dispatch("1337295883", new Object[]{this, getResultCacheListener, callContext});
            return;
        }
        final String identifier = callContext.getIdentifier();
        if (TextUtils.isEmpty(identifier)) {
            getResultCacheListener.onError(ERROR_CODE_NO_IDENTIFIER, ERROR_MSG_NO_IDENTIFIER, callContext);
            return;
        }
        List<MessageSettingDO> memCacheDatas = getMemCacheDatas(identifier);
        if (memCacheDatas == null) {
            memCacheDatas = getLocalDatas(identifier);
        }
        getResultCacheListener.onCache(memCacheDatas, callContext);
        String str = (String) ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get("message_setting_list_switch_api_key");
        if (TextUtils.isEmpty(str)) {
            getResultCacheListener.onError(ERROR_CODE_API_NOT_REGISTERED, ERROR_MSG_API_NOT_REGISTERED, callContext);
            return;
        }
        GetSwitchListRequest getSwitchListRequest = new GetSwitchListRequest();
        getSwitchListRequest.setAPI_NAME(str);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(getSwitchListRequest), GetSwitchListResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1585323610")) {
                    iSurgeon2.surgeon$dispatch("1585323610", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                } else {
                    getResultCacheListener.onError(mtopResponse.getRetCode(), mtopResponse.getRetMsg(), callContext);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                GetSwitchListResponseData getSwitchListResponseData;
                List<MessageSettingDO> list;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-961626339")) {
                    iSurgeon2.surgeon$dispatch("-961626339", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                    return;
                }
                if (!(baseOutDo instanceof GetSwitchListResponse) || (getSwitchListResponseData = (GetSwitchListResponseData) baseOutDo.getData()) == null || (list = getSwitchListResponseData.result) == null || list.isEmpty()) {
                    getResultCacheListener.onError(MessageSettingAction.ERROR_CODE_NET_ERROR, MessageSettingAction.ERROR_MSG_NET_ERROR, callContext);
                } else {
                    getResultCacheListener.onSuccess(getSwitchListResponseData.result, callContext);
                    MessageSettingAction.this.saveCacheDatas(getSwitchListResponseData.result, identifier);
                }
            }
        });
    }

    public void setMemCacheDatas(String str, List<MessageSettingDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66342107")) {
            iSurgeon.surgeon$dispatch("-66342107", new Object[]{this, str, list});
            return;
        }
        Map<String, List<MessageSettingDO>> map = this.memCacheDatas;
        if (map != null) {
            map.put(str, list);
        }
    }

    public void switchSettingBtn(String str, boolean z, long j, final GetResultListener<List<MessageSettingDO>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005593407")) {
            iSurgeon.surgeon$dispatch("-1005593407", new Object[]{this, str, Boolean.valueOf(z), Long.valueOf(j), getResultListener, callContext});
            return;
        }
        String str2 = (String) a.b("message_setting_switch_api_key");
        if (TextUtils.isEmpty(str2)) {
            getResultListener.onError(ERROR_CODE_API_NOT_REGISTERED, ERROR_MSG_API_NOT_REGISTERED, callContext);
            return;
        }
        final String identifier = callContext.getIdentifier();
        if (TextUtils.isEmpty(identifier)) {
            getResultListener.onError(ERROR_CODE_NO_IDENTIFIER, ERROR_MSG_NO_IDENTIFIER, callContext);
            return;
        }
        PushSwitchListRequest pushSwitchListRequest = new PushSwitchListRequest();
        pushSwitchListRequest.setAPI_NAME(str2);
        pushSwitchListRequest.setSwitchType(str);
        pushSwitchListRequest.setPushStatus(z ? 1L : 0L);
        pushSwitchListRequest.setVersion(j);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(pushSwitchListRequest), PushSwitchListResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-928143751")) {
                    iSurgeon2.surgeon$dispatch("-928143751", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                } else {
                    getResultListener.onError(mtopResponse.getRetCode(), mtopResponse.getRetMsg(), callContext);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                PushSwitchListResponseData data;
                List<MessageSettingDO> list;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-446105890")) {
                    iSurgeon2.surgeon$dispatch("-446105890", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                    return;
                }
                if (!(baseOutDo instanceof PushSwitchListResponse) || (data = ((PushSwitchListResponse) baseOutDo).getData()) == null || (list = data.result) == null || list.isEmpty()) {
                    getResultListener.onError(MessageSettingAction.ERROR_CODE_NET_ERROR, MessageSettingAction.ERROR_MSG_NET_ERROR, callContext);
                } else {
                    MessageSettingAction.this.saveCacheDatas(data.result, identifier);
                    getResultListener.onSuccess(MessageSettingAction.this.getMemCacheDatas(identifier), callContext);
                }
            }
        });
    }
}
