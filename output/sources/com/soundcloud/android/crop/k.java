package com.soundcloud.android.crop;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class k extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f48715a = new ArrayList<>();

    public static class a implements b {
    }

    public interface b {
        void a();

        void b();

        void c();
    }

    public void addLifeCycleListener(b bVar) {
        ArrayList<b> arrayList = this.f48715a;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Iterator<b> it = this.f48715a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Iterator<b> it = this.f48715a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        Iterator<b> it = this.f48715a.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        Iterator<b> it = this.f48715a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void removeLifeCycleListener(b bVar) {
        this.f48715a.remove(bVar);
    }
}
