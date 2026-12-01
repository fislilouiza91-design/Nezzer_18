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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.lazada.msg.ui.util.m0;
import com.taobao.accs.connection.ConnectionServiceManager;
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
    public final EditText a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    final Pattern emojiPatten;
    public IEventDispatch f;
    public final Handler g;
    public b h;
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

    public final void a(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849879208")) {
            iSurgeon.surgeon$dispatch("849879208", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setInterpolator(new AccelerateInterpolator());
        rotateAnimation.setAnimationListener(new a());
        this.c.startAnimation(rotateAnimation);
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void clearInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438753506")) {
            iSurgeon.surgeon$dispatch("1438753506", new Object[]{this});
        } else {
            this.a.setText((CharSequence) null);
        }
    }

    public void clickChatQuickReply() {
        ImageView imageView = this.e;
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
            m0.o(ConnectionServiceManager.TYPE_NONE);
            dispatch(new Event<>(EVENT_CLICK_TRANSLATION_ICON, ConnectionServiceManager.TYPE_NONE));
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void deleteInputChar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064072855")) {
            iSurgeon.surgeon$dispatch("-1064072855", new Object[]{this});
        } else {
            this.a.onKeyDown(67, new KeyEvent(0, 67));
        }
    }

    public boolean dispatch(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321655924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("321655924", new Object[]{this, event})).booleanValue();
        }
        event.source = TAG;
        IEventDispatch iEventDispatch = this.f;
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
        if (InstrumentAPI.support(iSurgeon, "940111433")) {
            iSurgeon.surgeon$dispatch("940111433", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else {
            this.d.setVisibility(z ? 0 : 8);
            this.c.setVisibility(z2 ? 0 : 8);
        }
    }

    public View getChatExpressionIconView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2082948996") ? (View) iSurgeon.surgeon$dispatch("-2082948996", new Object[]{this}) : this.d;
    }

    public View getChatMoreIconView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721153311") ? (View) iSurgeon.surgeon$dispatch("721153311", new Object[]{this}) : this.c;
    }

    public EditText getChatText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2124922386") ? (EditText) iSurgeon.surgeon$dispatch("2124922386", new Object[]{this}) : this.a;
    }

    public IEventDispatch getDispatchParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367243296") ? (IEventDispatch) iSurgeon.surgeon$dispatch("-1367243296", new Object[]{this}) : this.f;
    }

    public Editable getInputEditableText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "676025810") ? (Editable) iSurgeon.surgeon$dispatch("676025810", new Object[]{this}) : this.a.getEditableText();
    }

    public int getInputSelectionEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369823580") ? ((Integer) iSurgeon.surgeon$dispatch("369823580", new Object[]{this})).intValue() : this.a.getSelectionEnd();
    }

    public int getInputSelectionStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1437572427") ? ((Integer) iSurgeon.surgeon$dispatch("-1437572427", new Object[]{this})).intValue() : this.a.getSelectionStart();
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public CharSequence getInputText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364273455") ? (CharSequence) iSurgeon.surgeon$dispatch("364273455", new Object[]{this}) : this.a.getText().toString();
    }

    public void hideChatExpressionView() {
        ImageView imageView = this.d;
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
        ImageView imageView = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170815560")) {
            iSurgeon.surgeon$dispatch("-170815560", new Object[]{this});
        } else {
            if (isUnClickedMoreIcon()) {
                return;
            }
            imageView.setTag(null);
            a(135.0f, BitmapDescriptorFactory.HUE_RED);
            imageView.setContentDescription(getContext().getString(2131889670));
        }
    }

    public void hideChatQuickReplyView() {
        ImageView imageView = this.e;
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
        return this.d.getTag() == null;
    }

    public boolean isUnClickedMoreIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251003440")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-251003440", new Object[]{this})).booleanValue();
        }
        return this.c.getTag() == null;
    }

    public boolean isUnclickQuickReplyIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117258489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2117258489", new Object[]{this})).booleanValue();
        }
        return this.e.getTag() == null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.c;
        ImageView imageView2 = this.d;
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
            ImConversationDetailContainerFragment.d dVar = this.h;
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        if (id != 2131365104) {
            if (id == 2131365107) {
                EditText editText = this.a;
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
            a(BitmapDescriptorFactory.HUE_RED, 135.0f);
        } else {
            a(135.0f, BitmapDescriptorFactory.HUE_RED);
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
        ImConversationDetailContainerFragment.d dVar2 = this.h;
        if (dVar2 != null) {
            dVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002003649")) {
            iSurgeon.surgeon$dispatch("1002003649", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            this.g.removeCallbacksAndMessages(null);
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

    public void setCustomClickIconDrawable(int i) {
        ImageView imageView = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327226557")) {
            iSurgeon.surgeon$dispatch("-1327226557", new Object[]{this, Integer.valueOf(i)});
        } else if (i > 0) {
            imageView.setImageResource(i);
        } else {
            imageView.setImageResource(2131231443);
        }
    }

    public void setDispatchParent(IEventDispatch iEventDispatch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575519180")) {
            iSurgeon.surgeon$dispatch("-1575519180", new Object[]{this, iEventDispatch});
        } else {
            this.f = iEventDispatch;
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59073543")) {
            iSurgeon.surgeon$dispatch("59073543", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void setInputSelection(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365420134")) {
            iSurgeon.surgeon$dispatch("-365420134", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.a.setSelection(i, i2);
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void setInputText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891447515")) {
            iSurgeon.surgeon$dispatch("1891447515", new Object[]{this, charSequence});
        } else {
            this.a.setText(charSequence);
        }
    }

    public void setOnRaisePanelListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062499543")) {
            iSurgeon.surgeon$dispatch("-2062499543", new Object[]{this, bVar});
        } else {
            this.h = bVar;
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void showLzdMallTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471872624")) {
            iSurgeon.surgeon$dispatch("471872624", new Object[]{this});
        } else {
            this.c.setImageResource(2131232817);
        }
    }

    @Override // com.lazada.msg.ui.component.inputpanel.e
    public void showSoftInputFromWindow(Activity activity) {
        EditText editText = this.a;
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (activity != null) {
            activity.getWindow().setSoftInputMode(5);
        }
    }

    public InputPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InputPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new Handler(Looper.getMainLooper());
        this.emojiPatten = Pattern.compile("\\[.*?\\]", 2);
        this.h = null;
        LayoutInflater.from(context).inflate(2131560112, this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098989297")) {
            iSurgeon.surgeon$dispatch("1098989297", new Object[]{this, context});
            return;
        }
        this.c = (ImageView) findViewById(2131365104);
        this.e = (ImageView) findViewById(2131365105);
        this.d = (ImageView) findViewById(2131365099);
        this.b = (ImageView) findViewById(2131365107);
        EditText editText = (EditText) findViewById(2131365101);
        this.a = editText;
        editText.setFocusable(true);
        this.a.setFocusableInTouchMode(true);
        this.a.setOnFocusChangeListener(new com.lazada.msg.ui.component.inputpanel.a(this));
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.b.setEnabled(false);
        if (com.lazada.msg.ui.util.e.a("config_param_key_bottom_quick_reply_open")) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.a.setOnTouchListener(new com.lazada.msg.ui.component.inputpanel.b(this));
        this.a.addTextChangedListener(new c(this));
        this.a.setOnKeyListener(new d(this));
    }
}
