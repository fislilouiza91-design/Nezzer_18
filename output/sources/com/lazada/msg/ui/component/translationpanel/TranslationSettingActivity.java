package com.lazada.msg.ui.component.translationpanel;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.MsgUIParamsProvider;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TranslationSettingActivity extends AbsBaseActivity implements n.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String EXTRA_ACCOUNT_ID = "account_id";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RelativeLayout f47987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RelativeLayout f47988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f47989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f47990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f47991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public qo1.d f47992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<LanguageBean> f47993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f47994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f47995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f47996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f47997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RelativeLayout f47998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f47999m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n f48000n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AlertDialog f48001o;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ po1.a f48002a;

        public a(po1.a aVar) {
            this.f48002a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "333504219")) {
                iSurgeon.surgeon$dispatch("333504219", new Object[]{this});
                return;
            }
            po1.a aVar = this.f48002a;
            List<LanguageBean> listE = aVar.e();
            TranslationSettingActivity translationSettingActivity = TranslationSettingActivity.this;
            translationSettingActivity.f47993g = listE;
            if (!TextUtils.isEmpty(aVar.a())) {
                translationSettingActivity.f47995i = aVar.a();
                translationSettingActivity.f47989c.setText(aVar.b());
            }
            if (!TextUtils.isEmpty(aVar.c())) {
                translationSettingActivity.f47997k = aVar.c();
                translationSettingActivity.f47990d.setText(aVar.d());
            }
            translationSettingActivity.dismissLoadingDialog();
        }
    }

    public static void access$700(TranslationSettingActivity translationSettingActivity, String str) {
        translationSettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390970317")) {
            iSurgeon.surgeon$dispatch("-390970317", new Object[]{translationSettingActivity, str});
            return;
        }
        if (TextUtils.isEmpty(str) || translationSettingActivity.f47993g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < translationSettingActivity.f47993g.size(); i12++) {
            LanguageBean languageBean = translationSettingActivity.f47993g.get(i12);
            if (str.equals(languageBean.getBreviary())) {
                if (languageBean.getTargetList() == null) {
                    break;
                }
                arrayList.addAll(languageBean.getTargetList());
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        translationSettingActivity.f47997k = ((LanguageBean) arrayList.get(0)).getBreviary();
        translationSettingActivity.f47996j = ((LanguageBean) arrayList.get(0)).getLangName();
        translationSettingActivity.f47990d.setText(((LanguageBean) arrayList.get(0)).getLangName());
    }

    public static List access$800(TranslationSettingActivity translationSettingActivity, String str) {
        translationSettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349931561")) {
            return (List) iSurgeon.surgeon$dispatch("349931561", new Object[]{translationSettingActivity, str});
        }
        if (translationSettingActivity.f47993g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < translationSettingActivity.f47993g.size(); i12++) {
            LanguageBean languageBean = translationSettingActivity.f47993g.get(i12);
            if (str.equals(languageBean.getBreviary())) {
                if (languageBean.getTargetList() == null) {
                    break;
                }
                arrayList.addAll(languageBean.getTargetList());
                return arrayList;
            }
        }
        return arrayList;
    }

    public void dismissLoadingDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302643337")) {
            iSurgeon.surgeon$dispatch("-302643337", new Object[]{this});
            return;
        }
        AlertDialog alertDialog = this.f48001o;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f48001o.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329881022")) {
            iSurgeon.surgeon$dispatch("1329881022", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558941);
        this.f47999m = getIntent().getStringExtra("account_id");
        setStatusBarTranslucent();
        n nVar = new n(this.f47999m, this);
        this.f48000n = nVar;
        this.f47995i = nVar.b();
        this.f47994h = this.f48000n.c();
        this.f47997k = this.f48000n.d();
        this.f47996j = this.f48000n.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "565743875")) {
            iSurgeon2.surgeon$dispatch("565743875", new Object[]{this});
        } else {
            this.f47998l = (RelativeLayout) findViewById(2131366346);
            this.f47987a = (RelativeLayout) findViewById(2131365919);
            this.f47988b = (RelativeLayout) findViewById(2131365920);
            this.f47989c = (TextView) findViewById(2131367969);
            this.f47990d = (TextView) findViewById(2131368042);
            this.f47991e = (TextView) findViewById(2131362559);
            if (TextUtils.isEmpty(this.f47994h)) {
                this.f47989c.setText(2131889096);
            } else {
                this.f47989c.setText(this.f47994h);
            }
            if (TextUtils.isEmpty(this.f47996j)) {
                this.f47990d.setText(2131889098);
            } else {
                this.f47990d.setText(this.f47996j);
            }
            this.f47991e.setText(Env.getApplication().getResources().getString(2131889083));
            this.f47987a.setOnClickListener(new k(this));
            this.f47988b.setOnClickListener(new l(this));
            this.f47991e.setOnClickListener(new m(this));
        }
        RelativeLayout relativeLayout = this.f47998l;
        i iVar = new i();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.i.u(relativeLayout, iVar);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "204423462")) {
            iSurgeon3.surgeon$dispatch("204423462", new Object[]{this});
        } else {
            xp1.a aVarE = ((dp1.l) dp1.m.a().b(dp1.l.class)).e(this);
            aVarE.useImmersivePadding();
            aVarE.setTitle(Env.getApplication().getResources().getString(2131889094));
            aVarE.setBackActionListener(new j(this));
            View viewFindViewById = findViewById(2131366851);
            this.f47998l.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.f47998l.addView(view, 0);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1810466550")) {
            iSurgeon4.surgeon$dispatch("-1810466550", new Object[]{this});
        } else {
            MsgUIParamsProvider msgUIParamsProvider = ConfigManager.getInstance().getMsgUIParamsProvider();
            if (msgUIParamsProvider != null && (i12 = msgUIParamsProvider.settingActivityBottomBtnBackground()) > 0) {
                this.f47991e.setBackgroundResource(i12);
            }
        }
        this.f48000n.k(this);
        showLoadingDialog();
        this.f48000n.f();
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onGetRemoteLanguage(po1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381439759")) {
            iSurgeon.surgeon$dispatch("1381439759", new Object[]{this, aVar});
        } else {
            runOnUiThread(new a(aVar));
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onSetLanguageFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416367456")) {
            iSurgeon.surgeon$dispatch("-416367456", new Object[]{this});
        }
    }

    @Override // com.lazada.msg.ui.component.translationpanel.n.c
    public void onSetLanguageSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364706537")) {
            iSurgeon.surgeon$dispatch("364706537", new Object[]{this});
            return;
        }
        this.f48000n.h(this.f47995i, this.f47994h);
        this.f48000n.i(this.f47997k, this.f47996j);
        setResult(-1, new Intent());
        finish();
    }

    public void showLoadingDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360603250")) {
            iSurgeon.surgeon$dispatch("1360603250", new Object[]{this});
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
        this.f48001o = alertDialogCreate;
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable());
        this.f48001o.show();
        this.f48001o.setContentView(2131560862);
        this.f48001o.setCanceledOnTouchOutside(false);
    }
}
