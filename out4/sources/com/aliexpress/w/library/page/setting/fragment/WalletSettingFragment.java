package com.aliexpress.w.library.page.setting.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.s;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.setting.bean.SettingDTO;
import com.aliexpress.w.library.page.setting.bean.SettingItemDTO;
import com.aliexpress.w.library.widget.CommonError;
import com.aliexpress.w.library.widget.g;
import hd1.e0;
import java.util.List;
import kotlin.Metadata;
import oi.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import re1.a;
import ue1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/setting/fragment/WalletSettingFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletSettingFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public e0 b;
    public b c;

    @Nullable
    public BroadcastReceiver d;
    public a e;

    public static void I2(WalletSettingFragment walletSettingFragment, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990877116")) {
            iSurgeon.surgeon$dispatch("-990877116", new Object[]{walletSettingFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(walletSettingFragment, "this$0");
        boolean zA = iVar.a.a();
        String message = null;
        h hVar = iVar.a;
        if (zA) {
            walletSettingFragment.K2(false);
            e0 e0Var = walletSettingFragment.b;
            if (e0Var == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            e0Var.b.showError(true, message);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, h.e)) {
            walletSettingFragment.K2(true);
            e0 e0Var2 = walletSettingFragment.b;
            if (e0Var2 != null) {
                CommonError.showError$default(e0Var2.b, false, null, 2, null);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        walletSettingFragment.K2(false);
        SettingDTO settingDTO = (SettingDTO) iVar.b;
        if (settingDTO != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-355295528")) {
                iSurgeon2.surgeon$dispatch("-355295528", new Object[]{walletSettingFragment, settingDTO});
                return;
            }
            List<SettingItemDTO> settingItems = settingDTO.getSettingItems();
            if (settingItems != null) {
                a aVar = walletSettingFragment.e;
                if (aVar != null) {
                    aVar.p(settingItems);
                } else {
                    kotlin.jvm.internal.i.o("mAdapter");
                    throw null;
                }
            }
        }
    }

    public static void J2(WalletSettingFragment walletSettingFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163017881")) {
            iSurgeon.surgeon$dispatch("163017881", new Object[]{walletSettingFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(walletSettingFragment, "this$0");
        b bVar = walletSettingFragment.c;
        if (bVar != null) {
            bVar.e();
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060272477")) {
            iSurgeon.surgeon$dispatch("2060272477", new Object[]{this, view});
            return;
        }
        e0 e0VarA = e0.a(view);
        kotlin.jvm.internal.i.e(e0VarA, "bind(root)");
        this.b = e0VarA;
        e0VarA.b().setPadding(0, d.b(getActivity()), 0, 0);
        this.e = new a();
        e0 e0Var = this.b;
        if (e0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        e0Var.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        e0 e0Var2 = this.b;
        if (e0Var2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        a aVar = this.e;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("mAdapter");
            throw null;
        }
        e0Var2.d.setAdapter(aVar);
        int iA = com.aliexpress.service.utils.a.a(getContext(), 12.0f);
        e0 e0Var3 = this.b;
        if (e0Var3 != null) {
            e0Var3.d.addItemDecoration(new g(iA, 0, 0, 0, true));
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631763637")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1631763637", new Object[]{this})).intValue();
        }
        return 2131560064;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235750915")) {
            iSurgeon.surgeon$dispatch("-1235750915", new Object[]{this});
            return;
        }
        this.c = id1.a.g(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1432614430")) {
            iSurgeon2.surgeon$dispatch("-1432614430", new Object[]{this});
        } else {
            Context context = getContext();
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("wallet_change_phone_success");
                intentFilter.addAction("set_payment_password_done");
                ISurgeon iSurgeon3 = $surgeonFlag;
                BroadcastReceiver broadcastReceiver = InstrumentAPI.support(iSurgeon3, "1236076657") ? (BroadcastReceiver) iSurgeon3.surgeon$dispatch("1236076657", new Object[]{this}) : new BroadcastReceiver() { // from class: com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment$makeReceiver$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1577929502")) {
                            iSurgeon4.surgeon$dispatch("-1577929502", new Object[]{this, context2, intent});
                            return;
                        }
                        b bVar = this.this$0.c;
                        if (bVar != null) {
                            bVar.e();
                        } else {
                            kotlin.jvm.internal.i.o("mViewModel");
                            throw null;
                        }
                    }
                };
                this.d = broadcastReceiver;
                l2.a.b(context).c(broadcastReceiver, intentFilter);
            }
        }
        e0 e0Var = this.b;
        if (e0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        e0Var.b.getRefresh().setOnClickListener(new com.aliexpress.android.placeorder.ui.floors.productitem.g(this, 1));
        b bVar = this.c;
        if (bVar != null) {
            bVar.O0().f(this, new s(this, 1));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    public final void K2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315899744")) {
            iSurgeon.surgeon$dispatch("-315899744", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            e0 e0Var = this.b;
            if (e0Var != null) {
                e0Var.c.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        e0 e0Var2 = this.b;
        if (e0Var2 != null) {
            e0Var2.c.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void onDestroy() {
        BroadcastReceiver broadcastReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092491544")) {
            iSurgeon.surgeon$dispatch("1092491544", new Object[]{this});
            return;
        }
        super.onDestroy();
        Context context = getContext();
        if (context == null || (broadcastReceiver = this.d) == null) {
            return;
        }
        l2.a.b(context).e(broadcastReceiver);
    }
}
