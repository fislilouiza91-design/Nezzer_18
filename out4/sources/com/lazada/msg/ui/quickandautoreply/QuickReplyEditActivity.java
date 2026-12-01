package com.lazada.msg.ui.quickandautoreply;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.alibaba.aliexpress.android.search.widget.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import ep1.f;
import ep1.g;
import ep1.h;
import ep1.i;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class QuickReplyEditActivity extends AbsBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int k = 0;
    public View a;
    public View b;
    public EditText c;
    public TextView d;
    public TextView e;
    public LinearLayout f;
    public String g;
    public String h;
    public TextView i;
    public TextView j;

    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172410947")) {
            iSurgeon.surgeon$dispatch("172410947", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStatusBarTranslucent();
        setContentView(2131558881);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-531162254")) {
            iSurgeon2.surgeon$dispatch("-531162254", new Object[]{this});
        } else {
            this.h = getIntent().getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID);
            this.g = getIntent().getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1520129385")) {
            iSurgeon3.surgeon$dispatch("-1520129385", new Object[]{this});
        } else {
            this.j = (TextView) findViewById(2131363203);
            this.a = findViewById(2131363213);
            this.b = findViewById(2131363201);
            this.c = (EditText) findViewById(2131363205);
            this.i = (TextView) findViewById(2131363209);
            if (TextUtils.isEmpty(this.g)) {
                this.j.setText(getResources().getString(2131888118));
            } else {
                this.c.setText(this.g);
                this.j.setText(getResources().getString(2131888119));
            }
            this.d = (TextView) findViewById(2131363209);
            this.e = (TextView) findViewById(2131363214);
            this.f = (LinearLayout) findViewById(2131363199);
            this.b.startAnimation(AnimationUtils.loadAnimation(this, 2130772006));
        }
        View view = this.a;
        j jVar = new j();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(view, jVar);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1590498635")) {
            iSurgeon4.surgeon$dispatch("-1590498635", new Object[]{this});
        } else {
            this.c.getViewTreeObserver().addOnGlobalLayoutListener(new f(this));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-602052952")) {
            iSurgeon5.surgeon$dispatch("-602052952", new Object[]{this});
            return;
        }
        this.f.setOnClickListener(new g(this));
        this.e.setOnClickListener(new h(this));
        this.c.addTextChangedListener(new i(this));
    }
}
