package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.orm_common.model.MessageModelDao;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.udm.condition.AndCondition;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.OperatorCondition;
import com.taobao.message.ripple.udm.condition.OperatorEnum;
import com.taobao.message.ripple.udm.condition.OrCondition;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageCodeConditionBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Condition buildByCodeList(@NonNull List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229305137")) {
            return (Condition) iSurgeon.surgeon$dispatch("1229305137", new Object[]{list});
        }
        OrCondition orCondition = new OrCondition();
        for (Code code : list) {
            String messageId = MessageCodeConverter.getMessageId(code);
            String clientId = MessageCodeConverter.getClientId(code);
            if (!TextUtils.isEmpty(messageId) || !TextUtils.isEmpty(clientId)) {
                orCondition.addCondition(TextUtils.isEmpty(messageId) ? !TextUtils.isEmpty(clientId) ? getClientCodeAndStatusCondition(clientId) : null : getMsgIdCondition(messageId));
            }
        }
        return orCondition;
    }

    public static Condition buildByMessageList(@NonNull List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587010295")) {
            return (Condition) iSurgeon.surgeon$dispatch("-1587010295", new Object[]{list});
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            if (message.getMessageCode() != null) {
                arrayList.add(message.getMessageCode());
            }
        }
        return buildByCodeList(arrayList);
    }

    private static Condition getClientCodeAndStatusCondition(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839700774")) {
            return (Condition) iSurgeon.surgeon$dispatch("-839700774", new Object[]{str});
        }
        AndCondition andCondition = new AndCondition();
        e eVar = MessageModelDao.Properties.ClientCode;
        OperatorEnum operatorEnum = OperatorEnum.EQUAL;
        OperatorCondition operatorCondition = new OperatorCondition(eVar, operatorEnum, str);
        OrCondition orCondition = new OrCondition();
        e eVar2 = MessageModelDao.Properties.Status;
        orCondition.addCondition(new OperatorCondition(eVar2, operatorEnum, 11), new OperatorCondition(eVar2, operatorEnum, 12), new OperatorCondition(eVar2, operatorEnum, 13));
        andCondition.addCondition(operatorCondition, orCondition);
        return andCondition;
    }

    private static Condition getMsgIdCondition(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1664480091") ? (Condition) iSurgeon.surgeon$dispatch("-1664480091", new Object[]{str}) : new OperatorCondition(MessageModelDao.Properties.MessageId, OperatorEnum.EQUAL, str);
    }
}
