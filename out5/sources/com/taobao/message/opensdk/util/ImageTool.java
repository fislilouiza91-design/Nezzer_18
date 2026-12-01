package com.taobao.message.opensdk.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.os.Environment;
import android.taobao.windvane.extra.uc.u;
import android.taobao.windvane.jsbridge.api.d;
import android.widget.ImageView;
import androidx.core.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.uc.webview.export.extension.SettingKeys;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ImageTool {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final String TAG = "ImageTool";

    public static void blurImageViewByResource(ImageView imageView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539639170")) {
            iSurgeon.surgeon$dispatch("1539639170", new Object[]{imageView, Integer.valueOf(i)});
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(imageView.getResources(), i, options);
        int iFloor = (int) Math.floor(options.outHeight / 150);
        options.inJustDecodeBounds = false;
        options.inSampleSize = iFloor;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(imageView.getResources(), i, options);
        if (bitmapDecodeResource != null) {
            long jCurrentTimeMillis = Env.isDebug() ? System.currentTimeMillis() : 0L;
            Bitmap bitmapFastBlur = RenderUtil.fastBlur(bitmapDecodeResource, 6.0f);
            bitmapDecodeResource.recycle();
            if (Env.isDebug()) {
                MessageLog.d(TAG, "blur time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            imageView.setImageBitmap(bitmapFastBlur);
        }
    }

    public static void blurImageViewByUrl(ImageView imageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675621974")) {
            iSurgeon.surgeon$dispatch("-675621974", new Object[]{imageView, str});
        } else {
            blurImageViewByUrl(imageView, str, -1);
        }
    }

    public static void blurImageViewByUrlEx(final ImageView imageView, final ImageView imageView2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647839439")) {
            iSurgeon.surgeon$dispatch("-647839439", new Object[]{imageView, imageView2, str});
        } else {
            Phenix.instance().with(imageView.getContext()).load(str).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.message.opensdk.util.ImageTool.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
                /* JADX WARN: Code duplicated, block: B:34:0x0104  */
                /* JADX WARN: Instruction removed from duplicated block: B:32:0x00e0, please report this as an issue */
                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    Bitmap bitmap;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1093293344")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-1093293344", new Object[]{this, succPhenixEvent})).booleanValue();
                    }
                    if (succPhenixEvent.getDrawable() != null && succPhenixEvent.getDrawable().getBitmap() != null && (bitmap = succPhenixEvent.getDrawable().getBitmap()) != null) {
                        imageView.setImageBitmap(bitmap);
                        long jCurrentTimeMillis = 0;
                        long jCurrentTimeMillis2 = Env.isDebug() ? System.currentTimeMillis() : 0L;
                        Bitmap bitmapFastBlur = null;
                        try {
                            if (!imageView.isDrawingCacheEnabled()) {
                                imageView.setDrawingCacheEnabled(true);
                                imageView.setDrawingCacheQuality(SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
                            }
                            Bitmap drawingCache = imageView.getDrawingCache();
                            if (drawingCache != null) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                Bitmap bitmapZoomBitmap = BitmapUtil.zoomBitmap(drawingCache, 180, Float.valueOf(drawingCache.getHeight() * (180 / drawingCache.getWidth())).intValue());
                                int iIntValue = Float.valueOf(((imageView.getHeight() - imageView2.getHeight()) / imageView.getHeight()) * bitmapZoomBitmap.getHeight()).intValue();
                                bitmapFastBlur = RenderUtil.fastBlur(Bitmap.createBitmap(bitmapZoomBitmap, 0, iIntValue, bitmapZoomBitmap.getWidth(), bitmapZoomBitmap.getHeight() - iIntValue), 1.0f);
                            }
                            if (imageView.isDrawingCacheEnabled()) {
                                imageView.setDrawingCacheEnabled(false);
                            }
                        } catch (Throwable unused) {
                            if (imageView.isDrawingCacheEnabled()) {
                            }
                            if (Env.isDebug()) {
                                MessageLog.d(ImageTool.TAG, "snap time: " + (jCurrentTimeMillis - jCurrentTimeMillis2) + "  blur time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            }
                            if (bitmapFastBlur != null) {
                                imageView2.setImageBitmap(bitmapFastBlur);
                            }
                        }
                        if (Env.isDebug()) {
                            MessageLog.d(ImageTool.TAG, "snap time: " + (jCurrentTimeMillis - jCurrentTimeMillis2) + "  blur time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        }
                        if (bitmapFastBlur != null) {
                            imageView2.setImageBitmap(bitmapFastBlur);
                        }
                    }
                    return true;
                }
            }).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.message.opensdk.util.ImageTool.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-498730147")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-498730147", new Object[]{this, failPhenixEvent})).booleanValue();
                    }
                    if (Env.isDebug()) {
                        MessageLog.d(ImageTool.TAG, "blurImageViewByUrl get image failed");
                    }
                    return false;
                }
            }).fetch();
        }
    }

    public static boolean checkSDCardAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1093823593") ? ((Boolean) iSurgeon.surgeon$dispatch("1093823593", new Object[0])).booleanValue() : Environment.getExternalStorageState().equals("mounted");
    }

    public static void deleteAllPhoto(String str) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171241811")) {
            iSurgeon.surgeon$dispatch("171241811", new Object[]{str});
        } else {
            if (!checkSDCardAvailable() || (fileArrListFiles = new File(str).listFiles()) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    public static void deletePhotoAtPathAndName(String str, String str2) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762466954")) {
            iSurgeon.surgeon$dispatch("-1762466954", new Object[]{str, str2});
            return;
        }
        if (!checkSDCardAvailable() || (fileArrListFiles = new File(str).listFiles()) == null) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].getName().split("\\.")[0].equals(str2)) {
                fileArrListFiles[i].delete();
            }
        }
    }

    public static boolean findPhotoFromSDCard(String str, String str2) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413254617")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("413254617", new Object[]{str, str2})).booleanValue();
        }
        if (!checkSDCardAvailable() || !u.c(str) || (fileArrListFiles = new File(str).listFiles()) == null) {
            return false;
        }
        boolean z = false;
        for (File file : fileArrListFiles) {
            if (file.getName().split("\\.")[0].equals(str2)) {
                z = true;
            }
        }
        return z;
    }

    public static Pair<Integer, Integer> getLocalImageSize(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860456284")) {
            return (Pair) iSurgeon.surgeon$dispatch("1860456284", new Object[]{str});
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public static Bitmap getPhotoFromSDCard(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274209776")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("274209776", new Object[]{str, str2});
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str + "/" + str2 + ".png");
        if (bitmapDecodeFile == null) {
            return null;
        }
        return bitmapDecodeFile;
    }

    public static int readPictureDegree(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920226482")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1920226482", new Object[]{str})).intValue();
        }
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static String savePhotoToSDCard(Bitmap bitmap, String str, String str2) throws Throwable {
        ?? r5;
        FileOutputStream fileOutputStream;
        String absolutePath;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911567538")) {
            return (String) iSurgeon.surgeon$dispatch("911567538", new Object[]{bitmap, str, str2});
        }
        if (checkSDCardAvailable()) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str, d.b(str2, ".png"));
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    if (bitmap != null) {
                        try {
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                                fileOutputStream.flush();
                            }
                            absolutePath = file2.getAbsolutePath();
                        } catch (FileNotFoundException e) {
                            e = e;
                            file2.delete();
                            e.printStackTrace();
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    return null;
                                }
                            }
                            return null;
                        } catch (IOException e3) {
                            e = e3;
                            file2.delete();
                            e.printStackTrace();
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    return null;
                                }
                            }
                            return null;
                        }
                    } else {
                        absolutePath = null;
                    }
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    try {
                        fileOutputStream.close();
                        return absolutePath;
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    r5 = str;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    if (r5 != 0) {
                        try {
                            r5.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                            return null;
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e7) {
                e = e7;
                fileOutputStream = null;
            } catch (IOException e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                r5 = 0;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        }
        return null;
    }

    public static void blurImageViewByUrl(final ImageView imageView, String str, final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530584729")) {
            iSurgeon.surgeon$dispatch("530584729", new Object[]{imageView, str, Integer.valueOf(i)});
        } else {
            Phenix.instance().with(imageView.getContext()).load(str).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.message.opensdk.util.ImageTool.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1295117278")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-1295117278", new Object[]{this, succPhenixEvent})).booleanValue();
                    }
                    if (succPhenixEvent.getDrawable() == null || succPhenixEvent.getDrawable().getBitmap() == null) {
                        int i2 = i;
                        if (i2 > 0) {
                            ImageTool.blurImageViewByResource(imageView, i2);
                        }
                    } else {
                        Bitmap bitmap = succPhenixEvent.getDrawable().getBitmap();
                        if (bitmap != null) {
                            long jCurrentTimeMillis = Env.isDebug() ? System.currentTimeMillis() : 0L;
                            Bitmap bitmapFastBlur = RenderUtil.fastBlur(bitmap, 6.0f);
                            if (Env.isDebug()) {
                                MessageLog.d(ImageTool.TAG, "blur time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            }
                            imageView.setImageBitmap(bitmapFastBlur);
                        }
                    }
                    return true;
                }
            }).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.message.opensdk.util.ImageTool.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-700554081")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-700554081", new Object[]{this, failPhenixEvent})).booleanValue();
                    }
                    if (Env.isDebug()) {
                        MessageLog.d(ImageTool.TAG, "blurImageViewByUrl get image failed");
                    }
                    int i2 = i;
                    if (i2 > 0) {
                        ImageTool.blurImageViewByResource(imageView, i2);
                    }
                    return false;
                }
            }).fetch();
        }
    }
}
