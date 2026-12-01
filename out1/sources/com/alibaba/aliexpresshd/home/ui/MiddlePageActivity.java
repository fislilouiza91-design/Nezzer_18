package com.alibaba.aliexpresshd.home.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/MiddlePageActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MiddlePageActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void n(MiddlePageActivity middlePageActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676748641")) {
            iSurgeon.surgeon$dispatch("-1676748641", new Object[]{middlePageActivity, view});
        } else {
            middlePageActivity.startActivity(new Intent((Context) middlePageActivity, (Class<?>) HomeFragmentActivity.class));
        }
    }

    public static void o(MiddlePageActivity middlePageActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400588257")) {
            iSurgeon.surgeon$dispatch("400588257", new Object[]{middlePageActivity, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1465094868")) {
            iSurgeon2.surgeon$dispatch("1465094868", new Object[]{middlePageActivity});
        } else {
            Nav.d(middlePageActivity).z("https://m.aliexpress.com/home.htm");
            middlePageActivity.finish();
        }
    }

    public static void p(MiddlePageActivity middlePageActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509403456")) {
            iSurgeon.surgeon$dispatch("1509403456", new Object[]{middlePageActivity, view});
        } else {
            middlePageActivity.startActivity(new Intent((Context) middlePageActivity, (Class<?>) HomeFragmentActivity.class));
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041528634")) {
            iSurgeon.surgeon$dispatch("-2041528634", new Object[]{this});
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110179306")) {
            iSurgeon.surgeon$dispatch("110179306", new Object[]{this, savedInstanceState});
            return;
        }
        setTheme(2131951706);
        super.onCreate(savedInstanceState);
        setContentView(2131558504);
        ((Button) findViewById(2131364469)).setOnClickListener(new be1.g(this, 1));
        ((Button) findViewById(2131364472)).setOnClickListener(new be1.i(this, 1));
        ((Button) findViewById(2131364473)).setOnClickListener(new p0(this, 0));
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
