package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FileChannel f15129a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileLock f15130b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f15131c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f15132d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f15134f;

    public b(Context context, String str) {
        this.f15133e = true;
        this.f15134f = str;
        this.f15133e = b();
    }

    private boolean b() {
        try {
            File file = new File(this.f15134f);
            this.f15132d = file;
            if (!file.exists()) {
                this.f15132d.createNewFile();
            }
        } catch (Exception unused) {
            File file2 = this.f15132d;
            if (file2 != null && !file2.exists()) {
                try {
                    this.f15132d.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        File file3 = this.f15132d;
        return file3 != null && file3.exists();
    }

    public boolean a() {
        if (!this.f15133e) {
            boolean zB = b();
            this.f15133e = zB;
            if (!zB) {
                return true;
            }
        }
        try {
            if (this.f15132d == null) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f15132d, "rw");
            this.f15131c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f15129a = channel;
            this.f15130b = channel.lock();
            return true;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public boolean c() {
        boolean z12 = true;
        if (!this.f15133e) {
            return true;
        }
        try {
            FileLock fileLock = this.f15130b;
            if (fileLock != null) {
                fileLock.release();
                this.f15130b = null;
            }
        } catch (IOException unused) {
            z12 = false;
        }
        try {
            FileChannel fileChannel = this.f15129a;
            if (fileChannel != null) {
                fileChannel.close();
                this.f15129a = null;
            }
        } catch (IOException unused2) {
            z12 = false;
        }
        try {
            RandomAccessFile randomAccessFile = this.f15131c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                this.f15131c = null;
            }
            return z12;
        } catch (IOException unused3) {
            return false;
        }
    }
}
