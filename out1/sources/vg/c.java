package vg;

import aj1.j;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.n;
import eu0.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(ArrayList arrayList, ug.a.c cVar) throws Throwable {
        CountDownLatch countDownLatch;
        List list;
        StringBuilder sb2;
        sf.a.a("ImageDownloader", "Starting image downloads,thread:" + Thread.currentThread().getName() + ",millis:" + System.currentTimeMillis());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078210597")) {
            iSurgeon.surgeon$dispatch("2078210597", new Object[]{arrayList, cVar});
            return;
        }
        CountDownLatch countDownLatch2 = new CountDownLatch(arrayList.size());
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            concurrentHashMap.put((String) it.next(), CodeInputView.EMPTY_TEXT);
        }
        List listB = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        List<String> listB2 = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        List<Exception> listB3 = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            try {
                Bitmap bitmapA = a.a(str);
                if (bitmapA != null) {
                    listB.add(bitmapA);
                    concurrentHashMap.put(str, bitmapA);
                } else {
                    if (!TextUtils.isEmpty(str)) {
                        HashMap map = new HashMap();
                        map.put("url", str);
                        countDownLatch = countDownLatch2;
                        try {
                            try {
                                map.put("thread", Thread.currentThread().getName());
                                j.f("Page_Push", "Push_CustomUI_Download_Img_Fail", map);
                                listB2.add(str);
                                StringBuilder sb3 = new StringBuilder();
                                list = listB;
                                try {
                                    sb3.append("Failed to load image from URL: ");
                                    sb3.append(str);
                                    listB3.add(new Exception(sb3.toString()));
                                } catch (Exception e10) {
                                    e = e10;
                                    HashMap map2 = new HashMap();
                                    map2.put("url", str);
                                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                    map2.put("thread", Thread.currentThread().getName());
                                    j.f("Page_Push", "Push_CustomUI_Download_Img_Fail", map2);
                                    listB2.add(str);
                                    listB3.add(e);
                                    countDownLatch.countDown();
                                    sb2 = new StringBuilder("end image downloads,thread:");
                                    sb2.append(Thread.currentThread().getName());
                                    sb2.append(",millis:");
                                }
                            } catch (Exception e11) {
                                e = e11;
                                list = listB;
                                HashMap map3 = new HashMap();
                                map3.put("url", str);
                                map3.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                map3.put("thread", Thread.currentThread().getName());
                                j.f("Page_Push", "Push_CustomUI_Download_Img_Fail", map3);
                                listB2.add(str);
                                listB3.add(e);
                                countDownLatch.countDown();
                                sb2 = new StringBuilder("end image downloads,thread:");
                                sb2.append(Thread.currentThread().getName());
                                sb2.append(",millis:");
                                sb2.append(System.currentTimeMillis());
                                sf.a.a("ImageDownloader", sb2.toString());
                                it2 = it2;
                                listB = list;
                                countDownLatch2 = countDownLatch;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            countDownLatch.countDown();
                            sf.a.a("ImageDownloader", "end image downloads,thread:" + Thread.currentThread().getName() + ",millis:" + System.currentTimeMillis());
                            throw th;
                        }
                    }
                    countDownLatch.countDown();
                    sb2 = new StringBuilder("end image downloads,thread:");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(",millis:");
                    sb2.append(System.currentTimeMillis());
                    sf.a.a("ImageDownloader", sb2.toString());
                    it2 = it2;
                    listB = list;
                    countDownLatch2 = countDownLatch;
                }
                countDownLatch = countDownLatch2;
                list = listB;
                countDownLatch.countDown();
                sb2 = new StringBuilder("end image downloads,thread:");
                sb2.append(Thread.currentThread().getName());
                sb2.append(",millis:");
            } catch (Exception e12) {
                e = e12;
                countDownLatch = countDownLatch2;
            } catch (Throwable th3) {
                th = th3;
                countDownLatch = countDownLatch2;
            }
            sb2.append(System.currentTimeMillis());
            sf.a.a("ImageDownloader", sb2.toString());
            it2 = it2;
            listB = list;
            countDownLatch2 = countDownLatch;
        }
        List list2 = listB;
        try {
            countDownLatch2.await();
        } catch (InterruptedException e13) {
            i.a("ImageDownloader_await", e13);
            Thread.currentThread().interrupt();
            sf.a.b("ImageDownloader", "Interrupted while waiting for downloads to complete,error:" + e13);
        }
        if (list2.size() > 0) {
            cVar.a(concurrentHashMap);
        }
        if (listB2.size() > 0) {
            cVar.b(listB2, listB3);
        }
    }

    public static void b(ArrayList arrayList, ug.a.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865425627")) {
            iSurgeon.surgeon$dispatch("-865425627", new Object[]{arrayList, cVar});
        } else if (!arrayList.isEmpty()) {
            d61.e.b().b(new n(1, arrayList, cVar));
        } else {
            List<String> list = Collections.EMPTY_LIST;
            cVar.b(list, list);
        }
    }
}
