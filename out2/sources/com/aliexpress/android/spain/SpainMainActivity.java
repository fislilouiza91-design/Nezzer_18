package com.aliexpress.android.spain;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypicker.b;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SpainMainActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-350544534")) {
                iSurgeon.surgeon$dispatch("-350544534", new Object[]{this, view});
                return;
            }
            b bVar = new b();
            bVar.k("choose location");
            bVar.h(false);
            bVar.c(false);
            AppCompatActivity appCompatActivity = SpainMainActivity.this;
            appCompatActivity.startActivityForResult(bVar.b(appCompatActivity), 101);
        }
    }

    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823330840")) {
            iSurgeon.surgeon$dispatch("823330840", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i != 101 || intent == null) {
            return;
        }
        e.q().H(intent.getStringExtra("country_code"));
    }

    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222532649")) {
            iSurgeon.surgeon$dispatch("222532649", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        setContentView(2131560823);
        findViewById(2131362705).setOnClickListener(new a());
    }
}
