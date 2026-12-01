package com.lazada.msg.ui.quickandautoreply;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.bases.AbsBaseActivity;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import com.lazada.msg.ui.view.common.SingleLineItem;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.message.kit.OpenKVStore;
import com.taobao.uikit.feature.view.TRecyclerView;
import dp1.l;
import dp1.m;
import ep1.j;
import ep1.k;
import ep1.n;
import ep1.o;
import fp1.c;
import gp1.e;
import gp1.f;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import xp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class QuickReplySettingActivity extends AbsBaseActivity implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int REQ_CODE = 1;
    public static final String REQ_SETTING_KEY_ID = "req_setting_key_id";
    public static final String REQ_SETTING_KEY_VALUE = "req_setting_key_value";
    public TRecyclerView a;
    public RelativeLayout b;
    public View c;
    public SingleLineItem d;
    public c e;
    public ArrayList f;
    public f g;
    public TextView h;
    public LinearLayout i;
    public boolean j = true;

    public static void access$000(QuickReplySettingActivity quickReplySettingActivity, String str) {
        quickReplySettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366181878")) {
            iSurgeon.surgeon$dispatch("1366181878", new Object[]{quickReplySettingActivity, str});
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(quickReplySettingActivity).setItems(new String[]{quickReplySettingActivity.getResources().getString(2131888976)}, new o(quickReplySettingActivity, str)).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919724182")) {
            iSurgeon.surgeon$dispatch("1919724182", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && intent != null && i == 1) {
            String stringExtra = intent.getStringExtra(REQ_SETTING_KEY_VALUE);
            String stringExtra2 = intent.getStringExtra(REQ_SETTING_KEY_ID);
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(stringExtra2)) {
                if (this.f != null) {
                    while (i3 < this.f.size()) {
                        arrayList.add(((SellerQuickReplyInfo) this.f.get(i3)).value);
                        i3++;
                    }
                }
                arrayList.add(stringExtra);
            } else if (this.f != null) {
                while (i3 < this.f.size()) {
                    if (TextUtils.equals(((SellerQuickReplyInfo) this.f.get(i3)).id, stringExtra2)) {
                        arrayList.add(stringExtra);
                    } else {
                        arrayList.add(((SellerQuickReplyInfo) this.f.get(i3)).value);
                    }
                    i3++;
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.g.c(arrayList);
        }
    }

    @Override // gp1.e
    public void onAddMessageEnable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523420920")) {
            iSurgeon.surgeon$dispatch("523420920", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            this.h.setClickable(true);
            this.h.setEnabled(true);
            this.h.setFocusable(true);
            this.h.setBackgroundResource(2131099649);
            this.h.setTextColor(getResources().getColor(2131099663));
            return;
        }
        this.h.setClickable(false);
        this.h.setEnabled(false);
        this.h.setFocusable(false);
        this.h.setBackgroundResource(2131099696);
        this.h.setTextColor(getResources().getColor(2131099667));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lazada.msg.ui.bases.AbsBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918174571")) {
            iSurgeon.surgeon$dispatch("1918174571", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558517);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-913412497")) {
            iSurgeon2.surgeon$dispatch("-913412497", new Object[]{this});
        } else {
            this.b = (RelativeLayout) findViewById(2131362901);
            this.a = findViewById(2131365108);
            this.h = (TextView) findViewById(2131365659);
            this.a.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RelativeLayout relativeLayout = this.b;
        j jVar = new j();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(relativeLayout, jVar);
        setStatusBarTranslucent();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1933547289")) {
            iSurgeon3.surgeon$dispatch("1933547289", new Object[]{this});
        } else {
            a aVarE = ((l) m.a().b(l.class)).e(this);
            aVarE.useImmersivePadding();
            aVarE.setTitle(getResources().getString(2131888120));
            aVarE.setBackActionListener(new n(this));
            View viewFindViewById = findViewById(2131366851);
            this.b.removeView(viewFindViewById);
            View view = (View) aVarE;
            view.setId(viewFindViewById.getId());
            this.b.addView(view, 0);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "75554634")) {
            iSurgeon4.surgeon$dispatch("75554634", new Object[]{this});
        } else {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            c cVar = new c();
            cVar.a = arrayList;
            cVar.b = this;
            this.e = cVar;
            this.a.setAdapter(cVar);
            f fVar = new f();
            this.g = fVar;
            fVar.d(this);
            if (TextUtils.equals(OpenKVStore.getStringKV("quick_reply_key_match"), ConnectionServiceManager.TYPE_NONE)) {
                this.j = false;
            } else {
                this.j = true;
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-774402078")) {
            iSurgeon5.surgeon$dispatch("-774402078", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(this).inflate(2131558516, (ViewGroup) null, false);
            this.c = viewInflate;
            this.d = (SingleLineItem) viewInflate.findViewById(2131364020);
            this.i = (LinearLayout) this.c.findViewById(2131363755);
            this.d.setLeftTextValue(getResources().getString(2131888113));
            this.d.getLeftContent().setTypeface(Typeface.DEFAULT_BOLD);
            this.d.setRightContainerVisible(8);
            this.d.setRightSwitchBtnVisible(0);
            this.d.setRightSwtichBtnBackground(2131232600);
            if (this.j) {
                this.d.setRightSwtichBtnBackground(2131232600);
            } else {
                this.d.setRightSwtichBtnBackground(2131232598);
            }
            this.a.addHeaderView(this.c);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1953399168")) {
            iSurgeon6.surgeon$dispatch("-1953399168", new Object[]{this});
        } else {
            this.e.p(new k(this));
            this.h.setOnClickListener(new ep1.l(this));
            this.d.setOnClickListener(new ep1.m(this));
        }
        this.g.b();
    }

    @Override // gp1.e
    public void onDeleteSuccess(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806788951")) {
            iSurgeon.surgeon$dispatch("806788951", new Object[]{this, str});
            return;
        }
        if (this.f != null) {
            for (int i = 0; i < this.f.size(); i++) {
                if (TextUtils.equals(str, ((SellerQuickReplyInfo) this.f.get(i)).id)) {
                    this.f.remove(i);
                    break;
                }
            }
            ArrayList arrayList = this.f;
            if (arrayList == null || arrayList.isEmpty()) {
                this.i.setVisibility(0);
            }
            this.e.notifyDataSetChanged();
        }
    }

    @Override // gp1.e
    public void showEmptyView(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6044093")) {
            iSurgeon.surgeon$dispatch("-6044093", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
    }

    @Override // gp1.e
    public void showQuickList(List<SellerQuickReplyInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044571753")) {
            iSurgeon.surgeon$dispatch("1044571753", new Object[]{this, list});
        } else if (list != null) {
            this.f.clear();
            this.f.addAll(list);
            this.e.notifyDataSetChanged();
        }
    }
}
