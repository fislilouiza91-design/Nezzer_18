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
    public RelativeLayout a;
    public RelativeLayout b;
    public TextView c;
    public TextView d;
    public TextView e;
    public qo1.d f;
    public List<LanguageBean> g;
    public String h;
    public String i;
    public String j;
    public String k;
    public RelativeLayout l;
    public String m;
    public n n;
    public AlertDialog o;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ po1.a a;

        public a(po1.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "333504219")) {
                iSurgeon.surgeon$dispatch("333504219", new Object[]{this});
                return;
            }
            po1.a aVar = this.a;
            List<LanguageBean> listE = aVar.e();
            TranslationSettingActivity translationSettingActivity = TranslationSettingActivity.this;
            translationSettingActivity.g = listE;
            if (!TextUtils.isEmpty(aVar.a())) {
                translationSettingActivity.i = aVar.a();
                translationSettingActivity.c.setText(aVar.b());
            }
            if (!TextUtils.isEmpty(aVar.c())) {
                translationSettingActivity.k = aVar.c();
                translationSettingActivity.d.setText(aVar.d());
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
        if (TextUtils.isEmpty(str) || translationSettingActivity.g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < translationSettingActivity.g.size(); i++) {
            LanguageBean languageBean = translationSettingActivity.g.get(i);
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
        translationSettingActivity.k = ((LanguageBean) arrayList.get(0)).getBreviary();
        translationSettingActivity.j = ((LanguageBean) arrayList.get(0)).getLangName();
        translationSettingActivity.d.setText(((LanguageBean) arrayList.get(0)).getLangName());
    }

    public static List access$800(TranslationSettingActivity translationSettingActivity, String str) {
        translationSettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349931561")) {
            return (List) iSurgeon.surgeon$dispatch("349931561", new Object[]{translationSettingActivity, str});
        }
        if (translationSettingActivity.g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < translationSettingActivity.g.size(); i++) {
            LanguageBean languageBean = translationSettingActivity.g.get(i);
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
        AlertDialog alertDialog = this.o;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.o.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329881022")) {
            iSurgeon.surgeon$dispatch("1329881022", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558941);
        this.m = getIntent().getStringExtra("account_id");
        setStatusBarTranslucent();
        n nVar = new n(this.m, this);
        this.n = nVar;
        this.i = nVar.b();
        this.h = this.n.c();
        this.k = this.n.d();
        this.j = this.n.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "565743875")) {
            iSurgeon2.surgeon$dispatch("565743875", new Object[]{this});
        } else {
            this.l = (RelativeLayout) findViewById(2131366346);
            this.a = (RelativeLayout) findViewById(2131365919);
            this.b = (RelativeLayout) findViewById(2131365920);
            this.c = (TextView) findViewById(2131367969);
            this.d = (TextView) findViewById(2131368042);
            this.e = (TextView) findViewById(2131362559);
            if (TextUtils.isEmpty(this.h)) {
                this.c.setText(2131889096);
            } else {
                this.c.setText(this.h);
            }
            if (TextUtils.isEmpty(this.j)) {
                this.d.setText(2131889098);
            } else {
                this.d.setText(this.j);
            }
            this.e.setText(Env.getApplication().getResources().getString(2131889083));
            this.a.setOnClickListener(new k(this));
            this.b.setOnClickListener(new l(this));
            this.e.setOnClickListener(new m(this));
        }
        RelativeLayout relativeLayout = this.l;
        i iVar = new i();
        WeakHashMap weakHashMap = ViewCompat.a;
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
            this.l.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.l.addView(view, 0);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1810466550")) {
            iSurgeon4.surgeon$dispatch("-1810466550", new Object[]{this});
        } else {
            MsgUIParamsProvider msgUIParamsProvider = ConfigManager.getInstance().getMsgUIParamsProvider();
            if (msgUIParamsProvider != null && (i = msgUIParamsProvider.settingActivityBottomBtnBackground()) > 0) {
                this.e.setBackgroundResource(i);
            }
        }
        this.n.k(this);
        showLoadingDialog();
        this.n.f();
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
        this.n.h(this.i, this.h);
        this.n.i(this.k, this.j);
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
        this.o = alertDialogCreate;
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable());
        this.o.show();
        this.o.setContentView(2131560862);
        this.o.setCanceledOnTouchOutside(false);
    }
}
