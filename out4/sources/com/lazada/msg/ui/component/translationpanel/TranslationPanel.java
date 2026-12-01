package com.lazada.msg.ui.component.translationpanel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.TranslationLoadingView;
import com.lazada.msg.ui.util.m0;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TranslationPanel extends RelativeLayout implements q, c.b, n.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Context a;
    public TranslationPanel b;
    public LinearLayout c;
    public TextView d;
    public TextView e;
    final Pattern emojiPatten;
    public EditText f;
    public TranslationLoadingView g;
    public LinearLayout h;
    public RelativeLayout i;
    public TextView j;
    public String k;
    public String l;
    public String m;
    public c n;
    public n o;
    public String p;
    public volatile boolean q;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ po1.a a;

        public a(po1.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1272846880")) {
                iSurgeon.surgeon$dispatch("1272846880", new Object[]{this});
                return;
            }
            po1.a aVar = this.a;
            boolean zIsEmpty = TextUtils.isEmpty(aVar.a());
            TranslationPanel translationPanel = TranslationPanel.this;
            if (!zIsEmpty) {
                translationPanel.k = aVar.a();
                translationPanel.d.setText(translationPanel.k.toUpperCase());
            }
            if (TextUtils.isEmpty(aVar.c())) {
                return;
            }
            translationPanel.l = aVar.c();
            translationPanel.e.setText(translationPanel.l.toUpperCase());
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1662003676")) {
                iSurgeon.surgeon$dispatch("-1662003676", new Object[]{this});
                return;
            }
            String str = this.a;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            TranslationPanel translationPanel = TranslationPanel.this;
            if (zIsEmpty) {
                translationPanel.f.setText("");
            } else {
                translationPanel.f.setText(str);
            }
        }
    }

    public TranslationPanel(Context context) {
        super(context, null);
        this.emojiPatten = Pattern.compile("\\[.*?\\]", 2);
        this.q = true;
        a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditTextStatus(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082771969")) {
            iSurgeon.surgeon$dispatch("2082771969", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.f.setCursorVisible(z);
        this.f.setFocusable(z);
        this.f.setFocusableInTouchMode(z);
        if (z) {
            return;
        }
        this.i.setVisibility(0);
        this.h.setVisibility(8);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545638294")) {
            iSurgeon.surgeon$dispatch("1545638294", new Object[]{this, context});
            return;
        }
        n nVar = new n(this.m, this);
        this.o = nVar;
        this.a = context;
        nVar.k(context);
        this.n = new c(context);
        LayoutInflater.from(context).inflate(2131560118, this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1210322462")) {
            iSurgeon2.surgeon$dispatch("1210322462", new Object[]{this});
            return;
        }
        this.b = this;
        this.c = (LinearLayout) findViewById(2131364893);
        this.d = (TextView) findViewById(2131366975);
        this.e = (TextView) findViewById(2131366976);
        EditText editText = (EditText) findViewById(2131363271);
        this.f = editText;
        editText.setCursorVisible(false);
        this.g = (TranslationLoadingView) findViewById(2131366956);
        this.h = (LinearLayout) findViewById(2131366953);
        this.i = (RelativeLayout) findViewById(2131366958);
        TextView textView = (TextView) findViewById(2131366960);
        this.j = textView;
        textView.getPaint().setFlags(8);
        this.j.getPaint().setAntiAlias(true);
        String strD = this.o.d();
        this.l = strD;
        if (TextUtils.isEmpty(strD)) {
            this.e.setText(this.a.getString(2131889097).toUpperCase());
        } else {
            this.e.setText(this.l.toUpperCase());
        }
        String strB = this.o.b();
        this.k = strB;
        if (TextUtils.isEmpty(strB)) {
            this.d.setText(this.a.getString(2131889095).toUpperCase());
        } else {
            this.d.setText(this.k.toUpperCase());
        }
        this.c.setClickable(true);
        this.c.setOnClickListener(new e(this));
        this.f.addTextChangedListener(new f(this));
        this.j.setOnClickListener(new g(this));
    }

    public boolean dispatch(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521920404")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("521920404", new Object[]{this, event})).booleanValue();
        }
        return false;
    }

    @Override // com.lazada.msg.ui.component.translationpanel.q
    public void doTranslationValues(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567896992")) {
            iSurgeon.surgeon$dispatch("-1567896992", new Object[]{this, str});
            return;
        }
        this.p = str;
        if (this.q) {
            this.n.b(str, this);
        }
    }

    public IEventDispatch getDispatchParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270248192")) {
            return (IEventDispatch) iSurgeon.surgeon$dispatch("270248192", new Object[]{this});
        }
        return null;
    }

    @Override // com.lazada.msg.ui.component.translationpanel.q
    public String getTranslationEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539279162")) {
            return (String) iSurgeon.surgeon$dispatch("-539279162", new Object[]{this});
        }
        if (m0.i()) {
            return this.f.getText().toString();
        }
        return null;
    }

    @Override // com.lazada.msg.ui.component.translationpanel.q
    public View getTranslationRootView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1170159988") ? (View) iSurgeon.surgeon$dispatch("-1170159988", new Object[]{this}) : this.b;
    }

    @Override // com.lazada.msg.ui.component.translationpanel.q
    public void hideTranslationPanel(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108987907")) {
            iSurgeon.surgeon$dispatch("-2108987907", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.c.b
    public void onEndLoadingView(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470605167")) {
            iSurgeon.surgeon$dispatch("-1470605167", new Object[]{this, str});
            return;
        }
        this.q = true;
        TranslationLoadingView translationLoadingView = this.g;
        if (translationLoadingView != null) {
            translationLoadingView.stopAnimation();
        }
        if (TextUtils.equals(str, this.p)) {
            return;
        }
        doTranslationValues(this.p);
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onGetRemoteLanguage(po1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095480042")) {
            iSurgeon.surgeon$dispatch("1095480042", new Object[]{this, aVar});
        } else {
            post(new a(aVar));
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onSetLanguageFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021902235")) {
            iSurgeon.surgeon$dispatch("-2021902235", new Object[]{this});
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onSetLanguageSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366086396")) {
            iSurgeon.surgeon$dispatch("-1366086396", new Object[]{this});
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.c.b
    public void onStartLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314947634")) {
            iSurgeon.surgeon$dispatch("-314947634", new Object[]{this});
            return;
        }
        this.q = false;
        TranslationLoadingView translationLoadingView = this.g;
        if (translationLoadingView != null) {
            translationLoadingView.startAnimation();
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.c.b
    public void onTranslateError(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842843233")) {
            iSurgeon.surgeon$dispatch("1842843233", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            this.h.setVisibility(0);
            this.i.setVisibility(8);
        } else {
            this.i.setVisibility(0);
            this.h.setVisibility(8);
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.c.b
    public void onTranslation(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899502016")) {
            iSurgeon.surgeon$dispatch("-1899502016", new Object[]{this, str, str2});
        } else {
            post(new b(str2));
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.q
    public void refreshTranslationPanel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091459856")) {
            iSurgeon.surgeon$dispatch("-2091459856", new Object[]{this});
            return;
        }
        String strD = this.o.d();
        String strB = this.o.b();
        if (TextUtils.isEmpty(strD)) {
            strD = this.a.getString(2131889097);
        }
        if (TextUtils.isEmpty(strB)) {
            strB = this.a.getString(2131889095);
        }
        this.e.setText(strD.toUpperCase());
        this.d.setText(strB.toUpperCase());
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521728176")) {
            iSurgeon.surgeon$dispatch("1521728176", new Object[]{this, str});
            return;
        }
        this.m = str;
        if (m0.i()) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        this.n.c(str);
        this.o.j(str);
        String strD = this.o.d();
        this.l = strD;
        if (TextUtils.isEmpty(strD)) {
            this.e.setText(this.a.getString(2131889097).toUpperCase());
        } else {
            this.e.setText(this.l.toUpperCase());
        }
        String strB = this.o.b();
        this.k = strB;
        if (TextUtils.isEmpty(strB)) {
            this.d.setText(this.a.getString(2131889095).toUpperCase());
        } else {
            this.d.setText(this.k.toUpperCase());
        }
        this.o.f();
    }

    public void setDispatchParent(IEventDispatch iEventDispatch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942076692")) {
            iSurgeon.surgeon$dispatch("1942076692", new Object[]{this, iEventDispatch});
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073131801")) {
            iSurgeon.surgeon$dispatch("-2073131801", new Object[]{this, eventListener});
        }
    }

    public TranslationPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.emojiPatten = Pattern.compile("\\[.*?\\]", 2);
        this.q = true;
        a(context);
    }

    public TranslationPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.emojiPatten = Pattern.compile("\\[.*?\\]", 2);
        this.q = true;
        a(context);
    }
}
