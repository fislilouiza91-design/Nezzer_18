package com.alibaba.global.ui;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.twitter.sdk.android.core.identity.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class GBBaseActivity extends AppCompatActivity {
    protected boolean autoTrack = true;
    protected Toolbar mToolBar;

    public void disableAutoTrack() {
        this.autoTrack = false;
    }

    public Uri getUri() {
        return getIntent().getData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        b.b().getClass();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        b.b().getClass();
    }

    public abstract void setToolBar(Toolbar toolbar);
}
