package com.lazada.msg.ui.component.inputpanel;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImConversationDetailContainerFragment;
import com.lazada.msg.ui.util.m0;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InputPanel extends LinearLayout implements e, View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String EVENT_CLICK_KEYBOARD_SEND = "click_keyboard_send";
    public static final String EVENT_CLICK_QUICK_REPLY_ICON = "click_quick_reply_icon";
    public static final String EVENT_CLICK_TRANSLATION_ICON = "click_translation_icon";
    public static final String EVENT_EXPRESS_PANEL_CHANGED = "express_panel_changed";
    public static final String EVENT_EXTEND_PANEL_CHANGED = "extend_panel";
    public static final String EVENT_INPUT_FOCUS_CHANGED = "input_focus_changed";
    public static final String EVENT_INPUT_TEXT_CHANGED = "input_text_changed";
    public static final String EVENT_REQUEST_DELETE_TEXT = "request_delete_text";
    public static final String TAG = "InputPanel";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f47825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f47826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f47827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f47828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f47829e;
    final Pattern emojiPatten;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IEventDispatch f47830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f47831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f47832h;
    public EventListener mEventListener;

    public class a implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1408114491")) {
                iSurgeon.surgeon$dispatch("-1408114491", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-705827697")) {
                iSurgeon.surgeon$dispatch("-705827697", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1788127522")) {
                iSurgeon.surgeon$dispatch("-1788127522", new Object[]{this, animation});
            }
        }
    }

    public interface b {
    }

    public InputPanel(Context context) {
        this(context, null);
    }

    public final void a(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849879208")) {
            iSurgeon.surgeon$dispatch("849879208", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(f12, f13, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setInterpolator(new AccelerateInterpolator());
        rotateAnimation.setAnimationListener(new a());
        this.f47827c.startAnimation(rotateAnimation);
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void clearInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438753506")) {
            iSurgeon.surgeon$dispatch("1438753506", new Object[]{this});
        } else {
            this.f47825a.setText((CharSequence) null);
        }
    }

    public void clickChatQuickReply() {
        ImageView imageView = this.f47829e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393938783")) {
            iSurgeon.surgeon$dispatch("-1393938783", new Object[]{this});
            return;
        }
        if (!isUnclickQuickReplyIcon()) {
            hideChatQuickReplyView();
            return;
        }
        imageView.setTag(1);
        imageView.setContentDescription(getContext().getString(2131889672));
        hideChatMoreView();
        hideChatExpressionView();
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void closeTranslation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210858125")) {
            iSurgeon.surgeon$dispatch("-1210858125", new Object[]{this});
        } else {
            m0.o("0");
            dispatch(new Event<>(EVENT_CLICK_TRANSLATION_ICON, "0"));
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void deleteInputChar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064072855")) {
            iSurgeon.surgeon$dispatch("-1064072855", new Object[]{this});
        } else {
            this.f47825a.onKeyDown(67, new KeyEvent(0, 67));
        }
    }

    @Override // com.taobao.message.opensdk.widget.listener.IEventDispatch
    public boolean dispatch(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321655924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("321655924", new Object[]{this, event})).booleanValue();
        }
        event.source = TAG;
        IEventDispatch iEventDispatch = this.f47830f;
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

    public void enable(boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940111433")) {
            iSurgeon.surgeon$dispatch("940111433", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)});
        } else {
            this.f47828d.setVisibility(z12 ? 0 : 8);
            this.f47827c.setVisibility(z13 ? 0 : 8);
        }
    }

    public View getChatExpressionIconView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2082948996") ? (View) iSurgeon.surgeon$dispatch("-2082948996", new Object[]{this}) : this.f47828d;
    }

    public View getChatMoreIconView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721153311") ? (View) iSurgeon.surgeon$dispatch("721153311", new Object[]{this}) : this.f47827c;
    }

    public EditText getChatText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2124922386") ? (EditText) iSurgeon.surgeon$dispatch("2124922386", new Object[]{this}) : this.f47825a;
    }

    @Override // com.taobao.message.opensdk.widget.listener.IEventDispatch
    public IEventDispatch getDispatchParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367243296") ? (IEventDispatch) iSurgeon.surgeon$dispatch("-1367243296", new Object[]{this}) : this.f47830f;
    }

    public Editable getInputEditableText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "676025810") ? (Editable) iSurgeon.surgeon$dispatch("676025810", new Object[]{this}) : this.f47825a.getEditableText();
    }

    public int getInputSelectionEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369823580") ? ((Integer) iSurgeon.surgeon$dispatch("369823580", new Object[]{this})).intValue() : this.f47825a.getSelectionEnd();
    }

    public int getInputSelectionStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1437572427") ? ((Integer) iSurgeon.surgeon$dispatch("-1437572427", new Object[]{this})).intValue() : this.f47825a.getSelectionStart();
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public CharSequence getInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364273455") ? (CharSequence) iSurgeon.surgeon$dispatch("364273455", new Object[]{this}) : this.f47825a.getText().toString();
    }

    public void hideChatExpressionView() {
        ImageView imageView = this.f47828d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237142869")) {
            iSurgeon.surgeon$dispatch("1237142869", new Object[]{this});
        } else {
            if (isUnClickedExpIcon()) {
                return;
            }
            imageView.setTag(null);
            imageView.setImageResource(2131233118);
            imageView.setContentDescription(getContext().getString(2131889667));
        }
    }

    public void hideChatMoreView() {
        ImageView imageView = this.f47827c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170815560")) {
            iSurgeon.surgeon$dispatch("-170815560", new Object[]{this});
        } else {
            if (isUnClickedMoreIcon()) {
                return;
            }
            imageView.setTag(null);
            a(135.0f, 0.0f);
            imageView.setContentDescription(getContext().getString(2131889670));
        }
    }

    public void hideChatQuickReplyView() {
        ImageView imageView = this.f47829e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735709872")) {
            iSurgeon.surgeon$dispatch("-1735709872", new Object[]{this});
        } else {
            if (isUnclickQuickReplyIcon()) {
                return;
            }
            imageView.setTag(null);
            imageView.setContentDescription(getContext().getString(2131889673));
        }
    }

    public boolean isUnClickedExpIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1411996578")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1411996578", new Object[]{this})).booleanValue();
        }
        return this.f47828d.getTag() == null;
    }

    public boolean isUnClickedMoreIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251003440")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-251003440", new Object[]{this})).booleanValue();
        }
        return this.f47827c.getTag() == null;
    }

    public boolean isUnclickQuickReplyIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117258489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2117258489", new Object[]{this})).booleanValue();
        }
        return this.f47829e.getTag() == null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.f47827c;
        ImageView imageView2 = this.f47828d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587528413")) {
            iSurgeon.surgeon$dispatch("1587528413", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id == 2131365099) {
            dispatch(new Event<>(EVENT_EXPRESS_PANEL_CHANGED, Boolean.valueOf(isUnClickedExpIcon())));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1506867649")) {
                iSurgeon2.surgeon$dispatch("1506867649", new Object[]{this});
                return;
            }
            if (!isUnClickedExpIcon()) {
                hideChatExpressionView();
                return;
            }
            imageView2.setTag(1);
            imageView2.setImageResource(2131233119);
            imageView2.setContentDescription(getContext().getString(2131889668));
            hideChatMoreView();
            hideChatQuickReplyView();
            b bVar = this.f47832h;
            if (bVar != null) {
                ((ImConversationDetailContainerFragment.d) bVar).a();
                return;
            }
            return;
        }
        if (id != 2131365104) {
            if (id == 2131365107) {
                EditText editText = this.f47825a;
                if (editText == null) {
                    return;
                }
                dispatch(new Event<>(EVENT_CLICK_KEYBOARD_SEND, editText.getText().toString()));
                return;
            }
            if (id == 2131365105) {
                dispatch(new Event<>(EVENT_CLICK_QUICK_REPLY_ICON, Boolean.valueOf(isUnclickQuickReplyIcon())));
                clickChatQuickReply();
                return;
            }
            return;
        }
        if (isUnClickedMoreIcon()) {
            a(0.0f, 135.0f);
        } else {
            a(135.0f, 0.0f);
        }
        dispatch(new Event<>(EVENT_EXTEND_PANEL_CHANGED, Boolean.valueOf(isUnClickedMoreIcon())));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-678822620")) {
            iSurgeon3.surgeon$dispatch("-678822620", new Object[]{this});
            return;
        }
        if (!isUnClickedMoreIcon()) {
            hideChatMoreView();
            return;
        }
        imageView.setTag(1);
        imageView.setContentDescription(getContext().getString(2131889671));
        hideChatExpressionView();
        hideChatQuickReplyView();
        b bVar2 = this.f47832h;
        if (bVar2 != null) {
            ((ImConversationDetailContainerFragment.d) bVar2).a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002003649")) {
            iSurgeon.surgeon$dispatch("1002003649", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            this.f47831g.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void openTranslation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421596407")) {
            iSurgeon.surgeon$dispatch("1421596407", new Object[]{this});
        } else {
            m0.o("1");
            dispatch(new Event<>(EVENT_CLICK_TRANSLATION_ICON, "1"));
        }
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085476400")) {
            iSurgeon.surgeon$dispatch("-1085476400", new Object[]{this, str});
        }
    }

    public void setConversationCodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864529477")) {
            iSurgeon.surgeon$dispatch("-1864529477", new Object[]{this, str});
        }
    }

    public void setCustomClickIconDrawable(int i12) {
        ImageView imageView = this.f47826b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327226557")) {
            iSurgeon.surgeon$dispatch("-1327226557", new Object[]{this, Integer.valueOf(i12)});
        } else if (i12 > 0) {
            imageView.setImageResource(i12);
        } else {
            imageView.setImageResource(2131231443);
        }
    }

    @Override // com.taobao.message.opensdk.widget.listener.IEventDispatch
    public void setDispatchParent(IEventDispatch iEventDispatch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575519180")) {
            iSurgeon.surgeon$dispatch("-1575519180", new Object[]{this, iEventDispatch});
        } else {
            this.f47830f = iEventDispatch;
        }
    }

    @Override // com.taobao.message.opensdk.widget.listener.IEventHandler
    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59073543")) {
            iSurgeon.surgeon$dispatch("59073543", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void setInputSelection(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365420134")) {
            iSurgeon.surgeon$dispatch("-365420134", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.f47825a.setSelection(i12, i13);
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void setInputText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891447515")) {
            iSurgeon.surgeon$dispatch("1891447515", new Object[]{this, charSequence});
        } else {
            this.f47825a.setText(charSequence);
        }
    }

    public void setOnRaisePanelListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062499543")) {
            iSurgeon.surgeon$dispatch("-2062499543", new Object[]{this, bVar});
        } else {
            this.f47832h = bVar;
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void showLzdMallTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471872624")) {
            iSurgeon.surgeon$dispatch("471872624", new Object[]{this});
        } else {
            this.f47827c.setImageResource(2131232817);
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void showSoftInputFromWindow(Activity activity) {
        EditText editText = this.f47825a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047141133")) {
            iSurgeon.surgeon$dispatch("-1047141133", new Object[]{this, activity});
            return;
        }
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        MessageLog.d(TAG, "editText length = " + editText.getText().length());
        editText.setSelection(editText.getText().length());
        try {
            editText.requestFocus();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (activity != null) {
            activity.getWindow().setSoftInputMode(5);
        }
    }

    public InputPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InputPanel(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f47831g = new Handler(Looper.getMainLooper());
        this.emojiPatten = Pattern.compile("\\[.*?\\]", 2);
        this.f47832h = null;
        LayoutInflater.from(context).inflate(2131560112, this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098989297")) {
            iSurgeon.surgeon$dispatch("1098989297", new Object[]{this, context});
            return;
        }
        this.f47827c = (ImageView) findViewById(2131365104);
        this.f47829e = (ImageView) findViewById(2131365105);
        this.f47828d = (ImageView) findViewById(2131365099);
        this.f47826b = (ImageView) findViewById(2131365107);
        EditText editText = (EditText) findViewById(2131365101);
        this.f47825a = editText;
        editText.setFocusable(true);
        this.f47825a.setFocusableInTouchMode(true);
        this.f47825a.setOnFocusChangeListener(new com.lazada.msg.ui.component.inputpanel.a(this));
        this.f47827c.setOnClickListener(this);
        this.f47828d.setOnClickListener(this);
        this.f47826b.setOnClickListener(this);
        this.f47829e.setOnClickListener(this);
        this.f47826b.setEnabled(false);
        if (com.lazada.msg.ui.util.e.a("config_param_key_bottom_quick_reply_open")) {
            this.f47829e.setVisibility(0);
        } else {
            this.f47829e.setVisibility(8);
        }
        this.f47825a.setOnTouchListener(new com.lazada.msg.ui.component.inputpanel.b(this));
        this.f47825a.addTextChangedListener(new c(this));
        this.f47825a.setOnKeyListener(new d(this));
    }
}
