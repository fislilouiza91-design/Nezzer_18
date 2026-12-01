package com.aliexpress.component.photopicker;

import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.PrintStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements j2.a.a<Cursor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] c = {"_id", "title", "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "bucket_id", "_size", "duration", "bucket_display_name"};
    public static final Uri d = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    public FragmentActivity a;
    public VideoFragment b;

    public final void a(k2.c<Cursor> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238941728")) {
            iSurgeon.surgeon$dispatch("1238941728", new Object[]{this, cVar});
        }
    }

    public final void b(k2.c cVar, Object obj) {
        Cursor cursor = (Cursor) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023779391")) {
            iSurgeon.surgeon$dispatch("-1023779391", new Object[]{this, cVar, cursor});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("AllAlbumVideosLoader onLoadFinished called, data=");
        sb.append(cursor == null ? "null" : "exists");
        sb.append(", isClosed=");
        sb.append(cursor != null ? Boolean.valueOf(cursor.isClosed()) : "N/A");
        printStream.println(sb.toString());
        ArrayList<i> arrayList = new ArrayList<>();
        if (cursor != null && cursor.isClosed()) {
            System.out.println("AllAlbumVideosLoader onLoadFinished -> cursor is closed, skipping");
            return;
        }
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(new i(cursor));
                } catch (Exception e) {
                    System.out.println("AllAlbumVideosLoader onLoadFinished exception: " + e.getMessage());
                }
            }
        }
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = new StringBuilder("AllAlbumVideosLoader onLoadFinished -> videos.size=");
        sb2.append(arrayList.size());
        sb2.append(", support=");
        sb2.append(this.b == null ? "null" : "exists");
        printStream2.println(sb2.toString());
        VideoFragment videoFragment = this.b;
        if (videoFragment != null) {
            videoFragment.O2(arrayList);
        }
    }

    public final k2.c c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-352832762") ? (k2.c) iSurgeon.surgeon$dispatch("-352832762", new Object[]{this, Integer.valueOf(i), null}) : new k2.b(this.a, d, c, (String) null, (String[]) null, "date_added DESC, _id DESC");
    }

    public final void d(VideoFragment videoFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073693225")) {
            iSurgeon.surgeon$dispatch("-1073693225", new Object[]{this, videoFragment});
        } else {
            this.b = videoFragment;
        }
    }
}
