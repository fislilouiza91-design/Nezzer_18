package xo1;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.v;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.CardType;
import com.lazada.msg.ui.notification.PushClickReceiver;
import com.lazada.msg.ui.util.h;
import com.lazada.msg.ui.util.h0;
import com.lazada.msg.ui.util.s;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.platform.convert.SessionConverter;
import com.taobao.message.profile.DataSourceManager;
import com.taobao.message.profile.datasource.AccountDatasource;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends cp1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Code e;
    public Message f;
    public Account g;
    public ConversationDO h;

    @Override // cp1.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212392515")) {
            iSurgeon.surgeon$dispatch("212392515", new Object[]{this});
            return;
        }
        Application application = Env.getApplication();
        Intent intentCreateIntent = PushClickReceiver.createIntent(application);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-585625721")) {
            iSurgeon2.surgeon$dispatch("-585625721", new Object[]{this, intentCreateIntent});
        } else {
            MessageLog.d("PushClickDelegateNotifi", "putIntentSendParam: ");
            HashMap map = new HashMap();
            map.put("fromCode", "push");
            intentCreateIntent.putExtra("sendMessageExt", map);
            ConversationDO conversationDOF = f();
            String strD = h.d(conversationDOF);
            if (!TextUtils.isEmpty(strD)) {
                intentCreateIntent.putExtra("key_notification_jump_url", strD);
            }
            Account accountE = e();
            Message message = this.f;
            if (accountE != null) {
                intentCreateIntent.putExtra("accountType", accountE.getAccountType());
                intentCreateIntent.putExtra("accountId", accountE.getAccountId());
            } else if (conversationDOF != null) {
                intentCreateIntent.putExtra("conversationDO", conversationDOF);
            } else if (Env.isDebug()) {
                throw new IllegalStateException("message->" + message + "; both account and conversationDO are empty");
            }
            String messageId = MessageCodeConverter.getMessageId(message.getSessionCode());
            intentCreateIntent.putExtra(EventConstants.EVENT_KEY_MESSAGE_CODE, MessageCodeConverter.getMessageId(message.getMessageCode()));
            intentCreateIntent.putExtra("conversationId", messageId);
            intentCreateIntent.putExtra("sessionCode", message.getSessionCode());
        }
        this.c.g = PendingIntent.getActivity(application, cp1.a.d.nextInt(CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT) + 999900, s.b(intentCreateIntent), h0.a());
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    @Override // cp1.a
    public final void c() {
        String string;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598956442")) {
            iSurgeon.surgeon$dispatch("-1598956442", new Object[]{this});
            return;
        }
        super.c();
        StringBuilder sb = new StringBuilder("assembleTickerAndContent, message = ");
        Message message = this.f;
        sb.append(message);
        MessageLog.d("PushClickDelegateNotifi", sb.toString());
        ConversationDO conversationDOF = f();
        v vVar = this.c;
        if (conversationDOF != null && !TextUtils.isEmpty(conversationDOF.title)) {
            vVar.e(conversationDOF.title);
        }
        if (TextUtils.isEmpty(message.getSummary())) {
            MessageLog.e("PushClickDelegateNotifi", "message.getSummary is empty");
        } else {
            vVar.k(message.getSummary());
            vVar.d(message.getSummary());
        }
        Account accountE = e();
        MessageLog.d("PushClickDelegateNotifi", "account = " + accountE);
        if (accountE != null) {
            if (TextUtils.isEmpty(accountE.getData())) {
                return;
            }
            try {
                String string2 = ValueUtil.getString(JSON.parseObject(accountE.getData()), "nickName");
                if (TextUtils.isEmpty(string2)) {
                    return;
                }
                vVar.e(string2);
                return;
            } catch (Exception e) {
                MessageLog.e("PushClickDelegateNotifi", e, new Object[0]);
                if (Env.isDebug()) {
                    throw new IllegalStateException(e);
                }
                return;
            }
        }
        Map ext = message.getExt();
        if (ext == null) {
            string = null;
        } else if (ext.containsKey("nickName")) {
            string = (String) ext.get("nickName");
        } else {
            JSONObject object = JSON.parseObject((String) ext.get("account"));
            if (object == null || (jSONObject = object.getJSONObject("data")) == null) {
                string = null;
            } else {
                string = jSONObject.getString("nickName");
            }
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        vVar.e(string);
    }

    @Override // cp1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "291417566") ? ((Integer) iSurgeon.surgeon$dispatch("291417566", new Object[]{this})).intValue() : this.f.getMessageCode().hashCode();
    }

    public final Account e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250902056")) {
            return (Account) iSurgeon.surgeon$dispatch("1250902056", new Object[]{this});
        }
        if (this.g == null) {
            Message message = this.f;
            AccountQueryDTO accountQueryDTO = new AccountQueryDTO(message.getSenderAccountType(), message.getSenderId());
            ArrayList arrayList = new ArrayList();
            arrayList.add(accountQueryDTO);
            DataSourceManager dataSourceManager = DataSourceManager.getInstance();
            String str = this.b;
            List accountsWithQueryDTOLocal = ((AccountDatasource) dataSourceManager.get(AccountDatasource.class, str)).getAccountsWithQueryDTOLocal(arrayList, CallContext.obtain(str));
            if (accountsWithQueryDTOLocal != null && accountsWithQueryDTOLocal.size() == 1) {
                this.g = (Account) accountsWithQueryDTOLocal.get(0);
            }
        }
        return this.g;
    }

    public final ConversationDO f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032820101")) {
            return (ConversationDO) iSurgeon.surgeon$dispatch("2032820101", new Object[]{this});
        }
        if (this.h == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f.getSessionCode());
            com.taobao.message.ripple.DataSourceManager dataSourceManager = com.taobao.message.ripple.DataSourceManager.getInstance();
            String str = this.b;
            List sessionsWithCodeList = ((SessionDatasource) dataSourceManager.get(SessionDatasource.class, str)).getSessionsWithCodeList(arrayList, CallContext.obtain(str));
            if (sessionsWithCodeList != null && sessionsWithCodeList.size() == 1) {
                ConversationDO conversationDOConvert = SessionConverter.convert((Session) sessionsWithCodeList.get(0), CallContext.obtain(str));
                this.h = conversationDOConvert;
                conversationDOConvert.code = this.e;
            }
        }
        return this.h;
    }
}
