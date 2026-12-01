package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import com.taobao.accs.data.Message;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ com.google.android.play.core.splitinstall.w b;
    public final /* synthetic */ i c;

    public h(i iVar, List list, com.google.android.play.core.splitinstall.w wVar) {
        this.c = iVar;
        this.a = list;
        this.b = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01db  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[Catch: Exception -> 0x01d4, SYNTHETIC, TryCatch #10 {Exception -> 0x01d4, blocks: (B:98:0x01ce, B:95:0x01c9, B:94:0x01c6, B:91:0x01c1), top: B:140:0x006a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce A[Catch: Exception -> 0x01d4, TRY_LEAVE, TryCatch #10 {Exception -> 0x01d4, blocks: (B:98:0x01ce, B:95:0x01c9, B:94:0x01c6, B:91:0x01c1), top: B:140:0x006a, inners: #4 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Context context;
        String stringExtra;
        File file;
        int i;
        Integer numValueOf;
        Throwable th;
        FileLock fileLockTryLock;
        int i2;
        String str;
        String str2 = ".apk";
        List list = this.a;
        com.google.android.play.core.splitinstall.w wVar = this.b;
        i iVar = this.c;
        try {
            l lVar = iVar.c;
            Iterator it = list.iterator();
            do {
                boolean zHasNext = it.hasNext();
                context = iVar.a;
                if (!zHasNext) {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (wj1.a.e(context, true)) {
                            wVar.zza();
                            return;
                        } else {
                            wVar.a(-12);
                            return;
                        }
                    } catch (Exception unused) {
                        wVar.a(-12);
                        return;
                    }
                }
                stringExtra = ((Intent) it.next()).getStringExtra("split_id");
                wj1.f fVar = lVar.a;
                fVar.getClass();
                file = new File(fVar.g(), "verified-splits");
                wj1.f.e(file);
            } while (wj1.f.d(file, String.valueOf(stringExtra).concat(".apk")).exists());
            l lVar2 = iVar.c;
            wj1.f fVar2 = iVar.b;
            try {
                fVar2.getClass();
                FileChannel channel = new RandomAccessFile(new File(fVar2.g(), "lock.tmp"), "rw").getChannel();
                numValueOf = null;
                try {
                    try {
                        fileLockTryLock = channel.tryLock();
                    } catch (Exception unused2) {
                        numValueOf = Integer.valueOf(i);
                        if (numValueOf == null) {
                            return;
                        }
                        if (numValueOf.intValue() == 0) {
                            wVar.zzc();
                        } else {
                            wVar.a(numValueOf.intValue());
                        }
                    }
                } catch (OverlappingFileLockException unused3) {
                    fileLockTryLock = null;
                } catch (Throwable th2) {
                    th = th2;
                    i = -13;
                    if (channel != null) {
                        throw th;
                    }
                    try {
                        channel.close();
                        throw th;
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        throw th;
                    }
                }
                if (fileLockTryLock != null) {
                    try {
                        Iterator it2 = list.iterator();
                        while (true) {
                            i = -13;
                            if (!it2.hasNext()) {
                                break;
                            }
                            try {
                                try {
                                    Intent intent = (Intent) it2.next();
                                    String stringExtra2 = intent.getStringExtra("split_id");
                                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                                    try {
                                        File file2 = new File(fVar2.g(), "unverified-splits");
                                        wj1.f.e(file2);
                                        File fileD = wj1.f.d(file2, String.valueOf(stringExtra2).concat(str2));
                                        if ((!fileD.exists() || fileD.length() == assetFileDescriptorOpenAssetFileDescriptor.getLength()) && fileD.exists()) {
                                            str = str2;
                                        } else {
                                            File file3 = new File(fVar2.g(), "verified-splits");
                                            wj1.f.e(file3);
                                            if (wj1.f.d(file3, String.valueOf(stringExtra2).concat(str2)).exists()) {
                                                str = str2;
                                            } else {
                                                BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(fileD);
                                                    try {
                                                        byte[] bArr = new byte[Message.FLAG_ERR];
                                                        while (true) {
                                                            int i3 = bufferedInputStream.read(bArr);
                                                            if (i3 <= 0) {
                                                                break;
                                                            }
                                                            String str3 = str2;
                                                            fileOutputStream.write(bArr, 0, i3);
                                                            str2 = str3;
                                                            try {
                                                                bufferedInputStream.close();
                                                                throw th;
                                                            } catch (Throwable th4) {
                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th4);
                                                                throw th;
                                                            }
                                                        }
                                                        str = str2;
                                                        fileOutputStream.close();
                                                        bufferedInputStream.close();
                                                    } catch (Throwable th5) {
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th5;
                                                        } catch (Throwable th6) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                                            throw th5;
                                                        }
                                                    }
                                                } catch (Throwable th7) {
                                                    bufferedInputStream.close();
                                                    throw th7;
                                                }
                                            }
                                        }
                                        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                            assetFileDescriptorOpenAssetFileDescriptor.close();
                                        }
                                        str2 = str;
                                    } catch (Throwable th8) {
                                        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                            throw th8;
                                        }
                                        try {
                                            assetFileDescriptorOpenAssetFileDescriptor.close();
                                            throw th8;
                                        } catch (Throwable th9) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                            throw th8;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    if (channel != null) {
                                        throw th;
                                    }
                                    channel.close();
                                    throw th;
                                }
                            } catch (IOException | Exception unused4) {
                                i2 = -13;
                                numValueOf = Integer.valueOf(i2);
                                fileLockTryLock.release();
                                if (channel != null) {
                                    channel.close();
                                }
                                if (numValueOf == null) {
                                    return;
                                }
                                if (numValueOf.intValue() == 0) {
                                    wVar.zzc();
                                } else {
                                    wVar.a(numValueOf.intValue());
                                }
                            }
                        }
                        File file4 = new File(fVar2.g(), "unverified-splits");
                        wj1.f.e(file4);
                        File[] fileArrListFiles = file4.listFiles();
                        try {
                            if (lVar2.b(fileArrListFiles) && lVar2.a(fileArrListFiles)) {
                                File file5 = new File(fVar2.g(), "unverified-splits");
                                wj1.f.e(file5);
                                File[] fileArrListFiles2 = file5.listFiles();
                                Arrays.sort(fileArrListFiles2);
                                int length = fileArrListFiles2.length;
                                while (true) {
                                    length--;
                                    if (length < 0) {
                                        break;
                                    }
                                    File file6 = fileArrListFiles2[length];
                                    file6.setWritable(false, true);
                                    file6.setWritable(false, false);
                                    File file7 = fileArrListFiles2[length];
                                    File file8 = new File(fVar2.g(), "verified-splits");
                                    wj1.f.e(file8);
                                    file7.renameTo(wj1.f.d(file8, file7.getName()));
                                }
                                i2 = 0;
                            } else {
                                i2 = -11;
                            }
                        } catch (Exception unused5) {
                        }
                    } catch (Exception unused6) {
                    } catch (Throwable th11) {
                        th = th11;
                        i = -13;
                    }
                    numValueOf = Integer.valueOf(i2);
                    fileLockTryLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
            } catch (Exception unused7) {
                i = -13;
            }
            if (numValueOf == null) {
                return;
            }
            if (numValueOf.intValue() == 0) {
                wVar.zzc();
            } else {
                wVar.a(numValueOf.intValue());
            }
        } catch (Exception unused8) {
            wVar.a(-11);
        }
    }
}
