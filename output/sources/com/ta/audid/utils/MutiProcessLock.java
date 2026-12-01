package com.ta.audid.utils;

import com.ta.audid.upload.UtdidKeyFile;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MutiProcessLock {
    private static FileChannel mChannel;
    private static FileLock mLock;
    private static File mLockFile;
    private static FileChannel mSyncUtdidChannel;
    private static File mSyncUtdidFile;
    private static FileLock mSyncUtdidLock;

    public static synchronized void lockUtdidFile() {
        try {
            UtdidLogger.d();
            if (mLockFile == null) {
                mLockFile = new File(UtdidKeyFile.getFileLockPath());
            }
            if (!mLockFile.exists()) {
                try {
                    mLockFile.createNewFile();
                } catch (Exception unused) {
                    return;
                }
            }
            if (mChannel == null) {
                try {
                    mChannel = new RandomAccessFile(mLockFile, "rw").getChannel();
                } catch (Exception unused2) {
                    return;
                }
            }
            try {
                mLock = mChannel.lock();
            } catch (Throwable unused3) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void releaseSyncUtdid() {
        try {
            UtdidLogger.d();
            FileLock fileLock = mSyncUtdidLock;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } finally {
                    mSyncUtdidLock = null;
                }
            }
            FileChannel fileChannel = mSyncUtdidChannel;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } finally {
                    mSyncUtdidChannel = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void releaseUtdidFile() {
        try {
            UtdidLogger.d();
            FileLock fileLock = mLock;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } finally {
                    mLock = null;
                }
            }
            FileChannel fileChannel = mChannel;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } finally {
                    mChannel = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized boolean trylockSyncUtdid() {
        try {
            UtdidLogger.d();
            if (mSyncUtdidFile == null) {
                mSyncUtdidFile = new File(UtdidKeyFile.getSyncUtdidFileLockPath());
            }
            if (!mSyncUtdidFile.exists()) {
                try {
                    mSyncUtdidFile.createNewFile();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (mSyncUtdidChannel == null) {
                try {
                    mSyncUtdidChannel = new RandomAccessFile(mSyncUtdidFile, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                FileLock fileLockTryLock = mSyncUtdidChannel.tryLock();
                if (fileLockTryLock != null) {
                    mSyncUtdidLock = fileLockTryLock;
                    return true;
                }
            } catch (Throwable unused3) {
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
