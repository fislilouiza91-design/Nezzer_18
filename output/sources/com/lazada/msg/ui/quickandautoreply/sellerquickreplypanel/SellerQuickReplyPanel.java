package com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import com.taobao.message.uicommon.listener.EventListener;
import fp1.e;
import java.util.ArrayList;
import java.util.List;
import no1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SellerQuickReplyPanel extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "SellerQuickReplyPanel";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f48173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f48174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f48175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f48176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f48177e;
    public EventListener mEventListener;

    public interface a {
    }

    public SellerQuickReplyPanel(Context context) {
        this(context, null);
    }

    public void doFilterQuickReplyKeyWork(String str) {
        e eVar = this.f48174b;
        ArrayList arrayList = this.f48175c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88908416")) {
            iSurgeon.surgeon$dispatch("-88908416", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            setVisibility(8);
            return;
        }
        List<SellerQuickReplyInfo> listC = ep1.e.b().c();
        if (listC == null || listC.isEmpty()) {
            setVisibility(8);
            return;
        }
        arrayList.clear();
        for (int i12 = 0; i12 < listC.size(); i12++) {
            if (listC.get(i12).value.toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(listC.get(i12));
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        eVar.p(str);
        eVar.notifyDataSetChanged();
    }

    public void setItemClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042908353")) {
            iSurgeon.surgeon$dispatch("2042908353", new Object[]{this, aVar});
        } else {
            this.f48177e = aVar;
        }
    }

    public SellerQuickReplyPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SellerQuickReplyPanel(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972920594")) {
            iSurgeon.surgeon$dispatch("-972920594", new Object[]{this, context});
            return;
        }
        LayoutInflater.from(context).inflate(2131560115, this);
        this.f48176d = context;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2138924086")) {
            iSurgeon2.surgeon$dispatch("-2138924086", new Object[]{this});
        } else {
            ArrayList arrayList = new ArrayList();
            this.f48175c = arrayList;
            Context context2 = this.f48176d;
            e eVar = new e();
            eVar.f52937a = context2;
            eVar.f52938b = arrayList;
            this.f48174b = eVar;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2090361718")) {
            iSurgeon3.surgeon$dispatch("2090361718", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(2131365749);
        this.f48173a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f48176d, 0, false));
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(2131166402);
        this.f48173a.addItemDecoration(new d(dimensionPixelOffset, dimensionPixelOffset));
        this.f48173a.setAdapter(this.f48174b);
        this.f48174b.q(new com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a(this));
    }
}
