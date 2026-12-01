package com.google.android.material.datepicker;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaterialCalendar b;

    public h(MaterialCalendar materialCalendar, int i) {
        this.b = materialCalendar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.i.smoothScrollToPosition(this.a);
    }
}
