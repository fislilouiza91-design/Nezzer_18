package od0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements j2.a.a<Cursor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public WeakReference<FragmentActivity> a;
    public j2.a b;
    public b c;
    public Set<MimeType> d;
    public ImageSet e;
    public Cursor f;
    public Thread g;
    public a h;
    public com.aliexpress.component.photopickerv2.activity.multi.c.e i;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageSet imageSet;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1895470021")) {
                iSurgeon.surgeon$dispatch("-1895470021", new Object[]{this});
                return;
            }
            c cVar = c.this;
            FragmentActivity fragmentActivity = cVar.a.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<ImageItem> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !cVar.f.isClosed() && cVar.f.moveToFirst()) {
                do {
                    ImageItem imageItem = new ImageItem();
                    try {
                        imageItem.id = c.d(cVar, cVar.f, "_id");
                        imageItem.mimeType = c.e(cVar, cVar.f, "mime_type");
                        imageItem.displayName = c.e(cVar, cVar.f, "_display_name");
                        try {
                            imageItem.path = c.e(cVar, cVar.f, "_data");
                        } catch (Exception unused) {
                        }
                        Uri uri = imageItem.getUri();
                        if (uri != null) {
                            imageItem.setUriPath(uri.toString());
                        }
                        String str = imageItem.path;
                        if (str == null || str.length() == 0) {
                            imageItem.path = uri.toString();
                        }
                        imageItem.width = c.f(cVar, cVar.f, "width");
                        imageItem.height = c.f(cVar, cVar.f, "height");
                        imageItem.setVideo(MimeType.isVideo(imageItem.mimeType));
                        long jD = c.d(cVar, cVar.f, "date_modified");
                        imageItem.time = jD;
                        imageItem.timeFormat = td0.g.b(fragmentActivity, jD);
                        String str2 = imageItem.path;
                        if (str2 != null && str2.length() != 0) {
                            if (imageItem.isVideo()) {
                                long jD2 = c.d(cVar, cVar.f, "duration");
                                imageItem.duration = jD2;
                                if (jD2 != 0) {
                                    imageItem.durationFormat = td0.g.c(jD2);
                                    if (cVar.e.isAllMedia()) {
                                        arrayList2.add(imageItem);
                                    }
                                }
                            } else if ((imageItem.width == 0 || imageItem.height == 0) && !imageItem.isUriPath()) {
                                int[] iArrF = td0.e.f(imageItem.path);
                                imageItem.width = iArrF[0];
                                imageItem.height = iArrF[1];
                            }
                            arrayList.add(imageItem);
                            if (cVar.i != null && arrayList.size() == 40) {
                                c.g(cVar, fragmentActivity, arrayList);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (fragmentActivity.isDestroyed() || cVar.f.isClosed()) {
                        break;
                    }
                } while (cVar.f.moveToNext());
            }
            if (arrayList2.size() > 0) {
                imageSet = new ImageSet();
                imageSet.id = ImageSet.ID_ALL_VIDEO;
                imageSet.coverPath = arrayList2.get(0).path;
                imageSet.cover = arrayList2.get(0);
                imageSet.count = arrayList2.size();
                imageSet.imageItems = arrayList2;
                imageSet.name = fragmentActivity.getString(2131890184);
            } else {
                imageSet = null;
            }
            c.h(cVar, fragmentActivity, arrayList, imageSet);
        }
    }

    public interface b {
        void providerMediaItems(ArrayList<ImageItem> arrayList, ImageSet imageSet);
    }

    public static long d(c cVar, Cursor cursor, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "517487502")) {
            return ((Long) iSurgeon.surgeon$dispatch("517487502", new Object[]{cVar, cursor, str})).longValue();
        }
        int iJ = cVar.j(cursor, str);
        if (iJ != -1) {
            return cursor.getLong(iJ);
        }
        return 0L;
    }

    public static String e(c cVar, Cursor cursor, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930474863")) {
            return (String) iSurgeon.surgeon$dispatch("-930474863", new Object[]{cVar, cursor, str});
        }
        int iJ = cVar.j(cursor, str);
        return iJ != -1 ? cursor.getString(iJ) : InitSecurityBridge.BLANK_STRING;
    }

    public static int f(c cVar, Cursor cursor, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438341468")) {
            return ((Integer) iSurgeon.surgeon$dispatch("438341468", new Object[]{cVar, cursor, str})).intValue();
        }
        int iJ = cVar.j(cursor, str);
        if (iJ != -1) {
            return cursor.getInt(iJ);
        }
        return 0;
    }

    public static void g(c cVar, FragmentActivity fragmentActivity, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289362267")) {
            iSurgeon.surgeon$dispatch("289362267", new Object[]{cVar, fragmentActivity, arrayList});
        } else {
            fragmentActivity.runOnUiThread(new d(cVar, fragmentActivity, arrayList));
        }
    }

    public static void h(c cVar, FragmentActivity fragmentActivity, ArrayList arrayList, ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515014163")) {
            iSurgeon.surgeon$dispatch("1515014163", new Object[]{cVar, fragmentActivity, arrayList, imageSet});
        } else {
            fragmentActivity.runOnUiThread(new e(cVar, fragmentActivity, arrayList, imageSet));
        }
    }

    public static c i(FragmentActivity fragmentActivity, ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501767176")) {
            return (c) iSurgeon.surgeon$dispatch("-1501767176", new Object[]{fragmentActivity, imageSet});
        }
        c cVar = new c();
        cVar.d = MimeType.ofAll();
        cVar.h = cVar.new a();
        cVar.e = imageSet;
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(fragmentActivity);
        cVar.a = weakReference;
        cVar.b = weakReference.get().getSupportLoaderManager();
        return cVar;
    }

    public final void a(@NonNull k2.c<Cursor> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300596212")) {
            iSurgeon.surgeon$dispatch("-300596212", new Object[]{this, cVar});
        }
    }

    public final void b(@NonNull k2.c cVar, Object obj) {
        Cursor cursor = (Cursor) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501261139")) {
            iSurgeon.surgeon$dispatch("-1501261139", new Object[]{this, cVar, cursor});
            return;
        }
        if (((this.a.get() == null) || (cursor == null)) || cursor.isClosed()) {
            return;
        }
        this.f = cursor;
        Thread thread = this.g;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(this.h);
            this.g = thread2;
            thread2.start();
        }
    }

    @NonNull
    public final k2.c c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69760782")) {
            return (k2.c) iSurgeon.surgeon$dispatch("-69760782", new Object[]{this, Integer.valueOf(i), null});
        }
        Context context = this.a.get();
        if (context == null) {
            return null;
        }
        return f.o(context, this.e, this.d);
    }

    public final int j(Cursor cursor, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813219243")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1813219243", new Object[]{this, cursor, str})).intValue();
        }
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final void k(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910380808")) {
            iSurgeon.surgeon$dispatch("910380808", new Object[]{this, bVar});
        } else {
            this.c = bVar;
            this.b.d(2, this);
        }
    }

    public final c l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1332022721") ? (c) iSurgeon.surgeon$dispatch("-1332022721", new Object[]{this, 40}) : this;
    }

    public final c m(Set<MimeType> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948164365")) {
            return (c) iSurgeon.surgeon$dispatch("-1948164365", new Object[]{this, set});
        }
        this.d = set;
        return this;
    }

    public final void n(com.aliexpress.component.photopickerv2.activity.multi.c.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34815341")) {
            iSurgeon.surgeon$dispatch("-34815341", new Object[]{this, eVar});
        } else {
            this.i = eVar;
        }
    }
}
