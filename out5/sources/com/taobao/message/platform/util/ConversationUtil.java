package com.taobao.message.platform.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.profile.datasource.dataobject.Account;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConversationUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Account parseAccount(@Nullable ConversationDO conversationDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87865418")) {
            return (Account) iSurgeon.surgeon$dispatch("87865418", new Object[]{conversationDO});
        }
        if (conversationDO == null) {
            return null;
        }
        String string = ValueUtil.getString(conversationDO.extendData, "account", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                return (Account) JSON.parseObject(string, Account.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
