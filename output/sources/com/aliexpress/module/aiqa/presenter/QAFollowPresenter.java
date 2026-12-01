package com.aliexpress.module.aiqa.presenter;

import android.graphics.Color;
import android.os.Handler;
import android.view.View;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import gj0.b;
import gj0.c;
import gj0.f;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class QAFollowPresenter extends h implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FOLLOW_STATE f28376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RoundedTextView f28377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f28378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f28379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f28380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AEBasicActivity f28383h;

    public enum FOLLOW_STATE {
        STATE_FOLLOWED,
        STATE_TO_FOLLOW
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2127637062")) {
                iSurgeon.surgeon$dispatch("2127637062", new Object[]{this});
            } else {
                QAFollowPresenter.a(QAFollowPresenter.this);
            }
        }
    }

    public static void a(QAFollowPresenter qAFollowPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754290084")) {
            iSurgeon.surgeon$dispatch("-754290084", new Object[]{qAFollowPresenter});
            return;
        }
        String str = qAFollowPresenter.f28381f;
        String str2 = qAFollowPresenter.f28380e;
        c cVar = new c(f.f53738e);
        cVar.putRequest("questionId", str);
        cVar.putRequest("productId", str2);
        cVar.putRequest("clientType", "android");
        b.b().a(4808, cVar, qAFollowPresenter);
    }

    public final void b(boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665279971")) {
            iSurgeon.surgeon$dispatch("1665279971", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        if (z13) {
            c();
        } else {
            d();
        }
        this.f28382g = z12;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632257933")) {
            iSurgeon.surgeon$dispatch("-1632257933", new Object[]{this});
            return;
        }
        this.f28376a = FOLLOW_STATE.STATE_FOLLOWED;
        this.f28377b.setText(2131886286);
        this.f28377b.setTextColor(Color.parseColor("#191919"));
        this.f28377b.setBackgroundColor(Color.parseColor("#F5F5F5"));
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213663855")) {
            iSurgeon.surgeon$dispatch("1213663855", new Object[]{this});
            return;
        }
        this.f28376a = FOLLOW_STATE.STATE_TO_FOLLOW;
        this.f28377b.setText(2131886300);
        this.f28377b.setTextColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
        this.f28377b.setBackgroundColor(Color.parseColor("#FD384F"));
    }

    public final void f(long j12, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2143634562")) {
            iSurgeon.surgeon$dispatch("2143634562", new Object[]{this, str, str2, Long.valueOf(j12), str3});
            return;
        }
        this.f28380e = str2;
        this.f28381f = str;
        this.f28376a = FOLLOW_STATE.STATE_TO_FOLLOW;
    }

    public final void g(RoundedTextView roundedTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579100707")) {
            iSurgeon.surgeon$dispatch("-579100707", new Object[]{this, roundedTextView});
        } else {
            if (roundedTextView == null) {
                return;
            }
            roundedTextView.setVisibility(0);
            this.f28377b = roundedTextView;
            roundedTextView.setOnClickListener(this);
        }
    }

    @Override // com.aliexpress.framework.base.h
    public final void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1505639087")) {
            iSurgeon.surgeon$dispatch("-1505639087", new Object[]{this, businessResult});
            return;
        }
        int i12 = businessResult.mResultCode;
        if (i12 != 0 && i12 == 1) {
            d();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046910633")) {
            iSurgeon.surgeon$dispatch("-2046910633", new Object[]{this, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2126684639")) {
            iSurgeon2.surgeon$dispatch("2126684639", new Object[]{this});
            return;
        }
        FOLLOW_STATE follow_state = this.f28376a;
        FOLLOW_STATE follow_state2 = FOLLOW_STATE.STATE_TO_FOLLOW;
        com.aliexpress.module.aiqa.a aVar = com.aliexpress.module.aiqa.a.f28332a;
        if (follow_state != follow_state2) {
            if (follow_state == FOLLOW_STATE.STATE_FOLLOWED) {
                HashMap map = new HashMap();
                map.put("questionId", this.f28381f);
                map.put("prodId", this.f28380e);
                aVar.a("Page_QandA_Detail", "Follow_Click", "a1z65.QandA_Detail.0.follow_click", map, false);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap(2);
        map2.put("questionId", this.f28381f);
        map2.put("prodId", this.f28380e);
        aVar.a("Page_QandA_Detail", "Follow_Click", "a1z65.QandA_Detail.0.follow_click", map2, false);
        boolean zK = j61.a.b().k();
        AEBasicActivity aEBasicActivity = this.f28383h;
        if (!zK) {
            bg0.a.b(aEBasicActivity, new com.aliexpress.module.aiqa.presenter.a(this));
            return;
        }
        if (!this.f28382g) {
            ej.a.b(aEBasicActivity, aEBasicActivity.getString(2131890439));
            return;
        }
        Handler handler = this.f28378c;
        a aVar2 = this.f28379d;
        handler.removeCallbacks(aVar2);
        handler.postDelayed(aVar2, 300L);
        c();
    }
}
