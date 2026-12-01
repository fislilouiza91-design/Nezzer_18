package com.taobao.agoo;

import a8.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Set;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseNotifyClick {
    private static final String TAG = "accs.BaseNotifyClick";
    private AgooFactory agooFactory;
    private Context context;
    private String msgSource;
    private NotifManager notifyManager;

    private void buildMessage(final Intent intent) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.agoo.BaseNotifyClick.1
            @Override // java.lang.Runnable
            public void run() {
                Intent intent2 = null;
                try {
                    Intent intent3 = intent;
                    if (intent3 != null) {
                        String msgByThirdPush = BaseNotifyClick.this.parseMsgByThirdPush(intent3);
                        if (TextUtils.isEmpty(msgByThirdPush) || TextUtils.isEmpty(BaseNotifyClick.this.msgSource)) {
                            ALog.e(BaseNotifyClick.TAG, "parseMsgFromNotifyListener null!!", "source", BaseNotifyClick.this.msgSource);
                        } else {
                            if (BaseNotifyClick.this.notifyManager == null) {
                                BaseNotifyClick.this.notifyManager = new NotifManager();
                            }
                            if (BaseNotifyClick.this.agooFactory == null) {
                                BaseNotifyClick.this.agooFactory = new AgooFactory();
                                BaseNotifyClick.this.agooFactory.init(BaseNotifyClick.this.context, BaseNotifyClick.this.notifyManager, (MessageService) null);
                            }
                            Bundle bundleMsgReceiverPreHandler = BaseNotifyClick.this.agooFactory.msgReceiverPreHandler(msgByThirdPush.getBytes("UTF-8"), BaseNotifyClick.this.msgSource, (TaoBaseService.ExtraInfo) null, false);
                            String string = bundleMsgReceiverPreHandler.getString("body");
                            ALog.i(BaseNotifyClick.TAG, "begin parse EncryptedMsg", new Object[0]);
                            String encryptedMsg = AgooFactory.parseEncryptedMsg(string);
                            if (TextUtils.isEmpty(encryptedMsg)) {
                                ALog.e(BaseNotifyClick.TAG, "parse EncryptedMsg fail, empty", new Object[0]);
                            } else {
                                bundleMsgReceiverPreHandler.putString("body", encryptedMsg);
                            }
                            Intent intent4 = new Intent();
                            try {
                                intent4.putExtras(bundleMsgReceiverPreHandler);
                                BaseNotifyClick.this.agooFactory.saveMsg(msgByThirdPush.getBytes("UTF-8"), "2");
                                BaseNotifyClick.this.reportClickNotifyMsg(intent4);
                                intent2 = intent4;
                            } catch (Throwable th) {
                                intent2 = intent4;
                                th = th;
                                try {
                                    ALog.e(BaseNotifyClick.TAG, "buildMessage", th, new Object[0]);
                                    try {
                                        BaseNotifyClick.this.onMessage(intent2);
                                        return;
                                    } catch (Throwable th2) {
                                        ALog.e(BaseNotifyClick.TAG, "onMessage", th2, new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        BaseNotifyClick.this.onMessage(intent2);
                                    } catch (Throwable th4) {
                                        ALog.e(BaseNotifyClick.TAG, "onMessage", th4, new Object[0]);
                                    }
                                    throw th3;
                                }
                            }
                        }
                    }
                    try {
                        BaseNotifyClick.this.onMessage(intent2);
                    } catch (Throwable th5) {
                        ALog.e(BaseNotifyClick.TAG, "onMessage", th5, new Object[0]);
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String parseMsgByThirdPush(Intent intent) {
        String msgFromIntent;
        Set<BaseNotifyClickActivity.INotifyListener> set = BaseNotifyClickActivity.notifyListeners;
        if (set == null || set.size() <= 0) {
            ALog.e(TAG, "no impl, try use default impl to parse intent!", new Object[0]);
            BaseNotifyClickActivity.INotifyListener defaultHuaweiMsgParseImpl = new DefaultHuaweiMsgParseImpl();
            msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultXiaomiMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultHonorMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultOppoMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultVivoMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultMeizuMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push error", 0.0d);
            } else {
                this.msgSource = defaultHuaweiMsgParseImpl.getMsgSource();
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push default " + this.msgSource, 0.0d);
            }
        } else {
            msgFromIntent = null;
            for (BaseNotifyClickActivity.INotifyListener iNotifyListener : BaseNotifyClickActivity.notifyListeners) {
                String msgFromIntent2 = iNotifyListener.parseMsgFromIntent(intent);
                if (!TextUtils.isEmpty(msgFromIntent2)) {
                    this.msgSource = iNotifyListener.getMsgSource();
                    msgFromIntent = msgFromIntent2;
                    break;
                }
                msgFromIntent = msgFromIntent2;
            }
        }
        ALog.i(TAG, "parseMsgByThirdPush", "result", msgFromIntent, "msgSource", this.msgSource);
        return msgFromIntent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportClickNotifyMsg(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(ProtocolConst.KEY_ID);
            String stringExtra2 = intent.getStringExtra("message_source");
            String stringExtra3 = intent.getStringExtra("report");
            String stringExtra4 = intent.getStringExtra("extData");
            MsgDO msgDO = new MsgDO();
            msgDO.msgIds = stringExtra;
            msgDO.extData = stringExtra4;
            msgDO.messageSource = stringExtra2;
            msgDO.reportStr = stringExtra3;
            msgDO.msgStatus = TaobaoConstants.MESSAGE_NOTIFY_CLICK;
            ALog.i(TAG, "reportClickNotifyMsg messageId:" + stringExtra + " source:" + stringExtra2 + " reportStr:" + stringExtra3 + " status:" + msgDO.msgStatus, new Object[0]);
            this.notifyManager.report(msgDO, (TaoBaseService.ExtraInfo) null);
        } catch (Exception e) {
            ALog.e(TAG, a.a("reportClickNotifyMsg exception: ", e), new Object[0]);
        }
    }

    public void onCreate(Context context, Intent intent) {
        ALog.i(TAG, "onCreate", new Object[0]);
        this.context = context;
        buildMessage(intent);
    }

    public abstract void onMessage(Intent intent);

    public void onNewIntent(Intent intent) {
        ALog.i(TAG, "onNewIntent", new Object[0]);
        buildMessage(intent);
    }
}
