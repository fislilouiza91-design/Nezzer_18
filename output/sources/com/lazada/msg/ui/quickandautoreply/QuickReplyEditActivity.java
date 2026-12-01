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
import androidx.core.view.d1;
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

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f48152k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f48153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f48154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EditText f48155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f48156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f48157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f48158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f48159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f48160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f48161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f48162j;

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
            this.f48160h = getIntent().getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID);
            this.f48159g = getIntent().getStringExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1520129385")) {
            iSurgeon3.surgeon$dispatch("-1520129385", new Object[]{this});
        } else {
            this.f48162j = (TextView) findViewById(2131363203);
            this.f48153a = findViewById(2131363213);
            this.f48154b = findViewById(2131363201);
            this.f48155c = (EditText) findViewById(2131363205);
            this.f48161i = (TextView) findViewById(2131363209);
            if (TextUtils.isEmpty(this.f48159g)) {
                this.f48162j.setText(getResources().getString(2131888118));
            } else {
                this.f48155c.setText(this.f48159g);
                this.f48162j.setText(getResources().getString(2131888119));
            }
            this.f48156d = (TextView) findViewById(2131363209);
            this.f48157e = (TextView) findViewById(2131363214);
            this.f48158f = (LinearLayout) findViewById(2131363199);
            this.f48154b.startAnimation(AnimationUtils.loadAnimation(this, 2130772006));
        }
        View view = this.f48153a;
        j jVar = new j();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.i.u(view, jVar);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1590498635")) {
            iSurgeon4.surgeon$dispatch("-1590498635", new Object[]{this});
        } else {
            this.f48155c.getViewTreeObserver().addOnGlobalLayoutListener(new f(this));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-602052952")) {
            iSurgeon5.surgeon$dispatch("-602052952", new Object[]{this});
            return;
        }
        this.f48158f.setOnClickListener(new g(this));
        this.f48157e.setOnClickListener(new h(this));
        this.f48155c.addTextChangedListener(new i(this));
    }
}
