package com.lazada.msg.ui.quickandautoreply;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import com.lazada.msg.ui.quickandautoreply.beans.AutoReplyInfo;
import com.lazada.msg.ui.view.common.SingleLineItem;
import dp1.l;
import dp1.m;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AutoReplySettingActivity extends AbsBaseActivity implements View.OnClickListener, gp1.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String KEY_REQ_EDIT_HOLIDAY = "holiday";
    public static final String KEY_REQ_EDIT_WELCOME = "welcome";
    public static final String KEY_REQ_EDIT_WORKING = "working";
    public static final int REQ_CODE = 1;
    public LinearLayout a;
    public LinearLayout b;
    public SingleLineItem c;
    public SingleLineItem d;
    public SingleLineItem e;
    public gp1.a f;
    public TextView g;
    public TextView h;
    public TextView i;
    public LinearLayout j;
    public ImageView k;
    public ImageView l;
    public TextView m;
    public TextView n;
    public LinearLayout o;
    public AutoReplyInfo p;
    public View q;
    public View r;
    public View s;
    public boolean t = false;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AutoReplyInfo a;

        public a(AutoReplyInfo autoReplyInfo) {
            this.a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-799970881")) {
                iSurgeon.surgeon$dispatch("-799970881", new Object[]{this, view});
                return;
            }
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            autoReplySettingActivity.t = true;
            autoReplySettingActivity.p.setActionSwitch(false);
            autoReplySettingActivity.d(this.a);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AutoReplyInfo a;

        public b(AutoReplyInfo autoReplyInfo) {
            this.a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1484892574")) {
                iSurgeon.surgeon$dispatch("1484892574", new Object[]{this, view});
                return;
            }
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            autoReplySettingActivity.t = true;
            autoReplySettingActivity.p.setActionSwitch(true);
            autoReplySettingActivity.d(this.a);
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AutoReplyInfo a;

        public c(AutoReplyInfo autoReplyInfo) {
            this.a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-525211267")) {
                iSurgeon.surgeon$dispatch("-525211267", new Object[]{this, view});
                return;
            }
            Intent intent = new Intent();
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            intent.setClass(autoReplySettingActivity, QuickReplyEditActivity.class);
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.a.getWelcomeText());
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, AutoReplySettingActivity.KEY_REQ_EDIT_WELCOME);
            autoReplySettingActivity.startActivityForResult(intent, 1);
            autoReplySettingActivity.overridePendingTransition(0, 0);
        }
    }

    public class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AutoReplyInfo a;

        public d(AutoReplyInfo autoReplyInfo) {
            this.a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1759652188")) {
                iSurgeon.surgeon$dispatch("1759652188", new Object[]{this, view});
                return;
            }
            Intent intent = new Intent();
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            intent.setClass(autoReplySettingActivity, QuickReplyEditActivity.class);
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.a.getWorkTimeText());
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, AutoReplySettingActivity.KEY_REQ_EDIT_WORKING);
            autoReplySettingActivity.startActivityForResult(intent, 1);
            autoReplySettingActivity.overridePendingTransition(0, 0);
        }
    }

    public class e implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AutoReplyInfo a;

        public e(AutoReplyInfo autoReplyInfo) {
            this.a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250451653")) {
                iSurgeon.surgeon$dispatch("-250451653", new Object[]{this, view});
                return;
            }
            Intent intent = new Intent();
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            intent.setClass(autoReplySettingActivity, QuickReplyEditActivity.class);
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.a.getHolidayText());
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, AutoReplySettingActivity.KEY_REQ_EDIT_HOLIDAY);
            autoReplySettingActivity.startActivityForResult(intent, 1);
            autoReplySettingActivity.overridePendingTransition(0, 0);
        }
    }

    public static void access$300(AutoReplySettingActivity autoReplySettingActivity) {
        autoReplySettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723881881")) {
            iSurgeon.surgeon$dispatch("723881881", new Object[]{autoReplySettingActivity});
            return;
        }
        com.lazada.msg.ui.view.common.a aVar = new com.lazada.msg.ui.view.common.a(autoReplySettingActivity);
        aVar.e(autoReplySettingActivity.getResources().getString(2131888047));
        aVar.a(autoReplySettingActivity.getResources().getString(2131888044));
        aVar.b(autoReplySettingActivity.getResources().getString(2131888045));
        aVar.d(autoReplySettingActivity.getResources().getString(2131888046));
        aVar.c(new ep1.d(autoReplySettingActivity));
        aVar.show();
    }

    public final void a(AutoReplyInfo autoReplyInfo) {
        ViewStub viewStub;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319180852")) {
            iSurgeon.surgeon$dispatch("1319180852", new Object[]{this, autoReplyInfo});
            return;
        }
        if (this.s == null && (viewStub = (ViewStub) findViewById(2131364017)) != null) {
            this.s = viewStub.inflate();
        }
        if (this.s != null) {
            if (autoReplyInfo.isHolidaySwitch()) {
                this.s.setVisibility(0);
            } else {
                this.s.setVisibility(8);
            }
            TextView textView = (TextView) this.s.findViewById(2131362281);
            this.i = textView;
            textView.setText(autoReplyInfo.getHolidayText());
            this.s.findViewById(2131362279).setOnClickListener(new e(autoReplyInfo));
        }
    }

    public final void b(SingleLineItem singleLineItem, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943410764")) {
            iSurgeon.surgeon$dispatch("-1943410764", new Object[]{this, singleLineItem, Boolean.valueOf(z)});
        } else if (z) {
            singleLineItem.setRightSwtichBtnBackground(2131232600);
        } else {
            singleLineItem.setRightSwtichBtnBackground(2131232598);
        }
    }

    public final void c(SingleLineItem singleLineItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903299153")) {
            iSurgeon.surgeon$dispatch("1903299153", new Object[]{this, singleLineItem, str});
            return;
        }
        singleLineItem.setLeftTextValue(str);
        singleLineItem.getLeftContent().setTypeface(Typeface.DEFAULT_BOLD);
        singleLineItem.setRightContainerVisible(8);
        singleLineItem.setRightSwitchBtnVisible(0);
        singleLineItem.setRightSwtichBtnBackground(2131232598);
    }

    public final void d(AutoReplyInfo autoReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252106986")) {
            iSurgeon.surgeon$dispatch("1252106986", new Object[]{this, autoReplyInfo});
            return;
        }
        if (this.q == null) {
            ViewStub viewStub = (ViewStub) findViewById(2131364059);
            if (viewStub != null) {
                this.q = viewStub.inflate();
            }
            View view = this.q;
            if (view != null) {
                this.g = (TextView) view.findViewById(2131362281);
                this.j = (LinearLayout) this.q.findViewById(2131362274);
                this.k = (ImageView) this.q.findViewById(2131362558);
                this.l = (ImageView) this.q.findViewById(2131362273);
                this.m = (TextView) this.q.findViewById(2131362275);
                this.n = (TextView) this.q.findViewById(2131362279);
                this.o = (LinearLayout) this.q.findViewById(2131362276);
            }
        }
        if (this.q != null) {
            if (!autoReplyInfo.isWelcomeSwitch()) {
                this.q.setVisibility(8);
                this.b.setVisibility(8);
                return;
            }
            this.q.setVisibility(0);
            this.b.setVisibility(0);
            this.j.setVisibility(0);
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            this.g.setText(autoReplyInfo.getWelcomeText());
            if (autoReplyInfo.getActionTable() == null || autoReplyInfo.getActionTable().isEmpty()) {
                this.m.setTextColor(getResources().getColor(2131099679));
            } else {
                this.m.setTextColor(getResources().getColor(2131099669));
            }
            if (autoReplyInfo.isActionSwitch()) {
                this.l.setBackgroundResource(2131232528);
                this.k.setBackgroundResource(2131232529);
                this.g.setVisibility(8);
                this.n.setVisibility(8);
                LinearLayout linearLayout = this.o;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1364005393")) {
                    iSurgeon2.surgeon$dispatch("-1364005393", new Object[]{this, linearLayout, autoReplyInfo});
                } else if (autoReplyInfo.getActionTable() != null) {
                    linearLayout.removeAllViews();
                    linearLayout.addView(this.m);
                    String welcomeText = autoReplyInfo.getWelcomeText();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "748485286")) {
                        iSurgeon3.surgeon$dispatch("748485286", new Object[]{this, linearLayout, welcomeText});
                    } else {
                        View viewInflate = LayoutInflater.from(this).inflate(2131558487, (ViewGroup) null, false);
                        linearLayout.addView(viewInflate);
                        TextView textView = (TextView) viewInflate.findViewById(2131366986);
                        textView.setTextColor(getResources().getColor(2131099669));
                        textView.setText(welcomeText);
                    }
                    for (int i = 0; i < autoReplyInfo.getActionTable().size(); i++) {
                        String title = autoReplyInfo.getActionTable().get(i).getTitle();
                        View viewInflate2 = LayoutInflater.from(this).inflate(2131558487, (ViewGroup) null, false);
                        linearLayout.addView(viewInflate2);
                        ((TextView) viewInflate2.findViewById(2131366986)).setText(title);
                    }
                }
            } else {
                this.l.setBackgroundResource(2131232529);
                this.k.setBackgroundResource(2131232528);
                this.g.setVisibility(0);
                this.n.setVisibility(0);
                this.o.removeAllViews();
                this.o.addView(this.m);
            }
            this.k.setOnClickListener(new a(autoReplyInfo));
            this.l.setOnClickListener(new b(autoReplyInfo));
            this.n.setOnClickListener(new c(autoReplyInfo));
        }
    }

    public final void e(AutoReplyInfo autoReplyInfo) {
        ViewStub viewStub;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220316859")) {
            iSurgeon.surgeon$dispatch("220316859", new Object[]{this, autoReplyInfo});
            return;
        }
        if (this.r == null && (viewStub = (ViewStub) findViewById(2131364060)) != null) {
            this.r = viewStub.inflate();
        }
        if (this.r != null) {
            if (!autoReplyInfo.isWorkTimeSwitch()) {
                this.r.setVisibility(8);
                return;
            }
            this.r.setVisibility(0);
            TextView textView = (TextView) this.r.findViewById(2131362281);
            this.h = textView;
            textView.setText(autoReplyInfo.getWorkTimeText());
            this.r.findViewById(2131362279).setOnClickListener(new d(autoReplyInfo));
        }
    }

    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933053232")) {
            iSurgeon.surgeon$dispatch("-1933053232", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && intent != null && i == 1) {
            String stringExtra = intent.getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE);
            String stringExtra2 = intent.getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID);
            if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.t = true;
            if (TextUtils.equals(KEY_REQ_EDIT_WELCOME, stringExtra2)) {
                AutoReplyInfo autoReplyInfo = this.p;
                if (autoReplyInfo != null) {
                    autoReplyInfo.setWelcomeText(stringExtra);
                }
                this.g.setText(stringExtra);
                return;
            }
            if (TextUtils.equals(KEY_REQ_EDIT_WORKING, stringExtra2)) {
                AutoReplyInfo autoReplyInfo2 = this.p;
                if (autoReplyInfo2 != null) {
                    autoReplyInfo2.setWorkTimeText(stringExtra);
                }
                this.h.setText(stringExtra);
                return;
            }
            if (TextUtils.equals(KEY_REQ_EDIT_HOLIDAY, stringExtra2)) {
                AutoReplyInfo autoReplyInfo3 = this.p;
                if (autoReplyInfo3 != null) {
                    autoReplyInfo3.setHolidayText(stringExtra);
                }
                this.i.setText(stringExtra);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297184463")) {
            iSurgeon.surgeon$dispatch("1297184463", new Object[]{this, view});
            return;
        }
        int id = view.getId();
        AutoReplyInfo autoReplyInfo = this.p;
        if (autoReplyInfo == null) {
            return;
        }
        if (id == 2131364058) {
            this.t = true;
            autoReplyInfo.setWelcomeSwitch(!autoReplyInfo.isWelcomeSwitch());
            b(this.c, this.p.isWelcomeSwitch());
            d(this.p);
            return;
        }
        if (id == 2131364061) {
            this.t = true;
            autoReplyInfo.setWorkTimeSwitch(!autoReplyInfo.isWorkTimeSwitch());
            b(this.d, this.p.isWorkTimeSwitch());
            e(this.p);
            return;
        }
        if (id == 2131364016) {
            this.t = true;
            autoReplyInfo.setHolidaySwitch(!autoReplyInfo.isHolidaySwitch());
            b(this.e, this.p.isHolidaySwitch());
            a(this.p);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814196111")) {
            iSurgeon.surgeon$dispatch("-1814196111", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558878);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1900799273")) {
            iSurgeon2.surgeon$dispatch("1900799273", new Object[]{this});
        } else {
            this.a = (LinearLayout) findViewById(2131362901);
            this.c = (SingleLineItem) findViewById(2131364058);
            this.d = (SingleLineItem) findViewById(2131364061);
            this.e = (SingleLineItem) findViewById(2131364016);
            this.b = (LinearLayout) findViewById(2131362277);
            TextView textView = (TextView) findViewById(2131362278);
            String string = getResources().getString(2131888051);
            String string2 = getResources().getString(2131888052);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-727123585")) {
                iSurgeon3.surgeon$dispatch("-727123585", new Object[]{this, textView, string, string2});
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
                    int iIndexOf = string2.toLowerCase().indexOf(string.toLowerCase());
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(2131099659)), iIndexOf, string.length() + iIndexOf, 33);
                    textView.setText(spannableStringBuilder);
                } catch (Exception unused) {
                    textView.setText(string2);
                }
            }
            this.c.setOnClickListener(this);
            this.d.setOnClickListener(this);
            this.e.setOnClickListener(this);
            c(this.c, getResources().getString(2131888054));
            c(this.d, getResources().getString(2131888055));
            c(this.e, getResources().getString(2131888050));
        }
        LinearLayout linearLayout = this.a;
        ep1.a aVar = new ep1.a();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(linearLayout, aVar);
        setStatusBarTranslucent();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2106532051")) {
            iSurgeon4.surgeon$dispatch("2106532051", new Object[]{this});
        } else {
            xp1.a aVarE = ((l) m.a().b(l.class)).e(this);
            aVarE.useImmersivePadding();
            aVarE.setTitle(getResources().getString(2131888053));
            aVarE.setRightActionValueAndListener(getResources().getString(2131889041), new ep1.b(this));
            aVarE.setBackActionListener(new ep1.c(this));
            View viewFindViewById = findViewById(2131366851);
            this.a.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.a.addView(view, 0);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1405200892")) {
            iSurgeon5.surgeon$dispatch("-1405200892", new Object[]{this});
            return;
        }
        gp1.a aVar2 = new gp1.a();
        this.f = aVar2;
        aVar2.c(this);
        this.f.a();
    }

    @Override // gp1.c
    public void onSaveFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462618980")) {
            iSurgeon.surgeon$dispatch("1462618980", new Object[]{this});
        } else {
            Toast.makeText(this, getResources().getString(2131889039), 0).show();
        }
    }

    @Override // gp1.c
    public void onSaveSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940852645")) {
            iSurgeon.surgeon$dispatch("940852645", new Object[]{this});
        } else {
            this.t = false;
            Toast.makeText(this, getResources().getString(2131889040), 0).show();
        }
    }

    @Override // gp1.c
    public void refreshView(AutoReplyInfo autoReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874801125")) {
            iSurgeon.surgeon$dispatch("-1874801125", new Object[]{this, autoReplyInfo});
            return;
        }
        if (autoReplyInfo == null) {
            return;
        }
        this.p = autoReplyInfo;
        b(this.c, autoReplyInfo.isWelcomeSwitch());
        b(this.e, this.p.isHolidaySwitch());
        b(this.d, this.p.isWorkTimeSwitch());
        d(this.p);
        e(this.p);
        a(this.p);
    }
}
