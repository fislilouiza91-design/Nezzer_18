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
import androidx.core.view.d1;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f48122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f48123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SingleLineItem f48124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SingleLineItem f48125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SingleLineItem f48126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public gp1.a f48127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f48128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f48129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f48130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f48131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f48132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f48133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f48134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f48135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinearLayout f48136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AutoReplyInfo f48137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f48138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f48139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f48140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f48141t = false;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AutoReplyInfo f48142a;

        public a(AutoReplyInfo autoReplyInfo) {
            this.f48142a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-799970881")) {
                iSurgeon.surgeon$dispatch("-799970881", new Object[]{this, view});
                return;
            }
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            autoReplySettingActivity.f48141t = true;
            autoReplySettingActivity.f48137p.setActionSwitch(false);
            autoReplySettingActivity.d(this.f48142a);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AutoReplyInfo f48144a;

        public b(AutoReplyInfo autoReplyInfo) {
            this.f48144a = autoReplyInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1484892574")) {
                iSurgeon.surgeon$dispatch("1484892574", new Object[]{this, view});
                return;
            }
            AutoReplySettingActivity autoReplySettingActivity = AutoReplySettingActivity.this;
            autoReplySettingActivity.f48141t = true;
            autoReplySettingActivity.f48137p.setActionSwitch(true);
            autoReplySettingActivity.d(this.f48144a);
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AutoReplyInfo f48146a;

        public c(AutoReplyInfo autoReplyInfo) {
            this.f48146a = autoReplyInfo;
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
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.f48146a.getWelcomeText());
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, AutoReplySettingActivity.KEY_REQ_EDIT_WELCOME);
            autoReplySettingActivity.startActivityForResult(intent, 1);
            autoReplySettingActivity.overridePendingTransition(0, 0);
        }
    }

    public class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AutoReplyInfo f48148a;

        public d(AutoReplyInfo autoReplyInfo) {
            this.f48148a = autoReplyInfo;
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
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.f48148a.getWorkTimeText());
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, AutoReplySettingActivity.KEY_REQ_EDIT_WORKING);
            autoReplySettingActivity.startActivityForResult(intent, 1);
            autoReplySettingActivity.overridePendingTransition(0, 0);
        }
    }

    public class e implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AutoReplyInfo f48150a;

        public e(AutoReplyInfo autoReplyInfo) {
            this.f48150a = autoReplyInfo;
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
            intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, this.f48150a.getHolidayText());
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
        if (this.f48140s == null && (viewStub = (ViewStub) findViewById(2131364017)) != null) {
            this.f48140s = viewStub.inflate();
        }
        if (this.f48140s != null) {
            if (autoReplyInfo.isHolidaySwitch()) {
                this.f48140s.setVisibility(0);
            } else {
                this.f48140s.setVisibility(8);
            }
            TextView textView = (TextView) this.f48140s.findViewById(2131362281);
            this.f48130i = textView;
            textView.setText(autoReplyInfo.getHolidayText());
            this.f48140s.findViewById(2131362279).setOnClickListener(new e(autoReplyInfo));
        }
    }

    public final void b(SingleLineItem singleLineItem, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943410764")) {
            iSurgeon.surgeon$dispatch("-1943410764", new Object[]{this, singleLineItem, Boolean.valueOf(z12)});
        } else if (z12) {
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
        if (this.f48138q == null) {
            ViewStub viewStub = (ViewStub) findViewById(2131364059);
            if (viewStub != null) {
                this.f48138q = viewStub.inflate();
            }
            View view = this.f48138q;
            if (view != null) {
                this.f48128g = (TextView) view.findViewById(2131362281);
                this.f48131j = (LinearLayout) this.f48138q.findViewById(2131362274);
                this.f48132k = (ImageView) this.f48138q.findViewById(2131362558);
                this.f48133l = (ImageView) this.f48138q.findViewById(2131362273);
                this.f48134m = (TextView) this.f48138q.findViewById(2131362275);
                this.f48135n = (TextView) this.f48138q.findViewById(2131362279);
                this.f48136o = (LinearLayout) this.f48138q.findViewById(2131362276);
            }
        }
        if (this.f48138q != null) {
            if (!autoReplyInfo.isWelcomeSwitch()) {
                this.f48138q.setVisibility(8);
                this.f48123b.setVisibility(8);
                return;
            }
            this.f48138q.setVisibility(0);
            this.f48123b.setVisibility(0);
            this.f48131j.setVisibility(0);
            this.f48132k.setVisibility(0);
            this.f48133l.setVisibility(0);
            this.f48128g.setText(autoReplyInfo.getWelcomeText());
            if (autoReplyInfo.getActionTable() == null || autoReplyInfo.getActionTable().isEmpty()) {
                this.f48134m.setTextColor(getResources().getColor(2131099679));
            } else {
                this.f48134m.setTextColor(getResources().getColor(2131099669));
            }
            if (autoReplyInfo.isActionSwitch()) {
                this.f48133l.setBackgroundResource(2131232528);
                this.f48132k.setBackgroundResource(2131232529);
                this.f48128g.setVisibility(8);
                this.f48135n.setVisibility(8);
                LinearLayout linearLayout = this.f48136o;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1364005393")) {
                    iSurgeon2.surgeon$dispatch("-1364005393", new Object[]{this, linearLayout, autoReplyInfo});
                } else if (autoReplyInfo.getActionTable() != null) {
                    linearLayout.removeAllViews();
                    linearLayout.addView(this.f48134m);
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
                    for (int i12 = 0; i12 < autoReplyInfo.getActionTable().size(); i12++) {
                        String title = autoReplyInfo.getActionTable().get(i12).getTitle();
                        View viewInflate2 = LayoutInflater.from(this).inflate(2131558487, (ViewGroup) null, false);
                        linearLayout.addView(viewInflate2);
                        ((TextView) viewInflate2.findViewById(2131366986)).setText(title);
                    }
                }
            } else {
                this.f48133l.setBackgroundResource(2131232529);
                this.f48132k.setBackgroundResource(2131232528);
                this.f48128g.setVisibility(0);
                this.f48135n.setVisibility(0);
                this.f48136o.removeAllViews();
                this.f48136o.addView(this.f48134m);
            }
            this.f48132k.setOnClickListener(new a(autoReplyInfo));
            this.f48133l.setOnClickListener(new b(autoReplyInfo));
            this.f48135n.setOnClickListener(new c(autoReplyInfo));
        }
    }

    public final void e(AutoReplyInfo autoReplyInfo) {
        ViewStub viewStub;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220316859")) {
            iSurgeon.surgeon$dispatch("220316859", new Object[]{this, autoReplyInfo});
            return;
        }
        if (this.f48139r == null && (viewStub = (ViewStub) findViewById(2131364060)) != null) {
            this.f48139r = viewStub.inflate();
        }
        if (this.f48139r != null) {
            if (!autoReplyInfo.isWorkTimeSwitch()) {
                this.f48139r.setVisibility(8);
                return;
            }
            this.f48139r.setVisibility(0);
            TextView textView = (TextView) this.f48139r.findViewById(2131362281);
            this.f48129h = textView;
            textView.setText(autoReplyInfo.getWorkTimeText());
            this.f48139r.findViewById(2131362279).setOnClickListener(new d(autoReplyInfo));
        }
    }

    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onActivityResult(int i12, int i13, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933053232")) {
            iSurgeon.surgeon$dispatch("-1933053232", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), intent});
            return;
        }
        super.onActivityResult(i12, i13, intent);
        if (i13 == -1 && intent != null && i12 == 1) {
            String stringExtra = intent.getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE);
            String stringExtra2 = intent.getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID);
            if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.f48141t = true;
            if (TextUtils.equals(KEY_REQ_EDIT_WELCOME, stringExtra2)) {
                AutoReplyInfo autoReplyInfo = this.f48137p;
                if (autoReplyInfo != null) {
                    autoReplyInfo.setWelcomeText(stringExtra);
                }
                this.f48128g.setText(stringExtra);
                return;
            }
            if (TextUtils.equals(KEY_REQ_EDIT_WORKING, stringExtra2)) {
                AutoReplyInfo autoReplyInfo2 = this.f48137p;
                if (autoReplyInfo2 != null) {
                    autoReplyInfo2.setWorkTimeText(stringExtra);
                }
                this.f48129h.setText(stringExtra);
                return;
            }
            if (TextUtils.equals(KEY_REQ_EDIT_HOLIDAY, stringExtra2)) {
                AutoReplyInfo autoReplyInfo3 = this.f48137p;
                if (autoReplyInfo3 != null) {
                    autoReplyInfo3.setHolidayText(stringExtra);
                }
                this.f48130i.setText(stringExtra);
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
        AutoReplyInfo autoReplyInfo = this.f48137p;
        if (autoReplyInfo == null) {
            return;
        }
        if (id == 2131364058) {
            this.f48141t = true;
            autoReplyInfo.setWelcomeSwitch(!autoReplyInfo.isWelcomeSwitch());
            b(this.f48124c, this.f48137p.isWelcomeSwitch());
            d(this.f48137p);
            return;
        }
        if (id == 2131364061) {
            this.f48141t = true;
            autoReplyInfo.setWorkTimeSwitch(!autoReplyInfo.isWorkTimeSwitch());
            b(this.f48125d, this.f48137p.isWorkTimeSwitch());
            e(this.f48137p);
            return;
        }
        if (id == 2131364016) {
            this.f48141t = true;
            autoReplyInfo.setHolidaySwitch(!autoReplyInfo.isHolidaySwitch());
            b(this.f48126e, this.f48137p.isHolidaySwitch());
            a(this.f48137p);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
            this.f48122a = (LinearLayout) findViewById(2131362901);
            this.f48124c = (SingleLineItem) findViewById(2131364058);
            this.f48125d = (SingleLineItem) findViewById(2131364061);
            this.f48126e = (SingleLineItem) findViewById(2131364016);
            this.f48123b = (LinearLayout) findViewById(2131362277);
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
            this.f48124c.setOnClickListener(this);
            this.f48125d.setOnClickListener(this);
            this.f48126e.setOnClickListener(this);
            c(this.f48124c, getResources().getString(2131888054));
            c(this.f48125d, getResources().getString(2131888055));
            c(this.f48126e, getResources().getString(2131888050));
        }
        LinearLayout linearLayout = this.f48122a;
        ep1.a aVar = new ep1.a();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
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
            this.f48122a.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.f48122a.addView(view, 0);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1405200892")) {
            iSurgeon5.surgeon$dispatch("-1405200892", new Object[]{this});
            return;
        }
        gp1.a aVar2 = new gp1.a();
        this.f48127f = aVar2;
        aVar2.c(this);
        this.f48127f.a();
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
            this.f48141t = false;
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
        this.f48137p = autoReplyInfo;
        b(this.f48124c, autoReplyInfo.isWelcomeSwitch());
        b(this.f48126e, this.f48137p.isHolidaySwitch());
        b(this.f48125d, this.f48137p.isWorkTimeSwitch());
        d(this.f48137p);
        e(this.f48137p);
        a(this.f48137p);
    }
}
