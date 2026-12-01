package com.lazada.msg.ui.component.bottomquickreply;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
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
    public static final /* synthetic */ int e = 0;
    public RecyclerView a;
    public LinearLayout b;
    public ArrayList c;
    public f d;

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
        this.b = (LinearLayout) findViewById(2131362901);
        RecyclerView recyclerViewFindViewById = findViewById(2131365754);
        this.a = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this, 1, false));
        RecyclerView recyclerView = this.a;
        androidx.credentials.playservices.f fVar = new androidx.credentials.playservices.f(this);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(recyclerView, fVar);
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
            this.b.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.b.addView(view, 0);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-333568240")) {
            iSurgeon3.surgeon$dispatch("-333568240", new Object[]{this});
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        f fVar2 = new f();
        fVar2.a = arrayList;
        fVar2.b = this;
        this.d = fVar2;
        this.a.setAdapter(fVar2);
        this.d.notifyDataSetChanged();
        this.d.p(new c(this));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "224741301")) {
            iSurgeon4.surgeon$dispatch("224741301", new Object[]{this});
        } else {
            e.b().e(new d(this), false);
        }
    }
}
