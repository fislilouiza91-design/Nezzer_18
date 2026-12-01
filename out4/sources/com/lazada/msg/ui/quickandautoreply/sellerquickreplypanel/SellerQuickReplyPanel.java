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
    public final RecyclerView a;
    public final e b;
    public final ArrayList c;
    public final Context d;
    public a e;
    public EventListener mEventListener;

    public interface a {
    }

    public SellerQuickReplyPanel(Context context) {
        this(context, null);
    }

    public void doFilterQuickReplyKeyWork(String str) {
        e eVar = this.b;
        ArrayList arrayList = this.c;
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
        for (int i = 0; i < listC.size(); i++) {
            if (listC.get(i).value.toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(listC.get(i));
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
            this.e = aVar;
        }
    }

    public SellerQuickReplyPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SellerQuickReplyPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972920594")) {
            iSurgeon.surgeon$dispatch("-972920594", new Object[]{this, context});
            return;
        }
        LayoutInflater.from(context).inflate(2131560115, this);
        this.d = context;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2138924086")) {
            iSurgeon2.surgeon$dispatch("-2138924086", new Object[]{this});
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            Context context2 = this.d;
            e eVar = new e();
            eVar.a = context2;
            eVar.b = arrayList;
            this.b = eVar;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2090361718")) {
            iSurgeon3.surgeon$dispatch("2090361718", new Object[]{this});
            return;
        }
        RecyclerView recyclerViewFindViewById = findViewById(2131365749);
        this.a = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.d, 0, false));
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(2131166402);
        this.a.addItemDecoration(new d(dimensionPixelOffset, dimensionPixelOffset));
        this.a.setAdapter(this.b);
        this.b.q(new com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a(this));
    }
}
