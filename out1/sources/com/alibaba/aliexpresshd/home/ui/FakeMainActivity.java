package com.alibaba.aliexpresshd.home.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/FakeMainActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FakeMainActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958405840")) {
            iSurgeon.surgeon$dispatch("-958405840", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1609098708")) {
            iSurgeon.surgeon$dispatch("1609098708", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        Intent intent = new Intent((Context) this, (Class<?>) MainActivity.class);
        Intent intent2 = getIntent();
        intent.setAction(intent2 == null ? null : intent2.getAction());
        Intent intent3 = getIntent();
        intent.setData(intent3 == null ? null : intent3.getData());
        Intent intent4 = getIntent();
        Bundle extras = intent4 == null ? null : intent4.getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        Intent intent5 = getIntent();
        Integer numValueOf = intent5 != null ? Integer.valueOf(intent5.getFlags()) : null;
        if (numValueOf != null) {
            intent.setFlags(numValueOf.intValue());
        }
        startActivity(intent);
        finish();
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
