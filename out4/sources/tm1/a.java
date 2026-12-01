package tm1;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chattingReport.bean.RemoteExtendTool;
import com.lazada.msg.ui.component.combinepanel.GetBCIMBottomPlusMenuRequest;
import com.lazada.msg.ui.component.inputpanel.InputPanelPresenter;
import com.lazada.msg.ui.component.translationpanel.h;
import com.lazada.msg.ui.data.model.selectAddress.SelectContentInfo;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.lazada.msg.ui.util.m0;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IBaseConnectionAdapter;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.BasePresenter;
import com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter;
import com.taobao.message.opensdk.component.msgflow.MessageFlowView;
import com.taobao.message.opensdk.component.panel.ExtendToolConverter;
import com.taobao.message.opensdk.component.panel.MessageInputStateEnum;
import com.taobao.message.opensdk.component.panel.helper.ActionEventHelper;
import com.taobao.message.opensdk.component.panel.helper.ActionHandler;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.util.UiUtils;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import dp1.j;
import dp1.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mo1.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements BasePresenter, EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public sm1.b a;
    public InputPanelPresenter b;
    public h c;
    public ActionEventHelper d;
    public MessageFlowPresenter e;
    public List<ExtendVO> f;
    public MessageListFragment g;
    public MessageFlowView h;
    public String i;
    public Context j;
    public String k;
    public ArrayList<InputPanelPresenter.b> l;

    /* JADX INFO: renamed from: tm1.a$a, reason: collision with other inner class name */
    public class C0129a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Event a;

        public C0129a(Event event) {
            this.a = event;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1609473347")) {
                iSurgeon.surgeon$dispatch("1609473347", new Object[]{this});
                return;
            }
            Object obj = this.a.object;
            if (obj != null) {
                String str = (String) obj;
                a aVar = a.this;
                aVar.a.getInputPanel().setInputText(str);
                aVar.a.getInputPanel().setInputSelection(str.length(), str.length());
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "6916588")) {
                iSurgeon.surgeon$dispatch("6916588", new Object[]{this});
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69160525")) {
                iSurgeon.surgeon$dispatch("-69160525", new Object[]{this});
            } else {
                a.this.d((String) this.a.object);
            }
        }
    }

    public static class b implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<a> a;

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1467986531")) {
                iSurgeon.surgeon$dispatch("-1467986531", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            a aVar = this.a.get();
            if (aVar != null) {
                a.a(aVar, i, map);
            }
        }
    }

    public static void a(a aVar, int i, Map map) {
        sm1.b bVar = aVar.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-105132059")) {
            iSurgeon.surgeon$dispatch("-105132059", new Object[]{aVar, Integer.valueOf(i), map});
            return;
        }
        if (200 == i) {
            String str = (String) map.get("responseData");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                List<ExtendVO> vOFromRemote = ExtendToolConverter.toVOFromRemote(JSON.parseArray(new JSONObject(str).optJSONArray("result").toString(), RemoteExtendTool.class));
                aVar.f = vOFromRemote;
                bVar.setExtendData(vOFromRemote);
                bVar.refreshToolsPanel();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public final void b(MessageInputStateEnum messageInputStateEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819615170")) {
            iSurgeon.surgeon$dispatch("-819615170", new Object[]{this, messageInputStateEnum});
        } else {
            this.a.hideBottomViewExcept(messageInputStateEnum);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326917342")) {
            iSurgeon.surgeon$dispatch("-1326917342", new Object[]{this});
            return;
        }
        GetBCIMBottomPlusMenuRequest getBCIMBottomPlusMenuRequest = new GetBCIMBottomPlusMenuRequest();
        getBCIMBottomPlusMenuRequest.setTargetAccountId(this.i);
        IBaseConnectionAdapter connection = ConnectionAdapterManager.instance().getConnection(1);
        Map<String, Object> requestMap = getBCIMBottomPlusMenuRequest.toRequestMap();
        b bVar = new b();
        bVar.a = new WeakReference<>(this);
        connection.asyncRequest(requestMap, bVar);
    }

    public final void d(String str) {
        String translationEditText;
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460878127")) {
            iSurgeon.surgeon$dispatch("460878127", new Object[]{this, str});
            return;
        }
        if (str == null || str.trim().length() <= 0) {
            Toast.makeText(Env.getApplication(), "不能发送空消息", 0).show();
            return;
        }
        sm1.b bVar = this.a;
        if (!bVar.isShowTranslationView() || bVar.getTranslationPanel() == null) {
            translationEditText = null;
            map = null;
        } else {
            translationEditText = bVar.getTranslationPanel().getTranslationEditText();
            map = new HashMap();
            String str2 = this.i;
            Context context = this.j;
            map.put("sourceTextLang", m0.a(context, str2));
            map.put("tranxTextLang", m0.b(context, this.i));
        }
        MessageDO messageDOE = hp1.a.e(str, translationEditText, map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageDOE);
        this.g.H(arrayList);
        if (Env.isDebug()) {
            MessageLog.d("MessagePanelPresenter", "onSendMessage_Text  messageDOs=" + arrayList.toString() + "  senderAccountType=" + messageDOE.senderAccountType + " senderId=" + messageDOE.senderId);
        }
    }

    public final /* synthetic */ void destroy() {
        tr1.a.a(this);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113938535")) {
            iSurgeon.surgeon$dispatch("-1113938535", new Object[]{this});
        } else {
            c();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909656758")) {
            iSurgeon.surgeon$dispatch("-909656758", new Object[]{this});
            return;
        }
        h hVar = this.c;
        if (hVar != null) {
            hVar.c();
            InputPanelPresenter inputPanelPresenter = this.b;
            if (inputPanelPresenter == null || inputPanelPresenter.b() == null) {
                return;
            }
            String string = inputPanelPresenter.b().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            hVar.d(string);
        }
    }

    public final void g(String str, ActionHandler actionHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188576326")) {
            iSurgeon.surgeon$dispatch("1188576326", new Object[]{this, str, actionHandler});
        } else {
            this.d.registerActionHandler(str, actionHandler);
        }
    }

    public final void h(SelectContentInfo selectContentInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428905727")) {
            iSurgeon.surgeon$dispatch("-428905727", new Object[]{this, selectContentInfo});
        } else {
            i("select_address", selectContentInfo);
        }
    }

    public final void i(String str, SelectContentInfo selectContentInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527972798")) {
            iSurgeon.surgeon$dispatch("1527972798", new Object[]{this, str, selectContentInfo});
        } else {
            if (this.f == null || TextUtils.isEmpty(str)) {
                return;
            }
            ActionEventHelper.ActionEvent actionEvent = new ActionEventHelper.ActionEvent(str);
            ((Event) actionEvent).ext = selectContentInfo;
            this.d.dispatchAction(actionEvent);
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158307606")) {
            iSurgeon.surgeon$dispatch("1158307606", new Object[]{this, str});
        } else {
            this.i = str;
            c();
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090497333")) {
            iSurgeon.surgeon$dispatch("1090497333", new Object[]{this, str});
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779367785")) {
            iSurgeon.surgeon$dispatch("-1779367785", new Object[]{this, str});
        } else {
            this.k = str;
        }
    }

    public final void m(MessageFlowPresenter messageFlowPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255656193")) {
            iSurgeon.surgeon$dispatch("-255656193", new Object[]{this, messageFlowPresenter});
        } else {
            this.e = messageFlowPresenter;
        }
    }

    public final void n(com.lazada.msg.ui.fragment.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733327049")) {
            iSurgeon.surgeon$dispatch("-733327049", new Object[]{this, hVar});
        } else {
            this.l.add(hVar);
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615177812")) {
            iSurgeon.surgeon$dispatch("-615177812", new Object[]{this});
        } else {
            i("photo", null);
        }
    }

    public final boolean onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751506999")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1751506999", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        ArrayList<InputPanelPresenter.b> arrayList = this.l;
        switch (str) {
            case "click_translation_icon":
                h hVar = this.c;
                if (hVar != null) {
                    String str2 = (String) event.object;
                    boolean zEquals = TextUtils.equals("1", str2);
                    sm1.b bVar = this.a;
                    if (zEquals && bVar.getTranslationPanel() == null) {
                        bVar.inflateTranslationPanel();
                    }
                    hVar.f(bVar.getTranslationPanel());
                    hVar.e(str2);
                }
                this.h.notifyDataSetChanged(false);
                break;
            case "input_focus_changed":
                Boolean bool = (Boolean) event.object;
                boolean zBooleanValue = bool.booleanValue();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-104308096")) {
                    iSurgeon2.surgeon$dispatch("-104308096", new Object[]{this, bool});
                    break;
                } else {
                    if (arrayList != null && arrayList.size() > 0) {
                        Iterator<InputPanelPresenter.b> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().a(InputPanelPresenter.PanelType.KEYBOARD, zBooleanValue);
                        }
                    }
                    break;
                }
                break;
            case "click_keyboard_send":
                if (TextUtils.isEmpty(this.i)) {
                    SessionIdDiagnostics.record("digest_send", "TARGET_NOT_READY");
                }
                c.c().b(this.j, (String) event.object, this.e.getMessageList(), this.i, this.k, new C0129a(event));
                break;
            case "click_extend_tool":
                if (!UiUtils.isFastDoubleClick()) {
                    Integer num = (Integer) event.arg0;
                    num.getClass();
                    ExtendVO extendVO = (ExtendVO) event.object;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-574009562")) {
                        iSurgeon3.surgeon$dispatch("-574009562", new Object[]{this, num, extendVO});
                    } else if (extendVO != null) {
                        boolean z = extendVO.isLocalData;
                        ActionEventHelper actionEventHelper = this.d;
                        if (!z) {
                            RemoteExtendTool remoteExtendTool = extendVO.remoteExtendTool;
                            if (remoteExtendTool != null) {
                                if (!RemoteExtendTool.TYPE_LOCAL.equals(remoteExtendTool.type)) {
                                    if (RemoteExtendTool.TYPE_SERVER.equals(remoteExtendTool.type)) {
                                        ActionEventHelper.ActionEvent actionEvent = new ActionEventHelper.ActionEvent(remoteExtendTool.type);
                                        ((Event) actionEvent).ext = extendVO;
                                        actionEvent.url(remoteExtendTool.actionUrl);
                                        actionEventHelper.dispatchAction(actionEvent);
                                    }
                                } else if (!TextUtils.isEmpty(remoteExtendTool.actionId)) {
                                    ActionEventHelper.ActionEvent actionEvent2 = new ActionEventHelper.ActionEvent(remoteExtendTool.actionId);
                                    ((Event) actionEvent2).ext = extendVO;
                                    actionEventHelper.dispatchAction(actionEvent2);
                                }
                            }
                        } else {
                            ActionEventHelper.ActionEvent actionEvent3 = new ActionEventHelper.ActionEvent(extendVO.action);
                            ((Event) actionEvent3).ext = extendVO;
                            actionEventHelper.dispatchAction(actionEvent3);
                        }
                    }
                    break;
                }
                break;
            case "extend_panel":
                Boolean bool2 = (Boolean) event.object;
                boolean zBooleanValue2 = bool2.booleanValue();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "883573655")) {
                    iSurgeon4.surgeon$dispatch("883573655", new Object[]{this, bool2});
                    break;
                } else {
                    if (arrayList != null && arrayList.size() > 0) {
                        Iterator<InputPanelPresenter.b> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            it2.next().a(InputPanelPresenter.PanelType.MORE, zBooleanValue2);
                        }
                    }
                    break;
                }
                break;
            case "click_expression":
                ExpressionInfo expressionInfo = (ExpressionInfo) event.object;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-634700795")) {
                    iSurgeon5.surgeon$dispatch("-634700795", new Object[]{this, expressionInfo});
                    break;
                } else {
                    MessageDO messageDOA = hp1.a.a(expressionInfo.getKey(), expressionInfo.getImgUrl());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(messageDOA);
                    this.g.H(arrayList2);
                    break;
                }
                break;
            case "express_panel_changed":
                Boolean bool3 = (Boolean) event.object;
                boolean zBooleanValue3 = bool3.booleanValue();
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1920027360")) {
                    iSurgeon6.surgeon$dispatch("1920027360", new Object[]{this, bool3});
                    break;
                } else {
                    if (arrayList != null && arrayList.size() > 0) {
                        Iterator<InputPanelPresenter.b> it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            it3.next().a(InputPanelPresenter.PanelType.EXPRESS, zBooleanValue3);
                        }
                    }
                    break;
                }
                break;
        }
        this.b.onEvent(event);
        return false;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349263623")) {
            iSurgeon.surgeon$dispatch("1349263623", new Object[]{this});
        } else {
            i("album", null);
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520046050")) {
            iSurgeon.surgeon$dispatch("-520046050", new Object[]{this});
        } else {
            i("video", null);
        }
    }

    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948266998")) {
            iSurgeon.surgeon$dispatch("1948266998", new Object[]{this});
            return;
        }
        this.b.start();
        List<ExtendVO> vo = ExtendToolConverter.toVO(((j) m.a().b(j.class)).i());
        this.f = vo;
        sm1.b bVar = this.a;
        bVar.setExtendData(vo);
        bVar.refreshToolsPanel();
        c();
        bVar.setExpressionData(ExpressionManager.getInstance().getExpressionTabs());
        bVar.refreshExpressPanel();
    }

    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352738736")) {
            iSurgeon.surgeon$dispatch("352738736", new Object[]{this});
            return;
        }
        InputPanelPresenter inputPanelPresenter = this.b;
        inputPanelPresenter.getClass();
        tr1.a.b(inputPanelPresenter);
    }
}
