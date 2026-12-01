package com.lazada.msg.ui.component.combinepanel;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.annotation.LayoutRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.BottomQuickReplyPanel;
import com.lazada.msg.ui.component.inputpanel.InputPanel;
import com.lazada.msg.ui.component.quickreplypanel.QuickReplyPanel;
import com.lazada.msg.ui.component.translationpanel.TranslationPanel;
import com.lazada.msg.ui.component.translationpanel.q;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.SellerQuickReplyPanel;
import com.lazada.msg.ui.util.m0;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.message.kit.OpenKVStore;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.panel.ExpressionPanel;
import com.taobao.message.opensdk.component.panel.ExtendPanel;
import com.taobao.message.opensdk.component.panel.KeyBoardPanelSwitch;
import com.taobao.message.opensdk.component.panel.MessageInputStateEnum;
import com.taobao.message.opensdk.component.panel.OnExpressionPanelActionListener;
import com.taobao.message.opensdk.component.panel.adapter.ExpressionPageAdapter;
import com.taobao.message.opensdk.component.panel.adapter.ExtendPageAdapter;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.PageHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessagePanel extends LinearLayout implements sm1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String EVENT_CLICK_EXPRESSION = "click_expression";
    public static final String EVENT_CLICK_EXPRESSION_PACKAGE_CTRL = "click_expression_package_ctrl";
    public static final String EVENT_CLICK_EXTEND_TOOL = "click_extend_tool";
    public final Context a;
    public final ViewGroup b;
    public final ViewGroup c;
    public final ExpressionPanel d;
    public final ExtendPanel e;
    public final InputPanel f;
    public TranslationPanel g;
    public final BottomQuickReplyPanel h;
    public SellerQuickReplyPanel i;
    public KeyBoardPanelSwitch j;
    public List<ExpressionTab> k;
    public List<ExtendVO> l;
    public IEventDispatch m;
    public EventListener mEventListener;
    public String n;
    public String o;
    public final boolean p;
    public final QuickReplyPanel q;
    public EventListener r;
    public ExpressionPageAdapter s;
    public ExtendPageAdapter t;

    public class a implements ExpressionPageAdapter.OnExpressionItemClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onExpressionItemClick(ExpressionInfo expressionInfo, int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1579153910")) {
                iSurgeon.surgeon$dispatch("1579153910", new Object[]{this, expressionInfo, Integer.valueOf(i), Boolean.valueOf(z)});
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            if (messagePanel.mEventListener != null) {
                if (!z) {
                    Event event = new Event(MessagePanel.EVENT_CLICK_EXPRESSION, expressionInfo);
                    event.arg0 = Integer.valueOf(i);
                    messagePanel.mEventListener.onEvent(event);
                } else {
                    if (messagePanel.f == null || messagePanel.f.getChatText() == null) {
                        return;
                    }
                    int selectionStart = messagePanel.f.getChatText().getSelectionStart();
                    String key = expressionInfo.getKey();
                    Editable editableText = messagePanel.f.getChatText().getEditableText();
                    if (selectionStart < 0 || selectionStart >= editableText.length()) {
                        editableText.append((CharSequence) key);
                    } else {
                        editableText.insert(selectionStart, key);
                    }
                }
            }
        }
    }

    public class b implements OnExpressionPanelActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void OnExpressionPanelAction(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1250927074")) {
                iSurgeon.surgeon$dispatch("1250927074", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            if (messagePanel.mEventListener != null) {
                messagePanel.mEventListener.onEvent(new Event(MessagePanel.EVENT_CLICK_EXPRESSION_PACKAGE_CTRL, Integer.valueOf(i)));
            }
        }

        public final void OnExpressionPanelDeleteAction() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1925278294")) {
                iSurgeon.surgeon$dispatch("1925278294", new Object[]{this});
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            if (messagePanel.mEventListener != null) {
                messagePanel.mEventListener.onEvent(new Event(InputPanel.EVENT_REQUEST_DELETE_TEXT, (Object) null));
            }
        }
    }

    public class c implements ExtendPageAdapter.OnExtendToolselectedListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onExtendToolsSelected(int i, ExtendVO extendVO) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1303942986")) {
                iSurgeon.surgeon$dispatch("-1303942986", new Object[]{this, Integer.valueOf(i), extendVO});
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            kp1.a.d(messagePanel.n, messagePanel.o, extendVO);
            if (messagePanel.mEventListener != null) {
                Event event = new Event(MessagePanel.EVENT_CLICK_EXTEND_TOOL, extendVO);
                event.arg0 = Integer.valueOf(i);
                messagePanel.mEventListener.onEvent(event);
            }
        }
    }

    public class d implements BottomQuickReplyPanel.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-934792581")) {
                iSurgeon.surgeon$dispatch("-934792581", new Object[]{this, str});
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            String string = messagePanel.f.getInputText().toString();
            if (!TextUtils.isEmpty(string)) {
                str = android.taobao.windvane.jsbridge.api.d.b(string, str);
            }
            messagePanel.f.setInputText(str);
            try {
                messagePanel.f.getChatText().setSelection(str.length() - 1);
            } catch (Exception unused) {
            }
            messagePanel.getInputPanel().showSoftInputFromWindow((Activity) messagePanel.a);
        }
    }

    public class e implements ep1.e.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // ep1.e.c
        public final void a(List<SellerQuickReplyInfo> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1522279580")) {
                iSurgeon.surgeon$dispatch("-1522279580", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                for (int i = 0; i < list.size(); i++) {
                    arrayList.add(list.get(i).value);
                }
            }
            MessagePanel.this.h.setQuickReplyList(arrayList);
        }
    }

    public class f implements SellerQuickReplyPanel.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-275261059")) {
                iSurgeon.surgeon$dispatch("-275261059", new Object[]{this, str});
                return;
            }
            MessagePanel messagePanel = MessagePanel.this;
            messagePanel.setInputText(str);
            messagePanel.f.getChatText().setSelection(str.length());
        }
    }

    public MessagePanel(Context context) {
        this(context, null);
    }

    public final void a() {
        ExpressionPanel expressionPanel = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200343613")) {
            iSurgeon.surgeon$dispatch("200343613", new Object[]{this});
        } else {
            if (this.f.isUnClickedExpIcon() || expressionPanel.getVisibility() == 8) {
                return;
            }
            expressionPanel.setVisibility(8);
        }
    }

    public void addFloatHeadView(View view) {
        ViewGroup viewGroup = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784218558")) {
            iSurgeon.surgeon$dispatch("784218558", new Object[]{this, view});
        } else if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(view);
            viewGroup.setVisibility(0);
        }
    }

    public final void b() {
        ExtendPanel extendPanel = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981837152")) {
            iSurgeon.surgeon$dispatch("-1981837152", new Object[]{this});
        } else {
            if (this.f.isUnClickedMoreIcon() || extendPanel.getVisibility() == 8) {
                return;
            }
            extendPanel.setVisibility(8);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522458168")) {
            iSurgeon.surgeon$dispatch("1522458168", new Object[]{this});
        } else {
            if (this.f.isUnclickQuickReplyIcon()) {
                return;
            }
            this.h.setVisibility(8);
        }
    }

    public void callKeyBoard() {
        InputPanel inputPanel = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432550993")) {
            iSurgeon.surgeon$dispatch("-432550993", new Object[]{this});
            return;
        }
        try {
            if (inputPanel.getChatText() != null) {
                inputPanel.getChatText().requestFocus();
                if (getRootView() != null) {
                    ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(inputPanel.getChatText(), 0);
                }
            }
        } catch (Exception e2) {
            if (Env.isDebug()) {
                MessageLog.e("MessagePanel", e2.getMessage());
            }
        }
    }

    public void clearInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079329334")) {
            iSurgeon.surgeon$dispatch("-1079329334", new Object[]{this});
        } else {
            this.f.clearInputText();
        }
    }

    public void deleteInputChar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815229567")) {
            iSurgeon.surgeon$dispatch("-1815229567", new Object[]{this});
        } else {
            this.f.deleteInputChar();
        }
    }

    public boolean dispatch(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497537164")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("497537164", new Object[]{this, event})).booleanValue();
        }
        event.source = "MessagePanel";
        interceptDispatch(event);
        IEventDispatch iEventDispatch = this.m;
        if (iEventDispatch != null) {
            return iEventDispatch.dispatch(event);
        }
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return false;
        }
        eventListener.onEvent(event);
        return true;
    }

    public void enable(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570056497")) {
            iSurgeon.surgeon$dispatch("570056497", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else {
            this.f.enable(z, z2);
        }
    }

    public void enableCustomExpress(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136863130")) {
            iSurgeon.surgeon$dispatch("2136863130", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d.enableCustom(z);
        }
    }

    public void enableExpressBar(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112390182")) {
            iSurgeon.surgeon$dispatch("112390182", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ExpressionPanel expressionPanel = this.d;
        if (expressionPanel == null) {
            return;
        }
        expressionPanel.enableBar(z);
    }

    public void enableKeyBoardResize(Activity activity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565808234")) {
            iSurgeon.surgeon$dispatch("1565808234", new Object[]{this, activity, view});
        } else {
            this.j = KeyBoardPanelSwitch.with(activity).focusOn(this.f.getChatText()).focusWith(view).resizeOn(this.c).build();
        }
    }

    public IEventDispatch getDispatchParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "757322744") ? (IEventDispatch) iSurgeon.surgeon$dispatch("757322744", new Object[]{this}) : this.m;
    }

    public Editable getInputEditableText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739553606") ? (Editable) iSurgeon.surgeon$dispatch("-1739553606", new Object[]{this}) : this.f.getInputEditableText();
    }

    public InputPanel getInputLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1677365775") ? (InputPanel) iSurgeon.surgeon$dispatch("1677365775", new Object[]{this}) : this.f;
    }

    @Override // sm1.b
    public com.lazada.msg.ui.component.inputpanel.e getInputPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1475747537") ? (com.lazada.msg.ui.component.inputpanel.e) iSurgeon.surgeon$dispatch("-1475747537", new Object[]{this}) : this.f;
    }

    public int getInputSelectionEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2204604") ? ((Integer) iSurgeon.surgeon$dispatch("-2204604", new Object[]{this})).intValue() : this.f.getInputSelectionEnd();
    }

    public int getInputSelectionStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820595613") ? ((Integer) iSurgeon.surgeon$dispatch("1820595613", new Object[]{this})).intValue() : this.f.getInputSelectionStart();
    }

    public CharSequence getInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517116089") ? (CharSequence) iSurgeon.surgeon$dispatch("-1517116089", new Object[]{this}) : this.f.getInputText();
    }

    @Override // sm1.b
    public SellerQuickReplyPanel getSellerQuickReplyPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402967115") ? (SellerQuickReplyPanel) iSurgeon.surgeon$dispatch("-1402967115", new Object[]{this}) : this.i;
    }

    @Override // sm1.b
    public q getTranslationPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1300863414") ? (q) iSurgeon.surgeon$dispatch("1300863414", new Object[]{this}) : this.g;
    }

    public void hideBottomView(MessageInputStateEnum messageInputStateEnum) {
        KeyBoardPanelSwitch keyBoardPanelSwitch;
        InputPanel inputPanel = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885785913")) {
            iSurgeon.surgeon$dispatch("885785913", new Object[]{this, messageInputStateEnum});
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_EXPRESSION) {
            inputPanel.hideChatExpressionView();
            a();
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_MORE) {
            inputPanel.hideChatMoreView();
            b();
        } else {
            if (messageInputStateEnum == MessageInputStateEnum.VIEW_SOFTINPUT) {
                KeyBoardPanelSwitch keyBoardPanelSwitch2 = this.j;
                if (keyBoardPanelSwitch2 != null) {
                    keyBoardPanelSwitch2.hideAll();
                    return;
                }
                return;
            }
            if (messageInputStateEnum != MessageInputStateEnum.VIEW_VOICE || (keyBoardPanelSwitch = this.j) == null) {
                return;
            }
            keyBoardPanelSwitch.showSoftInput();
        }
    }

    @Override // sm1.b
    public void hideBottomViewExcept(MessageInputStateEnum messageInputStateEnum) {
        InputPanel inputPanel = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757333024")) {
            iSurgeon.surgeon$dispatch("-1757333024", new Object[]{this, messageInputStateEnum});
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_EXPRESSION) {
            KeyBoardPanelSwitch keyBoardPanelSwitch = this.j;
            if (keyBoardPanelSwitch != null) {
                keyBoardPanelSwitch.hideAll();
            }
            inputPanel.hideChatMoreView();
            b();
            inputPanel.hideChatQuickReplyView();
            c();
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_MORE) {
            KeyBoardPanelSwitch keyBoardPanelSwitch2 = this.j;
            if (keyBoardPanelSwitch2 != null) {
                keyBoardPanelSwitch2.hideAll();
            }
            inputPanel.hideChatExpressionView();
            a();
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_SOFTINPUT) {
            inputPanel.hideChatExpressionView();
            a();
            inputPanel.hideChatMoreView();
            b();
            KeyBoardPanelSwitch keyBoardPanelSwitch3 = this.j;
            if (keyBoardPanelSwitch3 != null) {
                keyBoardPanelSwitch3.showSoftInput();
                return;
            }
            return;
        }
        if (messageInputStateEnum == MessageInputStateEnum.VIEW_NONE) {
            KeyBoardPanelSwitch keyBoardPanelSwitch4 = this.j;
            if (keyBoardPanelSwitch4 != null) {
                keyBoardPanelSwitch4.hideAll();
            }
            inputPanel.hideChatExpressionView();
            a();
            inputPanel.hideChatMoreView();
            b();
            inputPanel.hideChatQuickReplyView();
            c();
        }
    }

    @Override // sm1.b
    public void inflateTranslationPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726756036")) {
            iSurgeon.surgeon$dispatch("-1726756036", new Object[]{this});
            return;
        }
        ViewStub viewStub = (ViewStub) findViewById(2131366959);
        if (viewStub != null) {
            viewStub.inflate();
        }
        TranslationPanel translationPanel = (TranslationPanel) findViewById(2131366957);
        this.g = translationPanel;
        translationPanel.setDispatchParent(this);
        this.g.setVisibility(this.p ? 0 : 8);
    }

    public void initSellerQuickReplyPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102397474")) {
            iSurgeon.surgeon$dispatch("-102397474", new Object[]{this});
            return;
        }
        if (!com.lazada.msg.ui.util.e.a("config_param_key_keywords_matching")) {
            this.i = null;
            return;
        }
        if (TextUtils.equals(OpenKVStore.getStringKV("quick_reply_key_match"), ConnectionServiceManager.TYPE_NONE)) {
            this.i = null;
            return;
        }
        ViewStub viewStub = (ViewStub) findViewById(2131366304);
        if (viewStub != null) {
            viewStub.inflate();
        }
        SellerQuickReplyPanel sellerQuickReplyPanel = (SellerQuickReplyPanel) findViewById(2131366303);
        this.i = sellerQuickReplyPanel;
        sellerQuickReplyPanel.setVisibility(8);
        this.i.setItemClickListener(new f());
    }

    public boolean interceptDispatch(Event<?> event) {
        boolean z;
        ExtendPanel extendPanel = this.e;
        BottomQuickReplyPanel bottomQuickReplyPanel = this.h;
        ExpressionPanel expressionPanel = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747734540")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1747734540", new Object[]{this, event})).booleanValue();
        }
        if (InputPanel.EVENT_INPUT_FOCUS_CHANGED.equals(event.name)) {
            Object obj = event.arg0;
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                kp1.a.b(this.n, this.o);
                return false;
            }
        } else if (InputPanel.EVENT_EXPRESS_PANEL_CHANGED.equals(event.name)) {
            Object obj2 = event.object;
            z = (obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue();
            kp1.a.a(this.n, this.o, z);
            if (this.s == null) {
                List<ExpressionTab> list = this.k;
                if (list == null || list.isEmpty()) {
                    this.k = ExpressionManager.getInstance().getExpressionTabs();
                }
                ExpressionPageAdapter expressionPageAdapter = new ExpressionPageAdapter(getContext(), this.k);
                this.s = expressionPageAdapter;
                expressionPanel.setAdapter(expressionPageAdapter);
                expressionPanel.setOnExpressionItemClick(new a());
                expressionPanel.setOnExpressionPanelActionListener(new b());
            }
            if (z) {
                expressionPanel.setVisibility(0);
                extendPanel.setVisibility(8);
                bottomQuickReplyPanel.setVisibility(8);
                KeyBoardPanelSwitch keyBoardPanelSwitch = this.j;
                if (keyBoardPanelSwitch != null) {
                    keyBoardPanelSwitch.show();
                    return false;
                }
            } else {
                a();
                b();
                c();
                KeyBoardPanelSwitch keyBoardPanelSwitch2 = this.j;
                if (keyBoardPanelSwitch2 != null) {
                    keyBoardPanelSwitch2.showSoftInput();
                    return false;
                }
            }
        } else if (InputPanel.EVENT_EXTEND_PANEL_CHANGED.equals(event.name)) {
            Object obj3 = event.object;
            z = (obj3 instanceof Boolean) && ((Boolean) obj3).booleanValue();
            kp1.a.c(this.n, this.o, z);
            if (this.t == null) {
                ExtendPageAdapter extendPageAdapter = new ExtendPageAdapter(getContext(), this.l, this.n, this.o, new c());
                this.t = extendPageAdapter;
                extendPageAdapter.setAdapter(new sm1.a(this.n, this.o));
                extendPanel.setAdapter(this.t);
            }
            if (z) {
                expressionPanel.setVisibility(8);
                extendPanel.setVisibility(0);
                ExtendPageAdapter extendPageAdapter2 = this.t;
                if (extendPageAdapter2 != null) {
                    extendPageAdapter2.notifyChildDatasetChanged();
                }
                bottomQuickReplyPanel.setVisibility(8);
                KeyBoardPanelSwitch keyBoardPanelSwitch3 = this.j;
                if (keyBoardPanelSwitch3 != null) {
                    keyBoardPanelSwitch3.show();
                    return false;
                }
            } else {
                a();
                b();
                c();
                KeyBoardPanelSwitch keyBoardPanelSwitch4 = this.j;
                if (keyBoardPanelSwitch4 != null) {
                    keyBoardPanelSwitch4.showSoftInput();
                    return false;
                }
            }
        } else {
            if (InputPanel.EVENT_CLICK_KEYBOARD_SEND.equals(event.name)) {
                kp1.a.f(this.n, this.o);
                return false;
            }
            if (QuickReplyPanel.EVENT_QUICK_REPLY_BTN_DEFAULT.equals(event.name)) {
                EventListener eventListener = this.r;
                if (eventListener != null) {
                    eventListener.onEvent(event);
                    return false;
                }
            } else if (QuickReplyPanel.EVENT_QUICK_REPLY_RESP_DATA.equals(event.name)) {
                EventListener eventListener2 = this.r;
                if (eventListener2 != null) {
                    eventListener2.onEvent(event);
                    return false;
                }
            } else if (InputPanel.EVENT_CLICK_QUICK_REPLY_ICON.equals(event.name)) {
                if (((Boolean) event.object).booleanValue()) {
                    expressionPanel.setVisibility(8);
                    extendPanel.setVisibility(8);
                    bottomQuickReplyPanel.setVisibility(0);
                    bottomQuickReplyPanel.setQuickReplyList(null);
                    bottomQuickReplyPanel.setOnClickListener(new d());
                    ep1.e.b().e(new e(), true);
                    KeyBoardPanelSwitch keyBoardPanelSwitch5 = this.j;
                    if (keyBoardPanelSwitch5 != null) {
                        keyBoardPanelSwitch5.show();
                        return false;
                    }
                } else {
                    a();
                    b();
                    c();
                    KeyBoardPanelSwitch keyBoardPanelSwitch6 = this.j;
                    if (keyBoardPanelSwitch6 != null) {
                        keyBoardPanelSwitch6.showSoftInput();
                    }
                }
            }
        }
        return false;
    }

    public boolean isBottomViewShow() {
        InputPanel inputPanel = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709579489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1709579489", new Object[]{this})).booleanValue();
        }
        return (inputPanel.isUnClickedMoreIcon() && inputPanel.isUnClickedExpIcon()) ? false : true;
    }

    public boolean isExpressShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-482921769") ? ((Boolean) iSurgeon.surgeon$dispatch("-482921769", new Object[]{this})).booleanValue() : true ^ this.f.isUnClickedExpIcon();
    }

    public boolean isKeyBoardShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132414022")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1132414022", new Object[]{this})).booleanValue();
        }
        KeyBoardPanelSwitch keyBoardPanelSwitch = this.j;
        return keyBoardPanelSwitch != null && keyBoardPanelSwitch.isKeyBoardShowing();
    }

    public boolean isResizeShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042675277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2042675277", new Object[]{this})).booleanValue();
        }
        KeyBoardPanelSwitch keyBoardPanelSwitch = this.j;
        return keyBoardPanelSwitch != null && keyBoardPanelSwitch.isResizeShowing();
    }

    @Override // sm1.b
    public boolean isShowTranslationView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576987307") ? ((Boolean) iSurgeon.surgeon$dispatch("1576987307", new Object[]{this})).booleanValue() : this.p;
    }

    public boolean isToolsPanelShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-786256568") ? ((Boolean) iSurgeon.surgeon$dispatch("-786256568", new Object[]{this})).booleanValue() : true ^ this.f.isUnClickedMoreIcon();
    }

    @Override // sm1.b
    public void refreshExpressPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991165785")) {
            iSurgeon.surgeon$dispatch("-991165785", new Object[]{this});
            return;
        }
        ExpressionPageAdapter expressionPageAdapter = this.s;
        if (expressionPageAdapter == null) {
            return;
        }
        expressionPageAdapter.setData(this.k);
        this.d.refresh();
    }

    public void refreshQuickReplyPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "629034280")) {
            iSurgeon.surgeon$dispatch("629034280", new Object[]{this});
            return;
        }
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.refreshData();
        }
    }

    @Override // sm1.b
    public void refreshToolsPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214418030")) {
            iSurgeon.surgeon$dispatch("-1214418030", new Object[]{this});
            return;
        }
        if (this.t == null) {
            return;
        }
        if (this.l.isEmpty() || this.l.isEmpty()) {
            ImMonitorTrackUtil.commitMonitorCount("im_abnormalchain_plugin_empty", "");
        }
        this.t.setData(this.l);
        this.e.refresh();
    }

    public void resetExpressPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-723653133")) {
            iSurgeon.surgeon$dispatch("-723653133", new Object[]{this});
        } else {
            if (this.s == null) {
                return;
            }
            this.d.reset();
        }
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850524488")) {
            iSurgeon.surgeon$dispatch("-1850524488", new Object[]{this, str});
            return;
        }
        this.n = str;
        this.f.setAccountId(str);
        if (this.p && m0.i()) {
            if (this.g == null) {
                inflateTranslationPanel();
            }
            this.g.setAccountId(str);
        }
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.setAccountId(str);
        }
    }

    public void setConversationCodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367800877")) {
            iSurgeon.surgeon$dispatch("-1367800877", new Object[]{this, str});
            return;
        }
        this.o = str;
        this.f.setConversationCodeId(str);
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.setConversationCodeId(str);
        }
    }

    public void setCustomClickIconDrawable(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592524965")) {
            iSurgeon.surgeon$dispatch("-1592524965", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.f.setCustomClickIconDrawable(i);
        }
    }

    public void setDispatchParent(IEventDispatch iEventDispatch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138481380")) {
            iSurgeon.surgeon$dispatch("-138481380", new Object[]{this, iEventDispatch});
        } else {
            this.m = iEventDispatch;
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237598447")) {
            iSurgeon.surgeon$dispatch("1237598447", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    @Override // sm1.b
    public void setExpressionData(List<ExpressionTab> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836694205")) {
            iSurgeon.surgeon$dispatch("-836694205", new Object[]{this, list});
        } else {
            this.k = list;
        }
    }

    @Override // sm1.b
    public void setExtendData(List<ExtendVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333838335")) {
            iSurgeon.surgeon$dispatch("-333838335", new Object[]{this, list});
        } else {
            this.l = list;
        }
    }

    public void setFromCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808314791")) {
            iSurgeon.surgeon$dispatch("808314791", new Object[]{this, str});
            return;
        }
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.setFromCode(str);
        }
    }

    public void setIdentifier(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563882187")) {
            iSurgeon.surgeon$dispatch("-563882187", new Object[]{this, str});
            return;
        }
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.setIdentifier(str);
        }
    }

    public void setInputSelection(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869504946")) {
            iSurgeon.surgeon$dispatch("869504946", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.f.setInputSelection(i, i2);
        }
    }

    public void setInputText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597053501")) {
            iSurgeon.surgeon$dispatch("-597053501", new Object[]{this, charSequence});
        } else {
            this.f.setInputText(charSequence);
        }
    }

    public void setOuterEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708620392")) {
            iSurgeon.surgeon$dispatch("1708620392", new Object[]{this, eventListener});
        } else {
            this.r = eventListener;
        }
    }

    public void setPageHandler(PageHandler pageHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274493766")) {
            iSurgeon.surgeon$dispatch("1274493766", new Object[]{this, pageHandler});
            return;
        }
        QuickReplyPanel quickReplyPanel = this.q;
        if (quickReplyPanel != null) {
            quickReplyPanel.setPageHandler(pageHandler);
        }
    }

    public void setPanelStatusListener(sm1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2141640484")) {
            iSurgeon.surgeon$dispatch("2141640484", new Object[]{this, cVar});
        }
    }

    public void setSessionType(int i) {
        QuickReplyPanel quickReplyPanel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894768477")) {
            iSurgeon.surgeon$dispatch("894768477", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i != 101 || (quickReplyPanel = this.q) == null) {
                return;
            }
            quickReplyPanel.setVisibility(8);
        }
    }

    public MessagePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MessagePanel(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public void enableKeyBoardResize(Activity activity, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295460778")) {
            iSurgeon.surgeon$dispatch("1295460778", new Object[]{this, activity, view, Boolean.valueOf(z)});
        } else {
            this.j = KeyBoardPanelSwitch.with(activity).focusOn(this.f.getChatText()).focusWith(view).resizeOn(this.c).setTranslucent(z).build();
        }
    }

    public MessagePanel(Context context, AttributeSet attributeSet, int i, @LayoutRes int i2) {
        super(context, attributeSet, i);
        this.p = false;
        i2 = i2 == 0 ? 2131560114 : i2;
        boolean zF = km1.a.b().f();
        this.p = zF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033742618")) {
            iSurgeon.surgeon$dispatch("1033742618", new Object[]{this, context, Integer.valueOf(i2)});
            return;
        }
        setOrientation(1);
        this.a = context;
        LayoutInflater.from(context).inflate(i2, this);
        InputPanel inputPanel = (InputPanel) findViewById(2131363957);
        this.f = inputPanel;
        inputPanel.setDispatchParent(this);
        if (zF && m0.i()) {
            inflateTranslationPanel();
        }
        TranslationPanel translationPanel = (TranslationPanel) findViewById(2131366957);
        this.g = translationPanel;
        translationPanel.setDispatchParent(this);
        this.g.setVisibility(zF ? 0 : 8);
        this.b = (ViewGroup) findViewById(2131363956);
        this.c = (ViewGroup) findViewById(2131365098);
        this.d = findViewById(2131365100);
        this.e = findViewById(2131365103);
        this.h = (BottomQuickReplyPanel) findViewById(2131365106);
        initSellerQuickReplyPanel();
        if (com.lazada.msg.ui.util.e.a("config_param_key_quick_reply_open")) {
            QuickReplyPanel quickReplyPanel = (QuickReplyPanel) findViewById(2131365663);
            this.q = quickReplyPanel;
            quickReplyPanel.setDispatchParent(this);
            this.q.setVisibility(0);
        }
    }
}
