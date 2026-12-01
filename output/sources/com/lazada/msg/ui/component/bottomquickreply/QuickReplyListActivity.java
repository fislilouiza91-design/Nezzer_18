package com.lazada.msg.ui.component.bottomquickreply;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import dp1.l;
import dp1.m;
import ep1.e;
import java.util.ArrayList;
import java.util.WeakHashMap;
import rm1.b;
import rm1.c;
import rm1.d;
import rm1.f;
import xp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class QuickReplyListActivity extends AbsBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f47775e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f47776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f47777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f47778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f47779d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388827675")) {
            iSurgeon.surgeon$dispatch("-1388827675", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558940);
        this.f47777b = (LinearLayout) findViewById(2131362901);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131365754);
        this.f47776a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        RecyclerView recyclerView2 = this.f47776a;
        androidx.credentials.playservices.f fVar = new androidx.credentials.playservices.f(this);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.i.u(recyclerView2, fVar);
        setStatusBarTranslucent();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "935824351")) {
            iSurgeon2.surgeon$dispatch("935824351", new Object[]{this});
        } else {
            a aVarE = ((l) m.a().b(l.class)).e(this);
            aVarE.useImmersivePadding();
            aVarE.setTitle(getResources().getString(2131888120));
            aVarE.setBackActionListener(new b(this));
            View viewFindViewById = findViewById(2131366851);
            this.f47777b.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.f47777b.addView(view, 0);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-333568240")) {
            iSurgeon3.surgeon$dispatch("-333568240", new Object[]{this});
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f47778c = arrayList;
        f fVar2 = new f();
        fVar2.f67551a = arrayList;
        fVar2.f67552b = this;
        this.f47779d = fVar2;
        this.f47776a.setAdapter(fVar2);
        this.f47779d.notifyDataSetChanged();
        this.f47779d.p(new c(this));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "224741301")) {
            iSurgeon4.surgeon$dispatch("224741301", new Object[]{this});
        } else {
            e.b().e(new d(this), false);
        }
    }
}
