package com.taobao.message.platform.service.impl;

import android.content.SharedPreferences;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.NodeCodeConverter;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocalNonReadNumKVStore {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "LocalNonReadNumKVStore";

    public static class LocalNonReadNumModel {
        public String externalLastMsgTime;
        public String internalLastMsgTime;
        public String localNonReadNum;
    }

    public static LocalNonReadNumModel get(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941991124")) {
            return (LocalNonReadNumModel) iSurgeon.surgeon$dispatch("-1941991124", new Object[]{str});
        }
        String customeSharedPreference = SharedPreferencesUtil.getCustomeSharedPreference(str);
        if (TextUtils.isEmpty(customeSharedPreference)) {
            return null;
        }
        try {
            return (LocalNonReadNumModel) JSON.parseObject(customeSharedPreference, LocalNonReadNumModel.class);
        } catch (Exception e) {
            MessageLog.e(TAG, e, new Object[0]);
            return null;
        }
    }

    public static String getKVKey(Code code, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-793744699")) {
            return (String) iSurgeon.surgeon$dispatch("-793744699", new Object[]{code, str});
        }
        StringBuilder sbB = v.b(str, "_");
        sbB.append(NodeCodeConverter.getNodeId(code));
        return sbB.toString();
    }

    public static boolean resetForSessionIdSwitch(String str, List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424694")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("424694", new Object[]{str, list})).booleanValue();
        }
        if (str != null && str.length() != 0 && list != null && !list.contains(null)) {
            try {
                if (Env.getApplication() == null) {
                    return false;
                }
                SharedPreferences sharedPreferences = Env.getApplication().getSharedPreferences("msgBox", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Iterator<Code> it = list.iterator();
                while (it.hasNext()) {
                    String kVKey = getKVKey(it.next(), str);
                    String string = sharedPreferences.getString(kVKey, null);
                    if (string != null) {
                        LocalNonReadNumModel localNonReadNumModel = (LocalNonReadNumModel) JSON.parseObject(string, LocalNonReadNumModel.class);
                        if (localNonReadNumModel == null) {
                            return false;
                        }
                        localNonReadNumModel.internalLastMsgTime = null;
                        localNonReadNumModel.localNonReadNum = null;
                        if (TextUtils.isEmpty(localNonReadNumModel.externalLastMsgTime)) {
                            editorEdit.remove(kVKey);
                        } else {
                            editorEdit.putString(kVKey, JSON.toJSONString(localNonReadNumModel));
                        }
                    }
                }
                return editorEdit.commit();
            } catch (Exception e) {
                SessionIdDiagnostics.exception("unread_reset", e, true);
            }
        }
        return false;
    }

    public static void save(String str, LocalNonReadNumModel localNonReadNumModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575593855")) {
            iSurgeon.surgeon$dispatch("-575593855", new Object[]{str, localNonReadNumModel});
            return;
        }
        LocalNonReadNumModel localNonReadNumModel2 = get(str);
        if (localNonReadNumModel2 == null) {
            SharedPreferencesUtil.addCustomeSharedPreferenceByCommit(str, JSON.toJSONString(localNonReadNumModel));
            return;
        }
        if (!TextUtils.equals(localNonReadNumModel2.externalLastMsgTime, localNonReadNumModel.externalLastMsgTime)) {
            localNonReadNumModel2.externalLastMsgTime = localNonReadNumModel.externalLastMsgTime;
        }
        if (!TextUtils.equals(localNonReadNumModel2.internalLastMsgTime, localNonReadNumModel.internalLastMsgTime)) {
            localNonReadNumModel2.internalLastMsgTime = localNonReadNumModel.internalLastMsgTime;
        }
        if (!TextUtils.equals(localNonReadNumModel2.localNonReadNum, localNonReadNumModel.localNonReadNum)) {
            localNonReadNumModel2.localNonReadNum = localNonReadNumModel.localNonReadNum;
        }
        SharedPreferencesUtil.addCustomeSharedPreferenceByCommit(str, JSON.toJSONString(localNonReadNumModel2));
    }
}
